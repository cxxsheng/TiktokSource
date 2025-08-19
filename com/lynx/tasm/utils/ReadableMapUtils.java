package com.lynx.tasm.utils;

import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.shadow.text.TextHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes16.dex */
public class ReadableMapUtils {
    public static Map<String, String> ConvertReadableMapToStringStringMap(ReadableMap readableMap) {
        HashMap map = new HashMap();
        HashMap<String, Object> mapAsHashMap = readableMap.asHashMap();
        for (String str : mapAsHashMap.keySet()) {
            Object obj = mapAsHashMap.get(str);
            if (obj instanceof List) {
                map.put(str, android.text.TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (Iterable) obj));
            } else if (obj instanceof Number) {
                map.put(str, TextHelper.formatDoubleToStringManually(((Number) obj).doubleValue()));
            } else if (obj != null) {
                map.put(str, obj.toString());
            }
        }
        return map;
    }
}
