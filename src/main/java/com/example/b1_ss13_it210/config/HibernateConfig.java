package com.example.b1_ss13_it210.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
public class HibernateConfig {

    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();

        sessionFactory.setDataSource(dataSource);
        sessionFactory.setPackagesToScan("com.pharmacy.entity");

        Properties props = new Properties();

        // QUAN TRỌNG
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");

        // Tự tạo bảng
        props.put("hibernate.hbm2ddl.auto", "update");

        // Debug SQL
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");

        sessionFactory.setHibernateProperties(props);

        return sessionFactory;
    }
}
