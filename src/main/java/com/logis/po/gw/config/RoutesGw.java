package com.logis.po.gw.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoutesGw {
    @Bean
    public RouteLocator routesGateway(RouteLocatorBuilder gwBuilder) {
        return gwBuilder.routes()           
                .route(route -> route.path("/api-Neumaticos/**").uri("http://api-neumaticos-po-svc.portal-operaciones:8080/"))
                .route(route -> route.path("/apiadmin/**").uri("http://api-admin-po-svc.portal-operaciones:8080/"))
                .route(route -> route.path("/api-accesos-distribucion-svc/api-accesos-dist/**").uri("http://api-accesos-distribucion-svc.apis-distribucion:8080/"))
                .route(route -> route.path("/api-Frabel/**").uri("http://api-frabel-po-svc.portal-operaciones:8080/"))
                .route(route -> route.path("/reporte-spooler/**").uri("http://api-rs-po-svc.portal-operaciones:8080/"))
                .build();
    }
}
