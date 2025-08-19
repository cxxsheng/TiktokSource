package com.bytedance.ies.argus.util;

import X.C1524950pg2;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ArgusGsonUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(33));

    public static JSONObject LIZ(Object obj) {
        Gson gson = (Gson) LIZ.getValue();
        Intrinsics.checkNotNullParameter(gson, "<this>");
        try {
            if (obj == null) {
                return new JSONObject();
            }
            return new JSONObject(gson.toJson(obj));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.uti.gso9", "saftjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public static Object LIZIZ(Class clazz, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = null;
        ?? FromJson = 0;
        if (jSONObject != null) {
            try {
                FromJson = ((Gson) LIZ.getValue()).fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), clazz);
                return FromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ar.uti.arg", "saf1fjsonobtcla", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("safelyFromMapToClass error ");
                sb.append(e);
                sb.append(": ");
                sb.append(jSONObject);
                C1524950pg2.LIZIZ("GsonUtils", StringBuilderCache.release(sb), FromJson, 12);
                obj = FromJson;
            }
        }
        return obj;
    }
}
