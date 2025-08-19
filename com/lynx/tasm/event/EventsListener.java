package com.lynx.tasm.event;

import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class EventsListener {
    public static final String TYPE = "type";
    public String functionName;
    public String lepusFunctionName;
    public String lepusType;
    public String name;
    public String type;

    public static Map<String, EventsListener> convertEventListeners(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < readableArray.size(); i++) {
            ReadableMap map2 = readableArray.getMap(i);
            String string = map2.getString("name");
            EventsListener eventsListener = (EventsListener) map.get(string);
            if (eventsListener == null) {
                eventsListener = new EventsListener(string, map2.getString("type"), map2.getString("function"), map2.getString("lepusType"), map2.getString("lepusFunction"));
            } else {
                if (eventsListener.type == null && eventsListener.functionName == null) {
                    eventsListener.type = map2.getString("type");
                    eventsListener.functionName = map2.getString("function");
                }
                if (eventsListener.lepusType == null && eventsListener.lepusFunctionName == null) {
                    eventsListener.lepusType = map2.getString("lepusType");
                    eventsListener.lepusFunctionName = map2.getString("lepusFunction");
                }
            }
            map.put(eventsListener.name, eventsListener);
        }
        return map;
    }

    public EventsListener(String str, String str2, String str3, String str4, String str5) {
        this.name = str;
        this.type = str2;
        this.functionName = str3;
        this.lepusType = str4;
        this.lepusFunctionName = str5;
    }
}
