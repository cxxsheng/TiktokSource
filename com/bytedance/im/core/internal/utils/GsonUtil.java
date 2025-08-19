package com.bytedance.im.core.internal.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.Map;

/* loaded from: classes37.dex */
public class GsonUtil {
    public static IGsonDepend LIZ;
    public static Gson LIZIZ;
    public static Gson LIZJ;
    public static final Gson LIZLLL;

    static {
        GsonBuilder gsonBuilderNewBuilder = getGson().newBuilder();
        gsonBuilderNewBuilder.addSerializationExclusionStrategy(new AnnotationExclusionStrategy());
        LIZLLL = gsonBuilderNewBuilder.create();
    }

    public static Gson getGson() {
        Gson gson = LIZJ;
        if (gson != null) {
            return gson;
        }
        IGsonDepend iGsonDepend = LIZ;
        if (iGsonDepend == null) {
            if (LIZIZ == null) {
                LIZIZ = new Gson();
            }
            return LIZIZ;
        }
        Gson gson2 = iGsonDepend.getGson();
        LIZJ = gson2;
        return gson2;
    }

    public static String convertMap(Map<String, String> map) {
        String json = "";
        if (map != null) {
            try {
                if (map.size() > 0) {
                    json = getGson().toJson(map);
                    return json;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.GsonUtil", "con1ma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return json;
    }

    public static Map<String, String> convertMap(String str) {
        try {
            return (Map) getGson().fromJson(str, new TypeToken<Map<String, String>>() { // from class: com.bytedance.im.core.internal.utils.GsonUtil.1
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.GsonUtil", "con1ma", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
