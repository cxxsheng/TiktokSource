package com.bytedance.ies.xbridge;

import X.C523480KYd;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class XCollectionsKt {
    public static final List<Object> toObjectList(XReadableArray xReadableArray) {
        Intrinsics.checkNotNullParameter(xReadableArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int size = xReadableArray.size();
        for (int i = 0; i < size; i++) {
            switch (C523480KYd.LIZ[xReadableArray.getType(i).ordinal()]) {
                case 1:
                    arrayList.add(xReadableArray.getString(i));
                    break;
                case 2:
                    arrayList.add(Double.valueOf(xReadableArray.getDouble(i)));
                    break;
                case 3:
                    arrayList.add(Boolean.valueOf(xReadableArray.getBoolean(i)));
                    break;
                case 4:
                    arrayList.add(Integer.valueOf(xReadableArray.getInt(i)));
                    break;
                case 5:
                    XReadableMap map = xReadableArray.getMap(i);
                    if (map != null) {
                        arrayList.add(toObjectMap(map));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    XReadableArray array = xReadableArray.getArray(i);
                    if (array != null) {
                        arrayList.add(toObjectList(array));
                        break;
                    } else {
                        break;
                    }
            }
        }
        return arrayList;
    }

    public static final Map<String, Object> toObjectMap(XReadableMap xReadableMap) {
        Intrinsics.checkNotNullParameter(xReadableMap, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        XKeyIterator xKeyIteratorKeyIterator = xReadableMap.keyIterator();
        while (xKeyIteratorKeyIterator.hasNextKey()) {
            String strNextKey = xKeyIteratorKeyIterator.nextKey();
            switch (C523480KYd.LIZ[xReadableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    linkedHashMap.put(strNextKey, xReadableMap.getString(strNextKey));
                    break;
                case 2:
                    linkedHashMap.put(strNextKey, Double.valueOf(xReadableMap.getDouble(strNextKey)));
                    break;
                case 3:
                    linkedHashMap.put(strNextKey, Boolean.valueOf(xReadableMap.getBoolean(strNextKey)));
                    break;
                case 4:
                    linkedHashMap.put(strNextKey, Integer.valueOf(xReadableMap.getInt(strNextKey)));
                    break;
                case 5:
                    XReadableMap map = xReadableMap.getMap(strNextKey);
                    if (map == null) {
                        break;
                    } else {
                        linkedHashMap.put(strNextKey, toObjectMap(map));
                        break;
                    }
                case 6:
                    XReadableArray array = xReadableMap.getArray(strNextKey);
                    if (array == null) {
                        break;
                    } else {
                        linkedHashMap.put(strNextKey, toObjectList(array));
                        break;
                    }
            }
        }
        return linkedHashMap;
    }

    public static final XReadableArray optArray(XReadableMap xReadableMap, String name, XReadableArray xReadableArray) {
        Intrinsics.checkNotNullParameter(xReadableMap, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!xReadableMap.hasKey(name)) {
            return xReadableArray;
        }
        XDynamic xDynamic = xReadableMap.get(name);
        if (xDynamic.getType() == XReadableType.Array) {
            return xDynamic.asArray();
        }
        return xReadableArray;
    }

    public static final boolean optBoolean(XReadableMap xReadableMap, String name, boolean z) {
        Intrinsics.checkNotNullParameter(xReadableMap, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!xReadableMap.hasKey(name)) {
            return z;
        }
        XDynamic xDynamic = xReadableMap.get(name);
        if (xDynamic.getType() == XReadableType.Boolean) {
            return xDynamic.asBoolean();
        }
        return z;
    }

    public static final double optDouble(XReadableMap xReadableMap, String name, double d) {
        Intrinsics.checkNotNullParameter(xReadableMap, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!xReadableMap.hasKey(name)) {
            return d;
        }
        XDynamic xDynamic = xReadableMap.get(name);
        if (xDynamic.getType() == XReadableType.Number) {
            return xDynamic.asDouble();
        }
        return d;
    }

    public static final int optInt(XReadableMap xReadableMap, String name, int i) {
        Intrinsics.checkNotNullParameter(xReadableMap, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!xReadableMap.hasKey(name)) {
            return i;
        }
        XDynamic xDynamic = xReadableMap.get(name);
        if (xDynamic.getType() == XReadableType.Int) {
            return xDynamic.asInt();
        }
        return i;
    }

    public static final XReadableMap optMap(XReadableMap xReadableMap, String name, XReadableMap xReadableMap2) {
        Intrinsics.checkNotNullParameter(xReadableMap, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!xReadableMap.hasKey(name)) {
            return xReadableMap2;
        }
        XDynamic xDynamic = xReadableMap.get(name);
        if (xDynamic.getType() == XReadableType.Map) {
            return xDynamic.asMap();
        }
        return xReadableMap2;
    }

    public static final String optString(XReadableMap xReadableMap, String name, String defaultValue) {
        Intrinsics.checkNotNullParameter(xReadableMap, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (!xReadableMap.hasKey(name)) {
            return defaultValue;
        }
        XDynamic xDynamic = xReadableMap.get(name);
        if (xDynamic.getType() == XReadableType.String) {
            return xDynamic.asString();
        }
        return defaultValue;
    }

    public static final String optStringOrNull(XReadableMap xReadableMap, String name, String str) {
        Intrinsics.checkNotNullParameter(xReadableMap, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!xReadableMap.hasKey(name)) {
            return str;
        }
        XDynamic xDynamic = xReadableMap.get(name);
        if (xDynamic.getType() == XReadableType.String) {
            return xDynamic.asString();
        }
        return str;
    }
}
