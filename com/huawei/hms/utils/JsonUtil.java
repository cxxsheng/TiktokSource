package com.huawei.hms.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.support.log.common.Base64;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class JsonUtil {
    public static String createInnerJsonString(IMessageEntity iMessageEntity) throws IllegalAccessException, JSONException, IllegalArgumentException {
        JSONObject jSONObject = new JSONObject();
        for (Class<?> superclass = iMessageEntity.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            for (Field field : superclass.getDeclaredFields()) {
                if (field.isAnnotationPresent(Packed.class)) {
                    boolean zIsAccessible = field.isAccessible();
                    setAccessible(field, true);
                    String name = field.getName();
                    Object obj = field.get(iMessageEntity);
                    setAccessible(field, zIsAccessible);
                    disposeType(name, obj, jSONObject);
                }
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static byte[] readByte(JSONObject jSONObject) {
        try {
            return Base64.decode(JSONObjectProtectorUtils.getString(jSONObject, "_byte_"));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("readByte failed : ");
            sb.append(e.getMessage());
            HMSLog.e("JsonUtil", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static String createJsonString(IMessageEntity iMessageEntity) {
        if (iMessageEntity == null) {
            HMSLog.e("JsonUtil", "createJsonString error, the input IMessageEntity is null");
            return "";
        }
        try {
            return createInnerJsonString(iMessageEntity);
        } catch (IllegalAccessException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("catch IllegalAccessException ");
            sb.append(e.getMessage());
            HMSLog.e("JsonUtil", StringBuilderCache.release(sb));
            return "";
        } catch (JSONException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("catch JSONException ");
            sb2.append(e2.getMessage());
            HMSLog.e("JsonUtil", StringBuilderCache.release(sb2));
            return "";
        }
    }

    public static int getIntValue(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            return JSONObjectProtectorUtils.getInt(jSONObject, str);
        }
        return -1;
    }

    public static String getStringValue(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            return JSONObjectProtectorUtils.getString(jSONObject, str);
        }
        return null;
    }

    public static void setAccessible(final Field field, final boolean z) {
        AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.utils.JsonUtil.1
            @Override // java.security.PrivilegedAction
            public Object run() throws SecurityException {
                field.setAccessible(z);
                return null;
            }
        });
    }

    public static Object getInfoFromJsonobject(String str, String str2) throws JSONException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (!jSONObject.has(str2)) {
                    return null;
                }
                Object obj = jSONObject.get(str2);
                if (obj instanceof String) {
                    return obj;
                }
            } catch (JSONException unused) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getInfoFromJsonobject:parser json error :");
                sb.append(str2);
                HMSLog.e("JsonUtil", StringBuilderCache.release(sb));
            }
        }
        return null;
    }

    public static Object getObjectValue(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return jSONObject.get(str);
        }
        if (jSONObject.has("header") && JSONObjectProtectorUtils.getJSONObject(jSONObject, "header").has(str)) {
            return JSONObjectProtectorUtils.getJSONObject(jSONObject, "header").get(str);
        }
        if (jSONObject.has("body") && JSONObjectProtectorUtils.getJSONObject(jSONObject, "body").has(str)) {
            return JSONObjectProtectorUtils.getJSONObject(jSONObject, "body").get(str);
        }
        return null;
    }

    public static IMessageEntity jsonToEntity(String str, IMessageEntity iMessageEntity) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            for (Class<?> superclass = iMessageEntity.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (field.isAnnotationPresent(Packed.class)) {
                        try {
                            readFiled(iMessageEntity, field, jSONObject);
                        } catch (IllegalAccessException unused) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("jsonToEntity, set value of the field exception, field name:");
                            sb.append(field.getName());
                            HMSLog.e("JsonUtil", StringBuilderCache.release(sb));
                        }
                    }
                }
            }
        } catch (JSONException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("catch JSONException when parse jsonString");
            sb2.append(e.getMessage());
            HMSLog.e("JsonUtil", StringBuilderCache.release(sb2));
        }
        return iMessageEntity;
    }

    public static List<Object> readList(Type type, JSONObject jSONObject) throws JSONException {
        int i = JSONObjectProtectorUtils.getInt(jSONObject, "_list_size_");
        int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "_val_type_");
        ArrayList arrayList = new ArrayList(i);
        for (int i3 = 0; i3 < i; i3++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_list_item_");
            sb.append(i3);
            Object obj = jSONObject.get(StringBuilderCache.release(sb));
            if (i2 == 0) {
                IMessageEntity iMessageEntity = (IMessageEntity) ((Class) ((ParameterizedType) type).getActualTypeArguments()[0]).newInstance();
                jsonToEntity((String) obj, iMessageEntity);
                arrayList.add(iMessageEntity);
            } else if (i2 == 1) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Map readMap(Type type, JSONObject jSONObject) {
        Class cls = (Class) ((ParameterizedType) type).getActualTypeArguments()[1];
        JSONArray jSONArray = new JSONArray(JSONObjectProtectorUtils.getString(jSONObject, "_map_"));
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArray.length(); i += 2) {
            if (cls.newInstance() instanceof IMessageEntity) {
                String string = JSONArrayProtectorUtils.getString(jSONArray, i + 1);
                IMessageEntity iMessageEntity = (IMessageEntity) cls.newInstance();
                jsonToEntity(string, iMessageEntity);
                map.put(jSONArray.get(i), iMessageEntity);
            } else {
                map.put(jSONArray.get(i), jSONArray.get(i + 1));
            }
        }
        return map;
    }

    public static void readFiled(IMessageEntity iMessageEntity, Field field, JSONObject jSONObject) throws IllegalAccessException, IllegalArgumentException {
        Object json = readJson(iMessageEntity, field, jSONObject);
        if (json != null) {
            boolean zIsAccessible = field.isAccessible();
            setAccessible(field, true);
            field.set(iMessageEntity, json);
            setAccessible(field, zIsAccessible);
        }
    }

    public static void writeByte(String str, byte[] bArr, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("_val_type_", 2);
        try {
            jSONObject2.put("_byte_", Base64.encode(bArr));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("writeByte failed : ");
            sb.append(e.getMessage());
            HMSLog.e("JsonUtil", StringBuilderCache.release(sb));
        }
        jSONObject.put(str, jSONObject2);
    }

    public static void writeList(String str, List<?> list, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("_val_type_", 1);
        jSONObject2.put("_list_size_", list.size());
        for (int i = 0; i < list.size(); i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_list_item_");
            sb.append(i);
            disposeType(StringBuilderCache.release(sb), list.get(i), jSONObject2);
            if (list.get(i) instanceof IMessageEntity) {
                jSONObject2.put("_val_type_", 0);
            }
        }
        jSONObject.put(str, jSONObject2);
    }

    public static void writeMap(String str, Map map, JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key instanceof IMessageEntity) {
                jSONArray.put(createInnerJsonString((IMessageEntity) key));
            } else {
                jSONArray.put(key);
            }
            if (value instanceof IMessageEntity) {
                jSONArray.put(createInnerJsonString((IMessageEntity) value));
            } else {
                jSONArray.put(value);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("_val_type_", 3);
        jSONObject2.put("_map_", jSONArray.toString());
        jSONObject.put(str, jSONObject2);
    }

    public static boolean disposeType(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (obj instanceof String) {
            jSONObject.put(str, obj);
            return true;
        }
        if (obj instanceof Integer) {
            jSONObject.put(str, ((Integer) obj).intValue());
            return true;
        }
        if (obj instanceof Short) {
            jSONObject.put(str, obj);
            return true;
        }
        if (obj instanceof Long) {
            jSONObject.put(str, obj);
            return true;
        }
        if (obj instanceof Float) {
            jSONObject.put(str, obj);
            return true;
        }
        if (obj instanceof Double) {
            jSONObject.put(str, obj);
            return true;
        }
        if (obj instanceof Boolean) {
            jSONObject.put(str, obj);
            return true;
        }
        if (obj instanceof JSONObject) {
            jSONObject.put(str, obj);
            return true;
        }
        if (obj instanceof byte[]) {
            writeByte(str, (byte[]) obj, jSONObject);
            return true;
        }
        if (obj instanceof List) {
            writeList(str, (List) obj, jSONObject);
            return true;
        }
        if (obj instanceof Map) {
            writeMap(str, (Map) obj, jSONObject);
            return true;
        }
        if (obj instanceof IMessageEntity) {
            try {
                jSONObject.put(str, createInnerJsonString((IMessageEntity) obj));
                return true;
            } catch (IllegalAccessException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IllegalAccessException , ");
                sb.append(e);
                HMSLog.e("JsonUtil", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    public static Object readJson(IMessageEntity iMessageEntity, Field field, JSONObject jSONObject) {
        Object objectValue = getObjectValue(field.getName(), jSONObject);
        if (objectValue != null) {
            try {
                if (field.getType().getName().startsWith("com.huawei") && (field.getType().newInstance() instanceof IMessageEntity)) {
                    IMessageEntity iMessageEntity2 = (IMessageEntity) field.getType().newInstance();
                    jsonToEntity((String) objectValue, iMessageEntity2);
                    return iMessageEntity2;
                }
                if ((objectValue instanceof JSONObject) && ((JSONObject) objectValue).has("_val_type_")) {
                    int i = JSONObjectProtectorUtils.getInt((JSONObject) objectValue, "_val_type_");
                    if (i != 1 && i != 0) {
                        if (i == 2) {
                            return readByte((JSONObject) objectValue);
                        }
                        if (i == 3) {
                            return readMap(field.getGenericType(), (JSONObject) objectValue);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cannot support type : ");
                        sb.append(i);
                        HMSLog.e("JsonUtil", StringBuilderCache.release(sb));
                        return null;
                    }
                    return readList(field.getGenericType(), (JSONObject) objectValue);
                }
                return objectValue;
            } catch (InstantiationException unused) {
                HMSLog.e("JsonUtil", "InstantiationException  ");
            }
        }
        return null;
    }
}
