package com.example.multidb.config;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.LocalEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(entityManagerFactoryRef = "db1EntityManager",transactionManagerRef = "db1TransactionManager",basePackages = "com.example.multidb.Repo.course")
public class Db1Config {

    @Bean
    @ConfigurationProperties(prefix = "db1.datasource")
    public DataSource db1Datasource(){
        return DataSourceBuilder.create().build();
    }
    @Bean
    public LocalContainerEntityManagerFactoryBean db1EntityManager(EntityManagerFactoryBuilder emfb1){
        HashMap<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto","create");
        properties.put("hibernate.dialect","org.hibernate.dialect.PostgreSQLDialect");
        properties.put("hibernate.show_sql","true");
        properties.put("hibernate.format_sql","true");
        return emfb1.dataSource(db1Datasource()).packages("com.example.multidb.model.course").properties(properties).persistenceUnit("multidb").build();
    }
    //Transaction
    @Bean
    @Primary
    public PlatformTransactionManager db1TransactionManager(@Qualifier("db1EntityManager") EntityManagerFactory factory){
        return new JpaTransactionManager(factory);
    }
}
