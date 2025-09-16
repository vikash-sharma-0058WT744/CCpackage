

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
import com.softwareag.is.log.Log;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
// --- <<IS-END-IMPORTS>> ---

public final class CCpackage

{
	// ---( internal utility methods )---

	final static CCpackage _instance = new CCpackage();

	static CCpackage _newInstance() { return new CCpackage(); }

	static CCpackage _cast(Object o) { return (CCpackage)o; }

	// ---( server methods )---




	public static final void LogService (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(LogService)>> ---
		// @sigtype java 3.5
		// [i] field:0:required stringData
		// [o] field:0:required StringOutput
		final Logger logger = LogManager.getLogger("Data from Java serfvice");
		// --- <<IS-END>> ---

                
	}

	// --- <<IS-START-SHARED>> ---
	
	public static final void logMessage(IData pipeline) throws ServiceException {
	    //IDataCursor cursor = pipeline.getCursor();
	    
	    
	
	 // pipeline
	 IDataCursor cursor = pipeline.getCursor();
	 	String	stringData = IDataUtil.getString( cursor, "stringData" );
	 	cursor.destroy();
	
	 // pipeline
	
	
	   // String message = "Default log message";
	   // if (cursor.first("message")) {
	    //    message = (String) cursor.getValue();
	   // }
	    
	   java.util.logging.Logger.getLogger("logging from JavaService", stringData);
	   Logger logger= LogManager.getLogger("logging from JavaService");
	   logger.info("Logging the data using logger");
	 
	   // logger.info("Logging from WebMethods Java Service: {}", message);
	
	    //cursor.destroy();
	    
	    
	    String StringOutput = "Logging Done";
	
	 IDataUtil.put( cursor, "StringOutput", StringOutput );
	 cursor.destroy();
	 
	 
	
	    // Put result back into pipeline
	       // IDataUtil.put(cursor, "output", output);
	
	
	}
		
	// --- <<IS-END-SHARED>> ---
}

