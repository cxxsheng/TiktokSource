package com.bytedance.news.common.settings.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.settings.api.Migration;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JsonUtil {
    public static Boolean toBoolean(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof Integer) {
            Integer num = (Integer) obj;
            if (num.intValue() == 1) {
                return Boolean.TRUE;
            }
            if (num.intValue() == 0) {
                return Boolean.FALSE;
            }
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (!"true".equalsIgnoreCase(str) && !ProfileManager.VERSION.equals(str)) {
                if ("false".equalsIgnoreCase(str) || "0".equals(str)) {
                    return Boolean.FALSE;
                }
                return null;
            }
            return Boolean.TRUE;
        }
        return null;
    }

    public static boolean optBoolean(JSONObject jSONObject, String str) {
        return optBoolean(jSONObject, str, false);
    }

    public static boolean optBoolean(Migration migration, String str) {
        return optBoolean(migration, str, false);
    }

    public static boolean optBoolean(JSONObject jSONObject, String str, boolean z) {
        Boolean bool = toBoolean(jSONObject.opt(str));
        if (bool != null) {
            return bool.booleanValue();
        }
        return z;
    }

    public static boolean optBoolean(Migration migration, String str, boolean z) {
        Object string;
        try {
            string = Boolean.valueOf(migration.getBoolean(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.in.JsonUtil", "optboo", "java/lang/Exception", ProfileManager.VERSION);
            try {
                string = Integer.valueOf(migration.getInt(str));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.news.com.set1.in.JsonUtil", "optboo", "java/lang/Exception", ProfileManager.VERSION);
                string = migration.getString(str);
            }
        }
        Boolean bool = toBoolean(string);
        if (bool != null) {
            return bool.booleanValue();
        }
        return z;
    }
}
