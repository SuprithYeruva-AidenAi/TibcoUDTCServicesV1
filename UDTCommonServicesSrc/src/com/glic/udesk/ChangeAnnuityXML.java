package com.glic.udesk;

public class ChangeAnnuityXML {
	public ChangeAnnuityXML(){	
	}
	
	public String AddAgentXMLElement(String inputXML){
		String st1 = inputXML.replaceAll("</PercentShare>", "</PercentShare></JSON><JSON>");
        String st2 = st1.replaceAll("<PercentShare/>", "<PercentShare/></JSON><JSON>");
        String st3 = st2.replaceAll("<PercentShare />", "<PercentShare /></JSON><JSON>");
        String st4 = st3.replaceAll("<JSON></JSON>", "</JSON>");
        String st5 = "<JSON>" + st4;
        
		return st5;
	}
	public String AddPeopleXMLElement(String inputXML){
		String replaceString=inputXML.replaceAll("<AssociationCode>","</JSON><JSON><AssociationCode>");
		String finalReplace= replaceString.replaceAll("<JSON></JSON>", "<JSON>");
		return finalReplace + "</JSON>";
	}
}