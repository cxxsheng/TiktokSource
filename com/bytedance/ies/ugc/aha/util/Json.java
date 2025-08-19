package com.bytedance.ies.ugc.aha.util;

import Y.AObjectS19S0000000_10;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes3.dex */
public final class Json {
    public static final Json INSTANCE = new Json();
    public static final Lazy gson$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS19S0000000_10(7));

    public static final Gson gson_delegate$lambda$0() {
        return new Gson();
    }

    public final Gson getGson() {
        return (Gson) gson$delegate.getValue();
    }

    public final List<String> array2List(String[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return Arrays.asList(Arrays.copyOf(array, array.length));
    }

    public final String toJson(Object obj) {
        return GsonProtectorUtils.toJson(getGson(), obj);
    }

    public final JSONArray collection2Json(Collection<?> collection) {
        JSONArray jSONArray = new JSONArray();
        if (collection != null) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                jSONArray.put(wrap(it.next()));
            }
        }
        return jSONArray;
    }

    public final String array2json(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (objArr != null && objArr.length > 0) {
            Iterator it = ArrayIteratorKt.iterator(objArr);
            while (it.hasNext()) {
                sb.append(object2json(it.next()));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.setCharAt(sb.length() - 1, ']');
        } else {
            sb.append("]");
        }
        return sb.toString();
    }

    public final JSONObject string2JSONObject(String str) {
        try {
            Object objNextValue = new JSONTokener(str).nextValue();
            Intrinsics.checkNotNull(objNextValue, "null cannot be cast to non-null type org.json.JSONObject");
            return (JSONObject) objNextValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.jso10", "str7jsonob", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final String[] list2Array(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        String[] strArr = (String[]) list.toArray(new String[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("列表长度为：");
        sb.append(list.size());
        System.out.println((Object) StringBuilderCache.release(sb));
        System.out.println((Object) "将列表转化为数组：");
        for (String str : strArr) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("  ");
            System.out.print((Object) StringBuilderCache.release(sb2));
        }
        return strArr;
    }

    public final String list2json(List<?> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (list != null && list.size() > 0) {
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                sb.append(object2json(it.next()));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.setCharAt(sb.length() - 1, ']');
        } else {
            sb.append("]");
        }
        return sb.toString();
    }

    public final JSONObject map2Json(Map<?, ?> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<?, ?> entry : data.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            String str = (String) key;
            if (str != null) {
                try {
                    jSONObject.put(str, wrap(value));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.jso10", "map1j", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                throw new NullPointerException("key == null");
            }
        }
        return jSONObject;
    }

    public final String map2json(Map<?, ?> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (map != null && map.size() > 0) {
            for (Object obj : map.keySet()) {
                sb.append(object2json(obj));
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(object2json(map.get(obj)));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.setCharAt(sb.length() - 1, '}');
        } else {
            sb.append("}");
        }
        return sb.toString();
    }

    public final JSONArray object2Json(Object data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getClass().isArray()) {
            int length = Array.getLength(data);
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < length; i++) {
                jSONArray.put(wrap(Array.get(data, i)));
            }
            return jSONArray;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not a primitive data: ");
        sb.append(data.getClass());
        throw new JSONException(StringBuilderCache.release(sb));
    }

    public final String set2json(Set<?> set) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (set != null && set.size() > 0) {
            Iterator<?> it = set.iterator();
            while (it.hasNext()) {
                sb.append(object2json(it.next()));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.setCharAt(sb.length() - 1, ']');
        } else {
            sb.append("]");
        }
        return sb.toString();
    }

    private final Object wrap(Object obj) {
        String name;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof JSONArray) && !(obj instanceof JSONObject)) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.jso10", "wra", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (obj instanceof Collection) {
                return collection2Json((Collection) obj);
            }
            if (obj.getClass().isArray()) {
                return object2Json(obj);
            }
            if (obj instanceof Map) {
                return map2Json((Map) obj);
            }
            if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
                Package r0 = obj.getClass().getPackage();
                if (r0 != null) {
                    name = r0.getName();
                } else {
                    name = null;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(String.valueOf(name), "java.", false, 2, null)) {
                    return obj.toString();
                }
                return null;
            }
            return obj;
        }
        return obj;
    }

    public final String object2json(Object obj) {
        StringBuilder sb = new StringBuilder();
        if (obj == null) {
            sb.append("\"\"");
        } else if (!(obj instanceof String) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Boolean) && !(obj instanceof Short) && !(obj instanceof Double) && !(obj instanceof Long) && !(obj instanceof BigDecimal) && !(obj instanceof BigInteger) && !(obj instanceof Byte)) {
            if (obj instanceof Object[]) {
                sb.append(array2json((Object[]) obj));
            } else if (obj instanceof List) {
                sb.append(list2json((List) obj));
            } else if (obj instanceof Map) {
                sb.append(map2json((Map) obj));
            } else if (obj instanceof Set) {
                sb.append(set2json((Set) obj));
            }
        } else {
            sb.append("\"");
            sb.append(string2json(obj.toString()));
            sb.append("\"");
        }
        return sb.toString();
    }

    public final String string2json(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\f') {
                if (cCharAt != '\r') {
                    if (cCharAt != '\"') {
                        if (cCharAt != '/') {
                            if (cCharAt != '\\') {
                                switch (cCharAt) {
                                    case '\b':
                                        sb.append("\\b");
                                        break;
                                    case '\t':
                                        sb.append("\\t");
                                        break;
                                    case '\n':
                                        sb.append("\\n");
                                        break;
                                    default:
                                        if (Intrinsics.compare((int) cCharAt, 0) >= 0 && Intrinsics.compare((int) cCharAt, 31) <= 0) {
                                            String hexString = Integer.toHexString(cCharAt);
                                            sb.append("\\u");
                                            for (int i2 = 0; i2 < 4 - hexString.length(); i2++) {
                                                sb.append('0');
                                            }
                                            Intrinsics.checkNotNull(hexString);
                                            String upperCase = hexString.toUpperCase();
                                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                            sb.append(upperCase);
                                            break;
                                        } else {
                                            sb.append(cCharAt);
                                            break;
                                        }
                                        break;
                                }
                            } else {
                                sb.append("\\\\");
                            }
                        } else {
                            sb.append("\\/");
                        }
                    } else {
                        sb.append("\\\"");
                    }
                } else {
                    sb.append("\\r");
                }
            } else {
                sb.append("\\f");
            }
        }
        return sb.toString();
    }

    public final <T> T fromJson(String str, Class<T> cls) {
        return (T) GsonProtectorUtils.fromJson(getGson(), str, (Class) cls);
    }

    public final <T> List<T> toList(String str, Class<T[]> cls) {
        Object[] objArr = (Object[]) GsonProtectorUtils.fromJson(getGson(), str, (Class) cls);
        if (objArr == null) {
            return new ArrayList();
        }
        return new ArrayList(Arrays.asList(Arrays.copyOf(objArr, objArr.length)));
    }
}
