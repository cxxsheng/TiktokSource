package com.bytedance.ies.bullet.prefetchv2;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PrefetchConfigKt {
    public static final boolean LIZ(String str) {
        String lowerCase;
        if (str != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            lowerCase = str.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (!Intrinsics.areEqual(lowerCase, FetchV3Method.METHOD_GET) && !Intrinsics.areEqual(lowerCase, "post")) {
            return false;
        }
        return true;
    }

    public static final Map<String, String> toStringMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new LinkedHashMap();
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            if (jSONObject.optJSONObject(key) != null) {
                try {
                    Map<String, String> stringMap = toStringMap(jSONObject.optJSONObject(key));
                    Intrinsics.checkNotNull(stringMap);
                    map.putAll(stringMap);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.pre19.pre84", "tstrma", "java/lang/NullPointerException", ProfileManager.VERSION);
                }
            } else {
                String value = jSONObject.optString(key);
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Intrinsics.checkNotNullExpressionValue(value, "value");
                map.put(key, value);
            }
        }
        return map;
    }
}
