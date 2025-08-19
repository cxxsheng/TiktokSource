package com.lynx.react.bridge;

import X.C1516380pSD;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class JavaOnlyMap extends HashMap<String, Object> implements ReadableMap, WritableMap {
    @Override // com.lynx.react.bridge.ReadableMap
    public HashMap<String, Object> asHashMap() {
        return this;
    }

    public JavaOnlyMap() {
    }

    public static JavaOnlyMap create() {
        return new JavaOnlyMap();
    }

    private JavaOnlyMap shallowCopy() {
        return shallowCopy(this);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableMapKeySetIterator keySetIterator() {
        return new ReadableMapKeySetIterator(this) { // from class: X.0Utm
            public final Iterator<String> LIZ;

            @Override // com.lynx.react.bridge.ReadableMapKeySetIterator
            public final boolean hasNextKey() {
                return this.LIZ.hasNext();
            }

            @Override // com.lynx.react.bridge.ReadableMapKeySetIterator
            public final String nextKey() {
                return this.LIZ.next();
            }

            {
                this.LIZ = this.keySet().iterator();
            }
        };
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map, com.lynx.react.bridge.ReadableMap
    public int size() {
        return super.size();
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public HashMap<String, Object> toHashMap() {
        return new HashMap<>(this);
    }

    public ArrayList<String> getKeys() {
        return new ArrayList<>(keySet());
    }

    public JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (size() == 0) {
            return jSONObject;
        }
        for (String str : keySet()) {
            Object obj = get(str);
            try {
                if (getType(str) == ReadableType.Map) {
                    jSONObject.putOpt(str, ((JavaOnlyMap) obj).toJSONObject());
                } else if (getType(str) == ReadableType.Array) {
                    jSONObject.putOpt(str, ((JavaOnlyArray) obj).toJSONArray());
                } else if (getType(str) == ReadableType.Null) {
                    jSONObject.putOpt(str, JSONObject.NULL);
                } else {
                    jSONObject.putOpt(str, obj);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    public JavaOnlyMap(Map map) {
        super(map);
    }

    public static JavaOnlyMap from(Map map) {
        return new JavaOnlyMap(map);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public Dynamic getDynamic(String str) {
        return new DynamicFromMap(this, str);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public boolean hasKey(String str) {
        return containsKey(str);
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void merge(ReadableMap readableMap) {
        putAll(readableMap.asHashMap());
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putNull(String str) {
        put(str, null);
    }

    public int getTypeIndex(String str) {
        return getType(str).ordinal();
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public boolean isNull(String str) {
        if (get(str) == null) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public PiperData getPiperData(String str) {
        Object obj = get(str);
        if (obj instanceof PiperData) {
            return (PiperData) obj;
        }
        if (obj == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getName());
        sb.append(" cannot be cast to ");
        sb.append(PiperData.class.getName());
        sb.append(", key: ");
        sb.append(str);
        throw new ClassCastException(StringBuilderCache.release(sb));
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableArray getArray(String str) {
        Object obj = get(str);
        if (obj instanceof ReadableArray) {
            return (ReadableArray) obj;
        }
        if (obj == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getName());
        sb.append(" cannot be cast to ");
        sb.append(ReadableArray.class.getName());
        sb.append(", key: ");
        sb.append(str);
        sb.append(", value: ");
        sb.append(obj);
        throw new ClassCastException(StringBuilderCache.release(sb));
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public boolean getBoolean(String str) {
        Object obj = get(str);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (!str2.equalsIgnoreCase("true") && !str2.equalsIgnoreCase("yes")) {
                return false;
            }
            return true;
        }
        if (obj instanceof Number) {
            if (((Number) obj).intValue() == 0) {
                return false;
            }
            return true;
        }
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key: ");
            sb.append(str);
            throw new NullPointerException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(obj.getClass().getName());
        sb2.append(" cannot be cast to java.lang.Boolean, key: ");
        sb2.append(str);
        sb2.append(", value: ");
        sb2.append(obj);
        throw new ClassCastException(StringBuilderCache.release(sb2));
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public byte[] getByteArray(String str) {
        Object obj = get(str);
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getName());
        sb.append(" cannot be cast to ");
        sb.append(byte[].class.getName());
        sb.append(", key: ");
        sb.append(str);
        sb.append(", value: ");
        sb.append(obj);
        throw new ClassCastException(StringBuilderCache.release(sb));
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableMap getMap(String str) {
        Object obj = get(str);
        if (obj instanceof ReadableMap) {
            return (ReadableMap) obj;
        }
        if (obj == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getName());
        sb.append(" cannot be cast to ");
        sb.append(ReadableMap.class.getName());
        sb.append(", key: ");
        sb.append(str);
        sb.append(", value: ");
        sb.append(obj);
        throw new ClassCastException(StringBuilderCache.release(sb));
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public String getString(String str) {
        Object obj = get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return "true";
            }
            return "false";
        }
        if (obj instanceof Number) {
            return obj.toString();
        }
        if (obj == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getName());
        sb.append(" cannot be cast to java.lang.String, key: ");
        sb.append(str);
        sb.append(", value: ");
        sb.append(obj);
        throw new ClassCastException(StringBuilderCache.release(sb));
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableType getType(String str) {
        Object obj = get(str);
        if (obj == null) {
            return ReadableType.Null;
        }
        if (obj instanceof Integer) {
            return ReadableType.Int;
        }
        if (obj instanceof Long) {
            return ReadableType.Long;
        }
        if (!(obj instanceof Number) && !(obj instanceof Character)) {
            if (obj instanceof String) {
                return ReadableType.String;
            }
            if (obj instanceof Boolean) {
                return ReadableType.Boolean;
            }
            if (obj instanceof ReadableMap) {
                return ReadableType.Map;
            }
            if (obj instanceof ReadableArray) {
                return ReadableType.Array;
            }
            if (obj instanceof byte[]) {
                return ReadableType.ByteArray;
            }
            if (obj instanceof PiperData) {
                return ReadableType.PiperData;
            }
            if (obj instanceof Dynamic) {
                return ((Dynamic) obj).getType();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid value ");
            sb.append(obj.toString());
            sb.append(" for key ");
            sb.append(str);
            sb.append("contained in JavaOnlyMap");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return ReadableType.Number;
    }

    public static JavaOnlyMap deepClone(ReadableMap readableMap) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (C1516380pSD.LIZ[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    javaOnlyMap.putNull(strNextKey);
                    break;
                case 2:
                    javaOnlyMap.putBoolean(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    javaOnlyMap.putInt(strNextKey, readableMap.getInt(strNextKey));
                    break;
                case 4:
                    javaOnlyMap.putLong(strNextKey, readableMap.getLong(strNextKey));
                    break;
                case 5:
                    javaOnlyMap.putDouble(strNextKey, readableMap.getDouble(strNextKey));
                    break;
                case 6:
                    javaOnlyMap.putString(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 7:
                    javaOnlyMap.putMap(strNextKey, deepClone(readableMap.getMap(strNextKey)));
                    break;
                case 8:
                    javaOnlyMap.putArray(strNextKey, JavaOnlyArray.deepClone(readableMap.getArray(strNextKey)));
                    break;
                case 9:
                    javaOnlyMap.putByteArray(strNextKey, (byte[]) readableMap.getByteArray(strNextKey).clone());
                    break;
            }
        }
        return javaOnlyMap;
    }

    public static JavaOnlyMap shallowCopy(ReadableMap readableMap) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (C1516380pSD.LIZ[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    javaOnlyMap.putNull(strNextKey);
                    break;
                case 2:
                    javaOnlyMap.putBoolean(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    javaOnlyMap.putInt(strNextKey, readableMap.getInt(strNextKey));
                    break;
                case 4:
                    javaOnlyMap.putLong(strNextKey, readableMap.getLong(strNextKey));
                    break;
                case 5:
                    javaOnlyMap.putDouble(strNextKey, readableMap.getDouble(strNextKey));
                    break;
                case 6:
                    javaOnlyMap.putString(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 7:
                    javaOnlyMap.putMap(strNextKey, (WritableMap) readableMap.getMap(strNextKey));
                    break;
                case 8:
                    javaOnlyMap.putArray(strNextKey, (WritableArray) readableMap.getArray(strNextKey));
                    break;
                case 9:
                    javaOnlyMap.putByteArray(strNextKey, readableMap.getByteArray(strNextKey));
                    break;
            }
        }
        return javaOnlyMap;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public double getDouble(String str) {
        Object obj = get(str);
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return 1.0d;
            }
            return 0.0d;
        }
        if (obj instanceof String) {
            try {
                return Double.parseDouble((String) obj);
            } catch (NumberFormatException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("String cannot be cast to double, key: ");
                sb.append(str);
                sb.append(", value: ");
                sb.append(obj);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key: ");
            sb2.append(str);
            throw new NullPointerException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(obj.getClass().getName());
        sb3.append(" cannot be cast to java.lang.Number, key: ");
        sb3.append(str);
        sb3.append(", value: ");
        sb3.append(obj);
        throw new ClassCastException(StringBuilderCache.release(sb3));
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public int getInt(String str) {
        Object obj = get(str);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? 1 : 0;
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("String cannot be cast to int, key: ");
                sb.append(str);
                sb.append(", value: ");
                sb.append(obj);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key: ");
            sb2.append(str);
            throw new NullPointerException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(obj.getClass().getName());
        sb3.append(" cannot be cast to java.lang.Number, key: ");
        sb3.append(str);
        sb3.append(", value: ");
        sb3.append(obj);
        throw new ClassCastException(StringBuilderCache.release(sb3));
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public long getLong(String str) {
        Object obj = get(str);
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return 1L;
            }
            return 0L;
        }
        if (obj instanceof String) {
            try {
                return Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("String cannot be cast to long int, key: ");
                sb.append(str);
                sb.append(", value: ");
                sb.append(obj);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key: ");
            sb2.append(str);
            throw new NullPointerException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(obj.getClass().getName());
        sb3.append(" cannot be cast to java.lang.Long, key: ");
        sb3.append(str);
        sb3.append(", value: ");
        sb3.append(obj);
        throw new ClassCastException(StringBuilderCache.release(sb3));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putArray(String str, WritableArray writableArray) {
        put(str, writableArray);
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putByteArray(String str, byte[] bArr) {
        put(str, bArr);
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putMap(String str, WritableMap writableMap) {
        put(str, writableMap);
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putPiperData(String str, PiperData piperData) {
        put(str, piperData);
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putString(String str, String str2) {
        put(str, str2);
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putBoolean(String str, boolean z) {
        put(str, Boolean.valueOf(z));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putDouble(String str, double d) {
        put(str, Double.valueOf(d));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putInt(String str, int i) {
        put(str, Integer.valueOf(i));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putLong(String str, long j) {
        put(str, Long.valueOf(j));
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableArray getArray(String str, ReadableArray readableArray) {
        Object obj = get(str);
        if (obj instanceof ReadableArray) {
            return (ReadableArray) obj;
        }
        return readableArray;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public byte[] getByteArray(String str, byte[] bArr) {
        Object obj = get(str);
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        return bArr;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableMap getMap(String str, ReadableMap readableMap) {
        Object obj = get(str);
        if (obj instanceof ReadableMap) {
            return (ReadableMap) obj;
        }
        return readableMap;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public PiperData getPiperData(String str, PiperData piperData) {
        Object obj = get(str);
        if (obj instanceof PiperData) {
            return (PiperData) obj;
        }
        return piperData;
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putByteArrayAsString(byte[] bArr, byte[] bArr2) {
        put(new String(bArr), new String(bArr2));
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public double getDouble(String str, double d) {
        Object obj = get(str);
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return 1.0d;
            }
            return 0.0d;
        }
        if (obj instanceof String) {
            try {
                return Double.parseDouble((String) obj);
            } catch (NumberFormatException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return d;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public int getInt(String str, int i) {
        Object obj = get(str);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? 1 : 0;
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return i;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public long getLong(String str, long j) {
        Object obj = get(str);
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return 1L;
            }
            return 0L;
        }
        if (obj instanceof String) {
            try {
                return Long.parseLong((String) obj);
            } catch (NumberFormatException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return j;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public String getString(String str, String str2) {
        Object obj = get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return "true";
            }
            return "false";
        }
        if (obj instanceof Number) {
            return obj.toString();
        }
        return str2;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public boolean getBoolean(String str, boolean z) {
        Object obj = get(str);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Number) {
            if (((Number) obj).intValue() != 0) {
                return true;
            }
            return false;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.equalsIgnoreCase("true") || str2.equalsIgnoreCase("yes")) {
                return true;
            }
            if (str2.equalsIgnoreCase("false") || str2.equalsIgnoreCase("no")) {
                return false;
            }
        }
        return z;
    }
}
