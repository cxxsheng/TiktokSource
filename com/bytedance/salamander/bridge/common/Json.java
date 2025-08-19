package com.bytedance.salamander.bridge.common;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class Json {
    public static final Json LIZ = new Json();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(94));

    public final JSONObject LIZ(Map<?, ?> data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<?, ?> entry : data.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String str = (String) key;
            if (str != null) {
                try {
                    jSONObject.put(str, LIZJ(value));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sal1.br.com.jso10", "map1j", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                throw new NullPointerException("key == null");
            }
        }
        return jSONObject;
    }

    public final JSONArray LIZIZ(Object data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getClass().isArray()) {
            int length = Array.getLength(data);
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < length; i++) {
                jSONArray.put(LIZJ(Array.get(data, i)));
            }
            return jSONArray;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not a primitive data: ");
        sb.append(data.getClass());
        throw new JSONException(StringBuilderCache.release(sb));
    }

    public final Object LIZJ(Object obj) {
        String name;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof JSONArray) && !(obj instanceof JSONObject)) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sal1.br.com.jso10", "wra", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(LIZJ(it.next()));
                }
                return jSONArray;
            }
            if (obj.getClass().isArray()) {
                return LIZIZ(obj);
            }
            if (obj instanceof Map) {
                return LIZ((Map) obj);
            }
            if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
                Package r0 = obj.getClass().getPackage();
                if (r0 != null) {
                    name = r0.getName();
                } else {
                    name = null;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(String.valueOf(name), "java.", false, 2, null)) {
                    return obj.toString();
                }
                return null;
            }
            return obj;
        }
        return obj;
    }
}
