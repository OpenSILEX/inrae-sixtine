//******************************************************************************
// OpenSILEX - Licence AGPL V3.0 - https://www.gnu.org/licenses/agpl-3.0.en.html
// Copyright © INRAE 2026
//******************************************************************************
package main.java.fr.inrae.sixtine;

import org.opensilex.config.ConfigDescription;

/**
 * Sixtine module configuration, read from the "sixtine" section of opensilex.yml.
 *
 * <pre>
 * sixtine:
 *     ontologyFile: inrae-sixtine-1.3.owl
 * </pre>
 */
public interface SixtineConfig {

    @ConfigDescription(
            value = "Name of the Sixtine ontology file to load, among the files bundled in the "
                    + "\"ontologies\" folder of the module (src/main/resources/ontologies). "
                    + "The format is guessed from the file extension (.owl/.rdf: RDF/XML, .ttl: Turtle...)",
            defaultString = SixtineModule.DEFAULT_ONTOLOGY_FILE
    )
    String ontologyFile();
}
