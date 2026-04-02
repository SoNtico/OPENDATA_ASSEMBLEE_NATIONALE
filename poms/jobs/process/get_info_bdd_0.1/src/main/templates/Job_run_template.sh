#!/bin/sh
cd `dirname $0`
ROOT_PATH=`pwd`
java -Dtalend.component.manager.m2.repository=$ROOT_PATH/../lib -Xms256M -Xmx1024M -cp ${talend.job.sh.classpath} opendata_assemblee_nationale.get_info_bdd_0_1.GET_INFO_BDD --context=DEV "$@"
