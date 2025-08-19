package com.bytedance.ies.xbridge.utils;

import X.C523490KYe;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class XReadableJSONUtils {
    public static final XReadableJSONUtils INSTANCE = new XReadableJSONUtils();

    public final List<Object> jsonArrayToArray(JSONArray value) throws JSONException {
        Intrinsics.checkNotNullParameter(value, "value");
        ArrayList arrayList = new ArrayList();
        int length = value.length();
        for (int i = 0; i < length; i++) {
            Object obj = value.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "value.get(idx)");
            arrayList.add(obj);
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    public final Map<String, Object> jsonObjectToMap(JSONObject value) throws JSONException {
        Intrinsics.checkNotNullParameter(value, "value");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = value.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(key, "key");
            Object obj = value.get(key);
            Intrinsics.checkNotNullExpressionValue(obj, "value.get(key)");
            linkedHashMap.put(key, obj);
        }
        return MapsKt__MapsKt.toMap(linkedHashMap);
    }

    public final JSONObject xReadableMapToJSONObject(XReadableMap value) {
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject jSONObject = new JSONObject();
        XKeyIterator xKeyIteratorKeyIterator = value.keyIterator();
        while (xKeyIteratorKeyIterator.hasNextKey()) {
            String strNextKey = xKeyIteratorKeyIterator.nextKey();
            switch (C523490KYe.LIZ[value.getType(strNextKey).ordinal()]) {
                case 1:
                    XReadableArray array = value.getArray(strNextKey);
                    if (array == null) {
                        break;
                    } else {
                        jSONObject.put(strNextKey, INSTANCE.xReadableArrayToJSONArray(array));
                        break;
                    }
                case 2:
                    XReadableMap map = value.getMap(strNextKey);
                    if (map == null) {
                        break;
                    } else {
                        jSONObject.put(strNextKey, INSTANCE.xReadableMapToJSONObject(map));
                        break;
                    }
                case 3:
                    jSONObject.put(strNextKey, value.getString(strNextKey));
                    break;
                case 4:
                    jSONObject.put(strNextKey, value.getDouble(strNextKey));
                    break;
                case 5:
                    jSONObject.put(strNextKey, value.getInt(strNextKey));
                    break;
                case 6:
                    jSONObject.put(strNextKey, value.getBoolean(strNextKey));
                    break;
            }
        }
        return jSONObject;
    }

    public final JSONArray xReadableArrayToJSONArray(XReadableArray value) {
        Intrinsics.checkNotNullParameter(value, "value");
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = value.toList().iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            switch (C523490KYe.LIZ[value.getType(i).ordinal()]) {
                case 1:
                    XReadableArray array = value.getArray(i);
                    if (array == null) {
                        break;
                    } else {
                        jSONArray.put(INSTANCE.xReadableArrayToJSONArray(array));
                        break;
                    }
                case 2:
                    XReadableMap map = value.getMap(i);
                    if (map == null) {
                        break;
                    } else {
                        jSONArray.put(INSTANCE.xReadableMapToJSONObject(map));
                        break;
                    }
                case 3:
                    jSONArray.put(value.getString(i));
                    break;
                case 4:
                    jSONArray.put(value.getDouble(i));
                    break;
                case 5:
                    jSONArray.put(value.getInt(i));
                    break;
                case 6:
                    jSONArray.put(value.getBoolean(i));
                    break;
            }
            i = i2;
        }
        return jSONArray;
    }
}
