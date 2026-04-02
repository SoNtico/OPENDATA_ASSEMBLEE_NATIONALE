$fileDir = Split-Path -Parent $MyInvocation.MyCommand.Path
cd $fileDir
java '-Dtalend.component.manager.m2.repository=%cd%/../lib' '-Xms256M' '-Xmx1024M' '-Dfile.encoding=UTF-8' -cp 'null' opendata_assemblee_nationale.copy_of_get_info_bdd_0_1.Copy_of_GET_INFO_BDD $args
