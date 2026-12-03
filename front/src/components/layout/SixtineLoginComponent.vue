
<template>
  <opensilex-DefaultLoginComponent>
    <template v-slot:loginMedia>
      <b-img
        :src="
          $opensilex.getResourceURI('images/opensilex-login-bg.jpg')
        "
      ></b-img>
    </template>
    <template v-slot:loginLogo>
      <b-img
        :src="
          $opensilex.getResourceURI('images/sixtine-logo.png')
        "
        fluid
        alt="Responsive image"
      ></b-img>
    </template>
    <template v-slot:loginFooter> 
        <b-img
          class="w-50"
          center
          :src="
            $opensilex.getResourceURI('images/logo-marque-inrae.png')
          "
          alt="Responsive image"
        ></b-img>

        <br/>
        <p>
          {{ $t("SixtineLoginComponent.copyright.1" ) }}
          <br />
          {{ $t("SixtineLoginComponent.copyright.2", {
          version: getSIXTINEModuleVersion()
          }) }}
          <br />
          {{ $t("SixtineLoginComponent.copyright.3", {
          version: versionInfo.version
          }) }}
          <br />
          {{
          $t("SixtineLoginComponent.copyright.4", {
          version: versionInfo.version
          })
          }}
        </p>
 
    </template>
  </opensilex-DefaultLoginComponent>
</template>

<script lang="ts">
import { Component, Prop } from "vue-property-decorator";
import Vue from "vue";
import { VersionInfoDTO } from "opensilex-core/index";
import OpenSilexVuePlugin from "../../../../../opensilex-front/front/src/models/OpenSilexVuePlugin";

@Component
export default class SixtineLoginComponent extends Vue {
  versionInfo: VersionInfoDTO = {};
  $opensilex: OpenSilexVuePlugin;
  $t: any;

  created() {
    this.versionInfo = this.$opensilex.versionInfo;
  }
  
  getSIXTINEModuleVersion(){
    for(let module_version_index in this.versionInfo.modules_version){
      let module = this.versionInfo.modules_version[module_version_index]

      console.log(module)
      if(module.name.includes("SixtineModule")){
        return module.version;
      }
    }
    return 'Version undefined'
  }


}
</script>

<style scoped lang="scss">
</style>
 
<i18n>
en:
  SixtineLoginComponent:
    selectLoginMethod: Select login method
    passwordConnectionTitle: Connect with password
    forgotPassword: Forgot password ?
    copyright: 
      1: Sixtine - Information System for eXperimental plant units at INraE
      2: Version {version}
      3: Based on OpenSILEX version {version}
      4: Copyright ©2026 INRAE
fr:
  SixtineLoginComponent:
    selectLoginMethod: Choisir la méthode de connexion
    passwordConnectionTitle: Connexion par mot de passe
    forgotPassword: Mot de passe oublié ?
      1: Sixtine - Système d’Information pour les unités eXpérimenTales du végétal INraE
      2: Version {version}
      3: Basé sur OpenSILEX version {version}
      4: Copyright ©2026 - INRAE
</i18n>