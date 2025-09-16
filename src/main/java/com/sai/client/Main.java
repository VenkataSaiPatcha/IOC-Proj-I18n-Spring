package com.sai.client;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sai.config.AppConfig;

public class Main 
{
	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext
				(AppConfig.class);
				
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter language code");
		String language = sc.next();
		System.out.println("Enter country code");
		String country  = sc.next();
		
		//Locale locale = new Locale(language, country);
		Locale locale = Locale.of(language,country);
		
		String msg1 = ctx.getMessage("welcome.msg", new Object[] {"sai"}, locale);
		String msg2 = ctx.getMessage("goodbye.msg",new Object[] {} ,locale);
		String msg3 = ctx.getMessage("application.title", new Object[] {}, locale);
		String msg4 = ctx.getMessage("wish.message", new Object[] {},locale);
		System.out.println(msg1+"----"+msg2+"---"+msg3+"----"+msg4);
		ctx.close();
		sc.close();
	}

}
