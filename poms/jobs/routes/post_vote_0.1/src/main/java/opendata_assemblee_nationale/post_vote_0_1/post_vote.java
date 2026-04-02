// ============================================================================
//
// Copyright (c) 2006-2015, Talend SA
//
// Ce code source a été automatiquement généré par_Talend Open Studio for ESB
// / Soumis à la Licence Apache, Version 2.0 (la "Licence") ;
// votre utilisation de ce fichier doit respecter les termes de la Licence.
// Vous pouvez obtenir une copie de la Licence sur
// http://www.apache.org/licenses/LICENSE-2.0
// 
// Sauf lorsqu'explicitement prévu par la loi en vigueur ou accepté par écrit, le logiciel
// distribué sous la Licence est distribué "TEL QUEL",
// SANS GARANTIE OU CONDITION D'AUCUNE SORTE, expresse ou implicite.
// Consultez la Licence pour connaître la terminologie spécifique régissant les autorisations et
// les limites prévues par la Licence.


package opendata_assemblee_nationale.post_vote_0_1;

        import beans.JSONToHeadersBean ;
        import java.io.File ;
        import java.io.FileWriter ;
        import java.io.Writer ;
        import java.util.HashMap ;
        import java.util.Iterator ;
        import java.util.Map ;
        import java.util.Properties ;
        import java.util.Set ;
        import org.apache.* ;
        import org.apache.camel.CamelContext ;
        import org.apache.commons.lang.StringUtils ;
        import org.postgresql.ds.PGSimpleDataSource ;
        import routines.* ;
        import routines.TalendString ;
        import routines.system.* ;
        import routines.system.api.TalendESBRoute ;

/**
 * Job: post_vote Purpose: Récupération de nouveau vote<br>
 * Description: ##########
DATE DE CREATION : 01/04/2026
DATE DE MODIFICATION :
VERSION : 0.1
AUTEUR : Koukeb Sofiane
DESCRIPTION : CREATION DE LA ROUTE
########## <br>
 * @author user@talend.com
 * @version 8.0.1.20211109_1610
 * @status 
 */

    public class post_vote extends org.apache.camel.builder.RouteBuilder implements TalendESBRoute {

    private boolean inOSGi = routines.system.BundleUtils.inOSGi();

    private boolean inMS = false;

	private static Object arguments;


	public void setArguments(Object arguments) {
		this.inOSGi = true;
		post_vote.arguments = arguments;
		
		if (null != context && null != context.getProperty("context")) {
			contextStr = (String) context.getProperty("context");
		}
		
	}

	public <T> Map<String, T> getArguments(Object props,Class c){
		if (props != null) {
			try {
				java.lang.reflect.Field propertiesField = props.getClass().getDeclaredField("properties");
				propertiesField.setAccessible(true);
				java.util.Dictionary p = (java.util.Dictionary) propertiesField.get(props);
				java.util.Map<String,T> result = new java.util.HashMap<>();

				if(p !=null ){
					for (java.util.Enumeration<String> keys = p.keys(); keys.hasMoreElements();) {
						String key = keys.nextElement();
						if(c.equals(String.class)){
							result.put(key, (T) String.valueOf(p.get(key)));
						}else{
							result.put(key, (T) p.get(key));
						}

				    }
				}

			    return result;

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return null;
	}

    private String propertyToString(Object obj){
        if(obj!=null && obj instanceof java.util.Date){
            return String.format("yyyy-MM-dd HH:mm:ss;%tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS",obj);
        }else{
            return String.valueOf(obj);
        }
    }


            @Override
            public void configure() throws java.lang.Exception {
                doConfig();
            }

			class DefaultRegistry extends org.apache.camel.support.DefaultRegistry{
			
				private org.apache.camel.spi.Registry registry = null;
				
				public DefaultRegistry(org.apache.camel.spi.Registry registry){
					this.registry = registry;
				}
		
				public void put(String k, Object v) {
					registry.bind(k, (v == null) ? Object.class: v.getClass(), v);
				}
				
				public Object get(String k) {
					return registry.lookupByName(k);
				}
		
			}

            public void destroy() {

            }

            public void doConfig() throws java.lang.Exception {
                final /*org.apache.camel.model.Model*/CamelContext camelContext = getContext();
                
				camelContext.setDebugging(true);
				camelContext.setBacklogTracing(true);
		        org.apache.camel.spi.Registry realRegistry = camelContext.getRegistry();
		        
		        if (realRegistry == null) {
		            realRegistry = new org.apache.camel.support.DefaultRegistry();
		        }
		        
		        DefaultRegistry registry = new DefaultRegistry(realRegistry);
		        
		        ((org.apache.camel.impl.DefaultCamelContext) camelContext).setRegistry(realRegistry);
				
			// add notifier
			java.util.Collection<org.apache.camel.management.JmxNotificationEventNotifier> jmxEventNotifiers = camelContext
				.getRegistry().findByType(
					org.apache.camel.management.JmxNotificationEventNotifier.class);
			if (jmxEventNotifiers != null && !jmxEventNotifiers.isEmpty()) {
			    camelContext.getManagementStrategy().addEventNotifier(
				    jmxEventNotifiers.iterator().next());
			}
				



                	
                	if(inOSGi){
						
					}
                	
                    //read context values
                    readContextValues(contextStr);


                // 1. Création de la source de données PostgreSQL
org.postgresql.ds.PGSimpleDataSource ds = new org.postgresql.ds.PGSimpleDataSource();
ds.setServerNames(new String[]{"localhost"});
ds.setDatabaseName("OPENDATA_ASSEMBLEE_NATIONALE");
ds.setUser("postgres");
ds.setPassword("1234");

// 2. Enregistrement FORCÉ dans le registre Camel
// C'est cette ligne qui résout l'erreur "DataSource must be configured"
getContext().getRegistry().bind("opendata_assemblee_nationale", ds);

String jobName = camelContext.getName();

Set<String> systemPropertiesNames = context.stringPropertyNames();
Iterator<String> systemIterator = systemPropertiesNames.iterator();

while(systemIterator.hasNext()) {
	String setElement = systemIterator.next();
	if (!Relational.ISNULL(System.getenv(setElement))) {
	context.put(setElement,System.getenv(setElement));
	}			
}
context.work_http_consume = (String) context.getProperty("work_http_consume");
context.work_queue_cortex = (String) context.getProperty("work_queue_cortex");
context.work_queue_dead = (String) context.getProperty("work_queue_dead");

                    registry.put("JSONToHeadersBean", new beans.JSONToHeadersBean());
                                javax.jms.ConnectionFactory jmsConnectionFactory_cMQConnectionFactory_1 =
                                    new org.apache.activemq.ActiveMQConnectionFactory("tcp://localhost:61616");

                        if(camelContext.getComponent("cMQConnectionFactory1")==null){
                            camelContext.addComponent("cMQConnectionFactory1",
                                org.apache.camel.component.jms.JmsComponent.jmsComponent(jmsConnectionFactory_cMQConnectionFactory_1));
                            }

		errorHandler(deadLetterChannel("direct:unknown_error")
);
		from("direct:unknown_error")
.routeId("post_vote_cDirect_1_@unknownError")		 			.setHeader("error").simple("${exception.class} occured in " + jobName + " : ${exception.localizedMessage}")		 			.setHeader("errorClass").simple("${exception.class}").id("post_vote_cSetHeader_1_Error Description")			.to("direct:customErrorHandling")
.id("post_vote_cDirect_3_@customErrorHandling");
		from("direct:customErrorHandling")
.routeId("post_vote_cDirect_2_@customErrorHandling")			.to("jms:queue:" +context.work_queue_dead + "?connectionFactory=jmsFactory&requestTimeout=10000&disableReplyTo=true")
.id("post_vote_cMessagingEndpoint_1_Q.DEAD")		 			.setHeader("businessStatus").constant("ERROR").id("post_vote_cSetHeader_2_Cortex KO")			.to("direct:toCortex")
.id("post_vote_cDirect_4_@toCortex");
		from("direct:toCortex")
.routeId("post_vote_cDirect_5_@toCortex")		 			.setHeader("businessEndDate").simple("${date:now:yyyy-MM-dd'T'HH:mm:ss.SSSZ}").id("post_vote_cSetHeader_3_Cortex")			.to("jms:queue:" +context.work_queue_cortex + "?connectionFactory=jmsFactory&requestTimeout=10000&disableReplyTo=true")
.id("post_vote_cMessagingEndpoint_2_CORTEX");
			from("jetty://"+context.work_http_consume)

.routeId("post_vote_cHttp_1_post")		 			.setHeader("businessName").constant("jobname")		 			.setHeader("businessStartDate").simple("${date:now:yyyy-MM-dd'T'HH:mm:ss}").id("post_vote_cSetHeader_4_Cortex")
				.bean(beans.JSONToHeadersBean.class, "jsonToHeaders").id("post_vote_cBean_1_getData")			.to("sql:insert into dwh.\"VOTE\" (depute_code, loi_code, vote_code) values (:#depute_code, :#loi_code, :#vote_code::integer)?dataSource=#opendata_assemblee_nationale")
.id("post_vote_cMessagingEndpoint_3")		 			.setHeader("businessStatus").constant("OK").id("post_vote_cSetHeader_5_Cortex OK")			.to("direct:toCortex")
.id("post_vote_cDirect_6_@toCortex");	}
	private org.apache.camel.main.Main main;

    private void run() throws java.lang.Exception {
        main = new org.apache.camel.main.Main() {

            protected CamelContext createCamelContext() {
                final org.apache.camel.impl.DefaultCamelContext camelContext =
                    new org.apache.camel.spring.SpringCamelContext(
                        new org.springframework.context.support.ClassPathXmlApplicationContext("META-INF/spring/post_vote.xml"));
                        camelContext.setName("post_vote");
                        camelContext.getRegistry().bind("post_vote", registry.lookupByName("post_vote"));

						
                return camelContext;
            }
        };

        //add route
        
		main.bind("post_vote", this);
		
        main.run();
    }

	public void stop() throws java.lang.Exception {
		if(main != null) {
			main.stop();
		}
	}

	public void shutdown() throws java.lang.Exception {
		if(main != null) {
			main.shutdown();
		}
	}

	

        private final ContextProperties context = new ContextProperties();

        public static class ContextProperties extends Properties {
        
		public String getProperty(String key) {

			String rs = null;

			if (arguments != null) {
				try {
				
					if(arguments instanceof java.util.HashMap) {
						rs = (String)((java.util.HashMap)arguments).get(key);
					}else {
					
						java.lang.reflect.Method getProperty = arguments.getClass()
								.getDeclaredMethod("getProperty",
										new Class[] { String.class });
						getProperty.setAccessible(true);
						
						rs = (String) getProperty.invoke(arguments, key);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			if (rs == null) {
				rs = super.getProperty(key);
			}

			return rs;
		}
        
            public void synchronizeContext() {
                    if(work_queue_cortex != null){
                        this.setProperty("work_queue_cortex", work_queue_cortex.toString());
                    }
                    if(work_queue_dead != null){
                        this.setProperty("work_queue_dead", work_queue_dead.toString());
                    }
                    if(work_http_consume != null){
                        this.setProperty("work_http_consume", work_http_consume.toString());
                    }
                    if(DIR_RACINE != null){
                        this.setProperty("DIR_RACINE", DIR_RACINE.toString());
                    }
                    if(P_VAR_LOG_Dir != null){
                        this.setProperty("P_VAR_LOG_Dir", P_VAR_LOG_Dir.toString());
                    }
                    if(P_VAR_LOG_Filename != null){
                        this.setProperty("P_VAR_LOG_Filename", P_VAR_LOG_Filename.toString());
                    }
            }
        

		public String work_queue_cortex;
		public String getWork_queue_cortex() {
			return this.work_queue_cortex;
		}

		
		public String work_queue_dead;
		public String getWork_queue_dead() {
			return this.work_queue_dead;
		}

		
		public String work_http_consume;
		public String getWork_http_consume() {
			return this.work_http_consume;
		}

		
		public String DIR_RACINE;
		public String getDIR_RACINE() {
			return this.DIR_RACINE;
		}
		public String P_VAR_LOG_Dir;
		public String getP_VAR_LOG_Dir() {
			return this.P_VAR_LOG_Dir;
		}

		
		public String P_VAR_LOG_Filename;
		public String getP_VAR_LOG_Filename() {
			return this.P_VAR_LOG_Filename;
		}

		
	}

	private static String contextStr = "Default";

	
	public void setContextName(String contextName){
		contextStr = contextName;
	}


	private final Properties context_param = new Properties();


        public static void main(String[] args){
            int exitCode = new post_vote().runJobInTOS(args);
            if(exitCode != 0) {
                System.exit(exitCode);
            }
        }


    @Override
    public String[][] runJob(String[] args) {
		int exitCode = runJobInTOS(args);
		return new String[][] { { Integer.toString(exitCode) } };
    }

    @Override
    public int runJobInTOS(String[] args) {
		String lastStr = "";
        for (String arg : args) {
        	if (arg.equalsIgnoreCase("--context_param")) {
                lastStr = arg;
            } else if (lastStr.equals("")) {
                evalParam(arg);
            } else {
                evalParam(lastStr + " " + arg);
                lastStr = "";
            }
        }

		try {
			run();
		} catch (java.lang.Exception e) {
			System.err.println(e.getMessage());
			e.printStackTrace();
			return 1;
		}
		return 0;
	}

            private boolean contextValuesRead = false;

            /**
             * read context values from specified context
             * @parameter contextName : the name of context while will be used
             */
            private void readContextValues(String contextName){
                if (contextValuesRead) {
                    return;
                }
                contextValuesRead = true;
                try {
                    java.io.InputStream inContext = post_vote.class.getClassLoader().getResourceAsStream("opendata_assemblee_nationale/post_vote_0_1/contexts/"+contextName+".properties");

                    if (inContext!=null) {
                        try {
                            context.load(inContext);
				if (null != 
								getContext()
							
				.hasComponent("post_vote_properties")) {
				
					
						org.apache.camel.component.properties.PropertiesComponent props = (org.apache.camel.component.properties.PropertiesComponent) getContext().getComponent("TestR_properties");
					
	                
	                	context.putAll(props.getOverrideProperties());
				}
                        } finally {
                            inContext.close();
                        }
                    }else{
                        //print info and job continue to run, for case: context_param is not empty.
                        System.err.println("Could not find the context " + contextName);
                    }

                    if(!context_param.isEmpty()) {
                        context.putAll(context_param);
                    }
                            context.work_queue_cortex=(String) context.getProperty("work_queue_cortex");
                            context.work_queue_dead=(String) context.getProperty("work_queue_dead");
                            context.work_http_consume=(String) context.getProperty("work_http_consume");
                            context.DIR_RACINE=(String) context.getProperty("DIR_RACINE");
                            context.P_VAR_LOG_Dir=(String) context.getProperty("P_VAR_LOG_Dir");
                            context.P_VAR_LOG_Filename=(String) context.getProperty("P_VAR_LOG_Filename");
                } catch (java.io.IOException ie) {
                    System.err.println("Could not load context "+contextName);
                    ie.printStackTrace();
                }
            }
    

	private void evalParam(String arg) {
        if (arg.startsWith("--context=")) {
            contextStr = arg.substring(10);
        }else if (arg.startsWith("--context_param")) {
            String keyValue = arg.substring(16);
            int index = -1;
            if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
                context_param.put(keyValue.substring(0, index), keyValue.substring(index + 1));
            }
        }
	}
}

