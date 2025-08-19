package com.lynx.jsbridge;

import X.C1516170pRs;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public class Arguments {
    public static WritableArray createArray() {
        return new JavaOnlyArray();
    }

    public static WritableMap createMap() {
        return new JavaOnlyMap();
    }

    public static <T> JavaOnlyArray makeNativeArray(final Object obj) {
        if (obj == null) {
            return new JavaOnlyArray();
        }
        return makeNativeArray((List) new AbstractList() { // from class: X.19uJ
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return Array.getLength(obj);
            }

            @Override // java.util.AbstractList, java.util.List
            public final Object get(int i) {
                return Array.get(obj, i);
            }
        });
    }

    public static JavaOnlyMap makeNativeMap(Bundle bundle) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (bundle == null) {
            return javaOnlyMap;
        }
        for (String str : bundle.keySet()) {
            addEntry(javaOnlyMap, str, bundle.get(str));
        }
        return javaOnlyMap;
    }

    public static JavaOnlyMap makeNativeMap(Map<String, Object> map) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (map == null) {
            return javaOnlyMap;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            addEntry(javaOnlyMap, entry.getKey(), entry.getValue());
        }
        return javaOnlyMap;
    }

    public static Object makeNativeObject(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof Float) && !(obj instanceof Long) && !(obj instanceof Byte) && !(obj instanceof Short)) {
            if (obj.getClass().isArray()) {
                return makeNativeArray(obj);
            }
            if (obj instanceof List) {
                return makeNativeArray((List) obj);
            }
            if (obj instanceof Map) {
                return makeNativeMap((Map<String, Object>) obj);
            }
            if (obj instanceof Bundle) {
                return makeNativeMap((Bundle) obj);
            }
            return obj;
        }
        return Double.valueOf(((Number) obj).doubleValue());
    }

    public static WritableArray fromArray(Object obj) {
        WritableArray writableArrayCreateArray = createArray();
        int i = 0;
        if (obj instanceof String[]) {
            String[] strArr = (String[]) obj;
            int length = strArr.length;
            while (i < length) {
                writableArrayCreateArray.pushString(strArr[i]);
                i++;
            }
        } else if (obj instanceof Bundle[]) {
            Bundle[] bundleArr = (Bundle[]) obj;
            int length2 = bundleArr.length;
            while (i < length2) {
                writableArrayCreateArray.pushMap(fromBundle(bundleArr[i]));
                i++;
            }
        } else if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length;
            while (i < length3) {
                writableArrayCreateArray.pushInt(iArr[i]);
                i++;
            }
        } else if (obj instanceof float[]) {
            int length4 = ((float[]) obj).length;
            while (i < length4) {
                writableArrayCreateArray.pushDouble(r5[i]);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length5 = dArr.length;
            while (i < length5) {
                writableArrayCreateArray.pushDouble(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length6 = zArr.length;
            while (i < length6) {
                writableArrayCreateArray.pushBoolean(zArr[i]);
                i++;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown array type ");
            sb.append(obj.getClass());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return writableArrayCreateArray;
    }

    public static WritableMap fromBundle(Bundle bundle) {
        WritableMap writableMapCreateMap = createMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj == null) {
                writableMapCreateMap.putNull(str);
            } else if (obj.getClass().isArray()) {
                writableMapCreateMap.putArray(str, fromArray(obj));
            } else if (obj instanceof String) {
                writableMapCreateMap.putString(str, (String) obj);
            } else if (obj instanceof Number) {
                if (obj instanceof Integer) {
                    writableMapCreateMap.putInt(str, ((Integer) obj).intValue());
                } else {
                    writableMapCreateMap.putDouble(str, ((Number) obj).doubleValue());
                }
            } else if (obj instanceof Boolean) {
                writableMapCreateMap.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Bundle) {
                writableMapCreateMap.putMap(str, fromBundle((Bundle) obj));
            } else if (obj instanceof List) {
                writableMapCreateMap.putArray(str, fromList((List) obj));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Could not convert ");
                sb.append(obj.getClass());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        return writableMapCreateMap;
    }

    public static JavaOnlyArray fromJavaArgs(Object[] objArr) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        for (Object obj : objArr) {
            if (obj == null) {
                javaOnlyArray.pushNull();
            } else {
                Class<?> cls = obj.getClass();
                if (cls == Boolean.class) {
                    javaOnlyArray.pushBoolean(((Boolean) obj).booleanValue());
                } else if (cls == Integer.class) {
                    javaOnlyArray.pushDouble(((Integer) obj).doubleValue());
                } else if (cls == Double.class) {
                    javaOnlyArray.pushDouble(((Double) obj).doubleValue());
                } else if (cls == Float.class) {
                    javaOnlyArray.pushDouble(((Float) obj).doubleValue());
                } else if (cls == String.class) {
                    javaOnlyArray.pushString(obj.toString());
                } else if (cls == JavaOnlyMap.class) {
                    javaOnlyArray.pushMap((JavaOnlyMap) obj);
                } else if (cls == JavaOnlyArray.class) {
                    javaOnlyArray.pushArray((JavaOnlyArray) obj);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cannot convert argument of type ");
                    sb.append(cls);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
        }
        return javaOnlyArray;
    }

    public static WritableArray fromList(List list) {
        WritableArray writableArrayCreateArray = createArray();
        for (Object obj : list) {
            if (obj == null) {
                writableArrayCreateArray.pushNull();
            } else if (obj.getClass().isArray()) {
                writableArrayCreateArray.pushArray(fromArray(obj));
            } else if (obj instanceof Bundle) {
                writableArrayCreateArray.pushMap(fromBundle((Bundle) obj));
            } else if (obj instanceof List) {
                writableArrayCreateArray.pushArray(fromList((List) obj));
            } else if (obj instanceof String) {
                writableArrayCreateArray.pushString((String) obj);
            } else if (obj instanceof Integer) {
                writableArrayCreateArray.pushInt(((Integer) obj).intValue());
            } else if (obj instanceof Number) {
                writableArrayCreateArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof Boolean) {
                writableArrayCreateArray.pushBoolean(((Boolean) obj).booleanValue());
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown value type ");
                sb.append(obj.getClass());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        return writableArrayCreateArray;
    }

    public static JavaOnlyArray makeNativeArray(List list) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        if (list == null) {
            return javaOnlyArray;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object objMakeNativeObject = makeNativeObject(it.next());
            if (objMakeNativeObject == null) {
                javaOnlyArray.pushNull();
            } else if (objMakeNativeObject instanceof Boolean) {
                javaOnlyArray.pushBoolean(((Boolean) objMakeNativeObject).booleanValue());
            } else if (objMakeNativeObject instanceof Integer) {
                javaOnlyArray.pushInt(((Integer) objMakeNativeObject).intValue());
            } else if (objMakeNativeObject instanceof Double) {
                javaOnlyArray.pushDouble(((Double) objMakeNativeObject).doubleValue());
            } else if (objMakeNativeObject instanceof String) {
                javaOnlyArray.pushString((String) objMakeNativeObject);
            } else if (objMakeNativeObject instanceof JavaOnlyArray) {
                javaOnlyArray.pushArray((JavaOnlyArray) objMakeNativeObject);
            } else if (objMakeNativeObject instanceof JavaOnlyMap) {
                javaOnlyArray.pushMap((JavaOnlyMap) objMakeNativeObject);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Could not convert ");
                sb.append(objMakeNativeObject.getClass());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        return javaOnlyArray;
    }

    public static Bundle toBundle(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        Bundle bundle = new Bundle();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (C1516170pRs.LIZ[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    bundle.putString(strNextKey, null);
                    break;
                case 2:
                    bundle.putBoolean(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    bundle.putDouble(strNextKey, readableMap.getDouble(strNextKey));
                    break;
                case 4:
                    bundle.putString(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 5:
                    bundle.putBundle(strNextKey, toBundle(readableMap.getMap(strNextKey)));
                    break;
                case 6:
                    bundle.putSerializable(strNextKey, toList(readableMap.getArray(strNextKey)));
                    break;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Could not convert object with key: ");
                    sb.append(strNextKey);
                    sb.append(".");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        return bundle;
    }

    public static ArrayList toList(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < readableArray.size(); i++) {
            switch (C1516170pRs.LIZ[readableArray.getType(i).ordinal()]) {
                case 1:
                    arrayList.add(null);
                    break;
                case 2:
                    arrayList.add(Boolean.valueOf(readableArray.getBoolean(i)));
                    break;
                case 3:
                    double d = readableArray.getDouble(i);
                    if (d == Math.rint(d)) {
                        arrayList.add(Integer.valueOf((int) d));
                        break;
                    } else {
                        arrayList.add(Double.valueOf(d));
                        break;
                    }
                case 4:
                    arrayList.add(readableArray.getString(i));
                    break;
                case 5:
                    arrayList.add(toBundle(readableArray.getMap(i)));
                    break;
                case 6:
                    arrayList.add(toList(readableArray.getArray(i)));
                    break;
                default:
                    throw new IllegalArgumentException("Could not convert object in array.");
            }
        }
        return arrayList;
    }

    public static void addEntry(JavaOnlyMap javaOnlyMap, String str, Object obj) {
        Object objMakeNativeObject = makeNativeObject(obj);
        if (objMakeNativeObject == null) {
            javaOnlyMap.putNull(str);
            return;
        }
        if (objMakeNativeObject instanceof Boolean) {
            javaOnlyMap.putBoolean(str, ((Boolean) objMakeNativeObject).booleanValue());
            return;
        }
        if (objMakeNativeObject instanceof Integer) {
            javaOnlyMap.putInt(str, ((Integer) objMakeNativeObject).intValue());
            return;
        }
        if (objMakeNativeObject instanceof Number) {
            javaOnlyMap.putDouble(str, ((Number) objMakeNativeObject).doubleValue());
            return;
        }
        if (objMakeNativeObject instanceof String) {
            javaOnlyMap.putString(str, (String) objMakeNativeObject);
            return;
        }
        if (objMakeNativeObject instanceof JavaOnlyArray) {
            javaOnlyMap.putArray(str, (JavaOnlyArray) objMakeNativeObject);
        } else {
            if (objMakeNativeObject instanceof JavaOnlyMap) {
                javaOnlyMap.putMap(str, (JavaOnlyMap) objMakeNativeObject);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not convert ");
            sb.append(objMakeNativeObject.getClass());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
