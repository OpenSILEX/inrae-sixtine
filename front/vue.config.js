const TerserPlugin = require('terser-webpack-plugin');
const path = require('path');

module.exports = {
    configureWebpack: {
        externals: {
            'vue': 'Vue',
            'core-js': 'core-js',
            'vue-router': 'vue-router',
            'vuex': 'vuex',
            'node-fetch': 'node-fetch',
            'vee-validate': 'vee-validate'
        },
        resolve: {
			alias: {
				'vue$': path.resolve('../../node_modules/vue/dist/vue.esm.js')
            }
		},
        performance: {
            hints: false
        },
        optimization: {
            minimize: (process.env.NODE_ENV === 'production'),
            minimizer: [new TerserPlugin()]
        }
    }
    // },
    // chainWebpack: config => {
    //     // Compile les blocs <i18n> (YAML) des composants .vue, comme dans opensilex-front.
    //     // Le loader renseigne component.options.__i18n, que le cœur fusionne dans l'i18n
    //     // global au chargement du module (OpenSilexVuePlugin.loadComponentTranslations).
    //     // Les loaders s'exécutent de bas en haut : yaml-loader puis vue-i18n-loader.
    //     config.module
    //         .rule("i18n")
    //         .resourceQuery(/blockType=i18n/)
    //         .type('javascript/auto')
    //         .use("i18n")
    //         .loader("@kazupon/vue-i18n-loader")
    //         .end()
    //         .use('yaml')
    //         .loader('yaml-loader')
    //         .end()
    // }
};