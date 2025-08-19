package com.ss.ugc.android.editor.core.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* loaded from: classes10.dex */
public class GsonUtil {
    public static final Gson LIZ;
    public static final Gson LIZIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.serializeNulls();
        LIZ = gsonBuilder.create();
        GsonBuilder gsonBuilder2 = new GsonBuilder();
        gsonBuilder2.serializeNulls();
        LIZIZ = gsonBuilder2.create();
        GsonBuilder gsonBuilder3 = new GsonBuilder();
        gsonBuilder3.serializeNulls();
        gsonBuilder3.setPrettyPrinting();
        gsonBuilder3.create();
    }

    public static String LIZIZ(Object obj) {
        Gson gson = LIZ;
        if (obj != null && gson != null) {
            try {
                return gson.toJson(obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.ut.GsonUtil", "tj", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static <T> T LIZ(String str, Class<T> cls) {
        Gson gson = LIZIZ;
        if (gson != null) {
            try {
                return (T) gson.fromJson(str, (Class) cls);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.ut.GsonUtil", "fj", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
