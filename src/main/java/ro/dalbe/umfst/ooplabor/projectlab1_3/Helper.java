/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ro.dalbe.umfst.ooplabor.projectlab1_3;

/**
 *
 * @author alpartorok
 */

import org.json.JSONObject;

public class Helper {
    
    static final String JSONEXAMPLE = "{"
    + "\"firstName\": \"Alpar\","
    + "\"lastName\": \"Torok\""
    + "}";


    public static void decodeJSONgetName(String json)
    {
    
        JSONObject obj;
        obj = new JSONObject(JSONEXAMPLE);
        String fullName = obj.getString("firstName") + " " + obj.getString("lastName");
        System.out.println(fullName);
    
    }
}
