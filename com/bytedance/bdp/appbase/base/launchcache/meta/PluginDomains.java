package com.bytedance.bdp.appbase.base.launchcache.meta;

import X.C2385681IKl;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PluginDomains {
    public final JSONObject LIZ;
    public final HashMap<String, EnumMap<PluginJSB, HashSet<String>>> LIZIZ = new HashMap<>();

    /* loaded from: classes49.dex */
    public enum PluginJSB {
        REQUEST,
        UPLOADFILE,
        DOWNLOADFILE,
        SOCKET,
        WEBVIEW;

        public static final C2385681IKl Companion = new C2385681IKl();
    }

    public final String toString() {
        String string = this.LIZIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "data.toString()");
        return string;
    }

    public PluginDomains(JSONObject jSONObject) {
        this.LIZ = jSONObject;
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String pluginId = itKeys.next();
                EnumMap<PluginJSB, HashSet<String>> enumMap = new EnumMap<>(PluginJSB.class);
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(this.LIZ, pluginId);
                Iterator<String> itKeys2 = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "subJson.keys()");
                while (itKeys2.hasNext()) {
                    String it = itKeys2.next();
                    C2385681IKl c2385681IKl = PluginJSB.Companion;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    c2385681IKl.getClass();
                    PluginJSB pluginJSBLIZ = C2385681IKl.LIZ(it);
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(it);
                    if (pluginJSBLIZ != null && jSONArrayOptJSONArray != null) {
                        HashSet<String> hashSet = new HashSet<>();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i);
                            if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                                hashSet.add(strOptString);
                            }
                        }
                        enumMap.put((EnumMap<PluginJSB, HashSet<String>>) pluginJSBLIZ, (PluginJSB) hashSet);
                    }
                }
                HashMap<String, EnumMap<PluginJSB, HashSet<String>>> map = this.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(pluginId, "pluginId");
                map.put(pluginId, enumMap);
            }
        }
    }

    public final boolean LIZ(String str, String method, String domain) {
        EnumMap<PluginJSB, HashSet<String>> enumMap;
        HashSet<String> hashSet;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(domain, "domain");
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return true;
        }
        PluginJSB.Companion.getClass();
        PluginJSB pluginJSBLIZ = C2385681IKl.LIZ(method);
        if (pluginJSBLIZ == null || (enumMap = this.LIZIZ.get(str)) == null || (hashSet = enumMap.get(pluginJSBLIZ)) == null) {
            return false;
        }
        return hashSet.contains(domain);
    }
}
