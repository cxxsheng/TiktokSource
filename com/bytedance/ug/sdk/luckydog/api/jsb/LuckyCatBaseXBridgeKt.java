package com.bytedance.ug.sdk.luckydog.api.jsb;

import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes5.dex */
public final class LuckyCatBaseXBridgeKt {
    public static final JSONArray getJSONArrayByKey(XReadableMap xReadableMap, String str) {
        XReadableArray xReadableArrayOptArray = XCollectionsKt.optArray(xReadableMap, str, null);
        if (xReadableArrayOptArray != null) {
            return XReadableJSONUtils.INSTANCE.xReadableArrayToJSONArray(xReadableArrayOptArray);
        }
        return new JSONArray();
    }

    public static final Map LIZ(String str, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        map.put("bridge_version", "bridge_version");
        linkedHashMap.put("data", map);
        linkedHashMap.put("code", 1);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("msg", str);
        return linkedHashMap;
    }
}
