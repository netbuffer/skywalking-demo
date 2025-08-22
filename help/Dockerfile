FROM openjdk:8
WORKDIR /
ADD target/*.jar /
ENTRYPOINT java ${JAVA_OPTS} -jar /skywalking-demo.jar
COPY --from=apache/skywalking-java-agent:9.4.0-java8 /skywalking /skywalking
RUN cp /skywalking/agent/optional-plugins/apm-jackson-2.x-plugin-9.4.0.jar \
/skywalking/agent/optional-plugins/apm-mybatis-3.x-plugin-9.4.0.jar \
/skywalking/agent/optional-plugins/apm-quartz-scheduler-2.x-plugin-9.4.0.jar \
/skywalking/agent/optional-plugins/apm-spring-annotation-plugin-9.4.0.jar \
/skywalking/agent/optional-plugins/apm-spring-tx-plugin-9.4.0.jar \
/skywalking/agent/optional-plugins/apm-springmvc-annotation-6.x-plugin-9.4.0.jar \
/skywalking/agent/optional-plugins/apm-trace-ignore-plugin-9.4.0.jar /skywalking/agent/plugins