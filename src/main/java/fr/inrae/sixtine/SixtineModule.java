//******************************************************************************
// OpenSILEX - Licence AGPL V3.0 - https://www.gnu.org/licenses/agpl-3.0.en.html
// Copyright © INRA 2019
// Contact: vincent.migot@inrae.fr, anne.tireau@inrae.fr, pascal.neveu@inrae.fr
//******************************************************************************
package fr.inrae.sixtine;

import java.util.List;
import org.apache.jena.riot.Lang;
import org.opensilex.OpenSilexModule;
import org.opensilex.sparql.SPARQLConfig;
import org.opensilex.sparql.SPARQLModule;
import org.opensilex.sparql.extensions.OntologyFileDefinition;
import org.opensilex.sparql.extensions.SPARQLExtension;

/**
 * Sixtine module implementation
 */
public class SixtineModule extends OpenSilexModule implements SPARQLExtension {

    private static final Logger LOGGER = LoggerFactory.getLogger(SixtineModule.class);

    public static final String ONTOLOGY_URI = "https://www.opensilex.org/vocabulary/oeso-sixtine#";
    public static final String ONTOLOGIES_DIRECTORY = "ontologies";
    public static final String DEFAULT_ONTOLOGY_FILE = "inrae-sixtine.owl";

    @Override
    public Class<?> getConfigClass() {
        return SixtineConfig.class;
    }

    @Override
    public String getConfigId() {
        return "sixtine";
    }
      
    
    @Override
    public List<OntologyFileDefinition> getOntologiesFiles() throws Exception {
        List<OntologyFileDefinition> list = SPARQLExtension.super.getOntologiesFiles();
        
        // Ontologie Sixtine choisie dans opensilex.yml parmi celles embarquées dans le module
        String ontologyFile = getConfiguredOntologyFile();
        
        list.add(new OntologyFileDefinition(
                ONTOLOGY_URI,
                ONTOLOGIES_DIRECTORY + "/" + ontologyFile,
                RDFLanguages.filenameToLang(ontologyFile, Lang.RDFXML),
                "oeso-sixtine"
        ));

        SPARQLConfig sparqlConfig = getOpenSilex().getModuleConfig(SPARQLModule.class, SPARQLConfig.class);
        list.add(new OntologyFileDefinition(
                sparqlConfig.baseURI() + "set/germplasms",
                ONTOLOGIES_DIRECTORY + "/species.ttl",
                Lang.TTL,
                sparqlConfig.baseURIAlias() + "-species"
        ));
        return list;
    }

        /**
         * Check that every ontology file exists in the module before the default
         * installation clears and reloads the graphs: a wrong file name in
         * opensilex.yml fails with a clear message and leaves the triple store untouched.
         */
        @Override
        public void installOntologies(SPARQLService sparql, boolean reset) throws Exception {
            for (OntologyFileDefinition ontologyDef : getOntologiesFiles()) {
                if (!bundledFileExists(ontologyDef.getFilePath())) {
                    throw new FileNotFoundException("Ontology file \"" + ontologyDef.getFilePath()
                            + "\" not found in module " + getClass().getSimpleName()
                            + " (check sixtine.ontologyFile in opensilex.yml). Available files: "
                            + listBundledOntologies());
                }
                LOGGER.info("Load ontology {} from {}", ontologyDef.getUri(), ontologyDef.getFilePath());
            }
            SPARQLExtension.super.installOntologies(sparql, reset);
        }
    
        /**
         * @return ontology file name configured in opensilex.yml, or the default one
         */
        private String getConfiguredOntologyFile() {
            SixtineConfig config = getConfig(SixtineConfig.class);
            if (config == null || StringUtils.isBlank(config.ontologyFile())) {
                return DEFAULT_ONTOLOGY_FILE;
            }
            String file = config.ontologyFile().trim();
            // Accepte aussi "ontologies/xxx.owl"
            if (file.startsWith(ONTOLOGIES_DIRECTORY + "/")) {
                file = file.substring(ONTOLOGIES_DIRECTORY.length() + 1);
            }
            return file;
        }
    
        /**
         * @return true if the given path exists in the module JAR (or classes folder in development)
         */
        private boolean bundledFileExists(String path) throws IOException {
            File artifact = ClassUtils.getJarFile(getClass());
            if (artifact.isFile()) {
                try (ZipFile zip = new ZipFile(artifact)) {
                    ZipEntry entry = zip.getEntry(path);
                    return entry != null && !entry.isDirectory();
                }
            }
            return new File(artifact, path).isFile();
        }
    
        /**
         * @return names of the ontology files bundled in the module, for error messages
         */
        private List<String> listBundledOntologies() throws IOException {
            List<String> names = new ArrayList<>();
            File artifact = ClassUtils.getJarFile(getClass());
            String prefix = ONTOLOGIES_DIRECTORY + "/";
            if (artifact.isFile()) {
                try (ZipFile zip = new ZipFile(artifact)) {
                    Enumeration<? extends ZipEntry> entries = zip.entries();
                    while (entries.hasMoreElements()) {
                        ZipEntry entry = entries.nextElement();
                        if (!entry.isDirectory() && entry.getName().startsWith(prefix)) {
                            names.add(entry.getName().substring(prefix.length()));
                        }
                    }
                }
            } else {
                String[] files = new File(artifact, ONTOLOGIES_DIRECTORY).list();
                if (files != null) {
                    Collections.addAll(names, files);
                }
            }
            Collections.sort(names);
            return names;
        }
    
}
