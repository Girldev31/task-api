package sn.isi.l3gl.core.task_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "sn.isi.l3gl.core.task_api",   // package de task-api
        "sn.isi.l3gl.core.task_core"   // package de task-core
})
public class TaskApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskApiApplication.class, args);
	}

}
