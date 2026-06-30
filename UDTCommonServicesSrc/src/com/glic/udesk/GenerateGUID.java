package com.glic.udesk;

import java.util.UUID;
public class GenerateGUID {

	public static String getGUID(){
		UUID id =java.util.UUID.randomUUID();
		return id.toString();
	}
	
}
