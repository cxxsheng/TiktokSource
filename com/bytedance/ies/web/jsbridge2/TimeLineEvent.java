package com.bytedance.ies.web.jsbridge2;

import X.C1519850pXo;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes26.dex */
public class TimeLineEvent implements Serializable {
    public final long elapsedTimestamp;
    public final HashMap<String, Object> extra;
    public final String label;
    public final String message;
    public final String time;
    public final long timeInMillis;

    public static class Constants {
        public static String LABEL_CALL_ORIGIN_URL = "label_call_origin_url";
        public static String LABEL_CREATE_JAVA_CALL = "label_create_java_call";
        public static String LABEL_PRE_CALL_ORIGIN_URL = "label_pre_call_origin_url";
        public static String LABEL_PRE_HANDLE_ORIGIN_URL = "label_pre_handle_origin_url";
    }

    public long getElapsedTimestamp() {
        return this.elapsedTimestamp;
    }

    public HashMap<String, Object> getExtra() {
        return this.extra;
    }

    public String getLabel() {
        return this.label;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTime() {
        return this.time;
    }

    public long getTimeInMillis() {
        return this.timeInMillis;
    }

    public TimeLineEvent(C1519850pXo c1519850pXo) {
        this.label = c1519850pXo.LIZ;
        this.message = null;
        this.time = c1519850pXo.LIZIZ;
        this.extra = c1519850pXo.LJ;
        this.elapsedTimestamp = c1519850pXo.LIZLLL;
        this.timeInMillis = c1519850pXo.LIZJ;
    }
}
