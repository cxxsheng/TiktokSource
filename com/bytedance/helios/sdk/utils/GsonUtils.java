package com.bytedance.helios.sdk.utils;

import X.C1247580iSf;
import X.C1247740iSv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class GsonUtils {
    public static final Gson LIZ;

    static {
        new GsonUtils();
        LIZ = new Gson();
    }

    @JvmStatic
    public static final String LIZJ(Object obj) {
        if (obj == null) {
            return "";
        }
        String json = GsonProtectorUtils.toJson(LIZ, obj);
        Intrinsics.checkExpressionValueIsNotNull(json, "INSTANCE.toJson(o)");
        return json;
    }

    @JvmStatic
    public static final <T> T LIZ(String str, Class<T> cls) {
        try {
            return (T) LIZ.fromJson(str, (Class) cls);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.sd.ut.GsonUtils", "fj", "java/lang/Exception", ProfileManager.VERSION);
            Pair[] pairArr = new Pair[1];
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("json_string", str);
            C1247580iSf.LIZIZ(new C1247740iSv((Thread) null, e, "label_gson_utils", MapsKt__MapsKt.mutableMapOf(pairArr), 17));
            return null;
        }
    }

    @JvmStatic
    public static final <T> T LIZIZ(String str, Type type) {
        try {
            return (T) LIZ.fromJson(str, type);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.sd.ut.GsonUtils", "fj", "java/lang/Exception", ProfileManager.VERSION);
            Pair[] pairArr = new Pair[1];
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("json_string", str);
            C1247580iSf.LIZIZ(new C1247740iSv((Thread) null, e, "label_gson_utils", MapsKt__MapsKt.mutableMapOf(pairArr), 17));
            return null;
        }
    }
}
