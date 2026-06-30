package udtsharedmodule;

public class JSONDateToDate {
    public String getDatefromJSONDate(String DateTimestamp){    	
        long unixTime = new Long(DateTimestamp).longValue();        
        unixTime = unixTime + 3600000;        
        //java.util.Date date = new java.util.Date(unixTime);        
        String java_date = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date (unixTime));        
        //java.text.SimpleDateFormat jdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        //String java_date = jdf.format(date);
        return java_date;    
    }
}