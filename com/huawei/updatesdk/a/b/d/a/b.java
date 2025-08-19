package com.huawei.updatesdk.a.b.d.a;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.a.a.c.f;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class b {
    public static final String TAG = "b";

    public static class a implements PrivilegedAction {
        public Field a;

        public a(Field field) {
            this.a = field;
        }

        @Override // java.security.PrivilegedAction
        public Object run() throws SecurityException {
            this.a.setAccessible(true);
            return null;
        }
    }

    private String arrayToJson(Object obj) {
        int length = Array.getLength(obj);
        if (length <= 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        int i = 0;
        do {
            String strValueToJson = valueToJson(Array.get(obj, i));
            if (strValueToJson != null) {
                sb.append(strValueToJson);
                sb.append(',');
            }
            i++;
        } while (i < length);
        formatJsonStr(sb);
        sb.append("]");
        return sb.toString();
    }

    private void formatJsonStr(StringBuilder sb) {
        int length = sb.length();
        if (length > 0) {
            int i = length - 1;
            if (sb.charAt(i) == ',') {
                sb.delete(i, length);
            }
        }
    }

    private Object jsonBeanFromJson(Class cls, Object obj) throws JSONException, IllegalAccessException, IllegalArgumentException {
        b bVar = (b) cls.newInstance();
        bVar.fromJson((JSONObject) obj);
        return bVar;
    }

    private String mapToJson(Map map) {
        if (map.size() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Iterator it = map.entrySet().iterator();
        while (true) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String strValueToJson = valueToJson(entry.getValue());
            if (strValueToJson != null) {
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                sb.append(strValueToJson);
            }
            if (!it.hasNext()) {
                sb.append("}");
                return sb.toString();
            }
            if (strValueToJson != null) {
                sb.append(',');
            }
        }
    }

    private void processValueError(Field field, Object obj) throws IllegalAccessException, IllegalArgumentException {
        Object objValueOf;
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        try {
            Class<?> type = field.getType();
            if (type.isPrimitive()) {
                String name = type.getName();
                if ("int".equals(name)) {
                    objValueOf = Integer.valueOf(Integer.parseInt((String) obj));
                } else if ("float".equals(name)) {
                    objValueOf = Float.valueOf(Float.parseFloat((String) obj));
                } else if ("long".equals(name)) {
                    objValueOf = Long.valueOf(Long.parseLong((String) obj));
                } else if ("boolean".equals(name)) {
                    objValueOf = Boolean.valueOf(Boolean.parseBoolean((String) obj));
                } else if ("double".equals(name)) {
                    objValueOf = Double.valueOf(Double.parseDouble((String) obj));
                } else if ("short".equals(name)) {
                    objValueOf = Short.valueOf(Short.parseShort((String) obj));
                } else if ("byte".equals(name)) {
                    objValueOf = Byte.valueOf(Byte.parseByte((String) obj));
                } else if (!"char".equals(name)) {
                    return;
                } else {
                    objValueOf = Character.valueOf(((String) obj).charAt(0));
                }
                field.set(this, objValueOf);
            }
        } catch (IllegalAccessException e) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processValueError Throwable:");
            sb.append(e.getMessage());
            com.huawei.updatesdk.a.a.b.a.a.a.d(str, StringBuilderCache.release(sb));
        }
    }

    private Object valueFromJson(Class cls, Class cls2, Object obj) {
        if (cls.isPrimitive() || cls.equals(String.class)) {
            return ("float".equals(cls.getName()) && (obj instanceof Double)) ? Float.valueOf(((Double) obj).floatValue()) : obj;
        }
        if (List.class.isAssignableFrom(cls)) {
            return listFromJson(cls2, obj);
        }
        if (b.class.isAssignableFrom(cls)) {
            if (!cls.equals(b.class)) {
                return jsonBeanFromJson(cls, obj);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error type, type:");
            sb.append(cls);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (Map.class.isAssignableFrom(cls)) {
            return mapFromJson(cls2, obj);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unsupport type, Type:");
        sb2.append(cls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    private String valueToJson(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return JSONObject.quote(obj.toString());
        }
        if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Boolean) || (obj instanceof Float) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Short)) {
            return String.valueOf(obj);
        }
        if (obj instanceof b) {
            return ((b) obj).toJson();
        }
        if (obj instanceof List) {
            return listToJson((List) obj);
        }
        if (obj instanceof Map) {
            return mapToJson((Map) obj);
        }
        if (obj.getClass().isArray()) {
            return arrayToJson(obj);
        }
        return null;
    }

    public void fromJson(JSONObject jSONObject) throws JSONException, IllegalAccessException, IllegalArgumentException {
        Field[] fieldArrA = f.a(getClass());
        Object objValueFromJson = null;
        for (int i = 0; i < fieldArrA.length; i++) {
            AccessController.doPrivileged(new a(fieldArrA[i]));
            String name = fieldArrA[i].getName();
            if (name.endsWith("_")) {
                String strSubstring = name.substring(0, name.length() - 1);
                if (jSONObject.has(strSubstring)) {
                    Object obj = jSONObject.get(strSubstring);
                    if (!JSONObject.NULL.equals(obj)) {
                        try {
                            objValueFromJson = valueFromJson(fieldArrA[i].getType(), f.a(fieldArrA[i]), obj);
                            fieldArrA[i].set(this, objValueFromJson);
                        } catch (Exception unused) {
                            processValueError(fieldArrA[i], objValueFromJson);
                        }
                    }
                }
            }
        }
    }

    public Object listFromJson(Class cls, Object obj) {
        if (cls == null) {
            throw new IllegalArgumentException("generic type is null");
        }
        if (!(obj instanceof JSONArray)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("jsonobject is not JSONArray, jsonValue:");
            sb.append(obj);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = (JSONArray) obj;
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objValueFromJson = valueFromJson(cls, null, jSONArray.get(i));
            if (objValueFromJson != null) {
                if (cls.equals(objValueFromJson.getClass())) {
                    arrayList.add(objValueFromJson);
                } else {
                    String str = TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("listFromJson error, memberClass:");
                    sb2.append(cls);
                    sb2.append(", valueClass:");
                    sb2.append(objValueFromJson.getClass());
                    com.huawei.updatesdk.a.a.b.a.a.a.d(str, StringBuilderCache.release(sb2));
                }
            }
        }
        return arrayList;
    }

    public String listToJson(List list) {
        if (list.size() <= 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < list.size(); i++) {
            String strValueToJson = valueToJson(list.get(i));
            if (strValueToJson != null) {
                sb.append(strValueToJson);
                sb.append(',');
            }
        }
        formatJsonStr(sb);
        sb.append("]");
        return sb.toString();
    }

    public Object mapFromJson(Class cls, Object obj) {
        if (cls == null) {
            throw new IllegalArgumentException("generic type is null");
        }
        if (!(obj instanceof JSONObject)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("jsonobject is not JSONObject, jsonValue:");
            sb.append(obj);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject = (JSONObject) obj;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objValueFromJson = valueFromJson(cls, null, jSONObject.get(next));
            if (objValueFromJson != null) {
                if (cls.equals(objValueFromJson.getClass())) {
                    linkedHashMap.put(next, objValueFromJson);
                } else {
                    String str = TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mapFromJson error, memberClass:");
                    sb2.append(cls);
                    sb2.append(", valueClass:");
                    sb2.append(objValueFromJson.getClass());
                    com.huawei.updatesdk.a.a.b.a.a.a.d(str, StringBuilderCache.release(sb2));
                }
            }
        }
        return linkedHashMap;
    }

    public String toJson() {
        Field[] fieldArrA = f.a(getClass());
        if (fieldArrA.length <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (int i = 0; i < fieldArrA.length; i++) {
            AccessController.doPrivileged(new a(fieldArrA[i]));
            String name = fieldArrA[i].getName();
            if (name != null && name.endsWith("_")) {
                String strSubstring = name.substring(0, name.length() - 1);
                String strValueToJson = valueToJson(fieldArrA[i].get(this));
                if (strValueToJson != null) {
                    sb.append("\"");
                    sb.append(strSubstring);
                    sb.append("\":");
                    sb.append(strValueToJson);
                    sb.append(',');
                }
            }
        }
        formatJsonStr(sb);
        sb.append("}");
        return sb.toString();
    }
}
