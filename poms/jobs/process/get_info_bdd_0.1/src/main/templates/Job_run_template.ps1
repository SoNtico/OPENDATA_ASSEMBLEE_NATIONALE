$fileDir = Split-Path -Parent $MyInvocation.MyCommand.Path
cd $fileDir
java '-Dtalend.component.manager.m2.repository=%cd%/../lib' '-Xms256M' '-Xmx1024M' -cp 'null' opendata_assemblee_nationale.get_info_bdd_0_1.GET_INFO_BDD --context=DEV $args
