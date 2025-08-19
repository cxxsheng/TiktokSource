package com.ss.android.ugc.aweme.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FormatExtensionKtKt {
    public static final String toJSONString(Object obj) {
        try {
            String json = GsonUtil.toJson(obj);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.for24", "tjsonstr", "java/lang/Exception", ProfileManager.VERSION);
            String json2 = GsonUtil.toJson(JsonNull.INSTANCE);
            Intrinsics.checkNotNull(json2);
            return json2;
        }
    }

    public static final JsonObject LJFF(Map<String, String> map) {
        if (map == null) {
            return new JsonObject();
        }
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            jsonObject.addProperty(entry.getKey(), entry.getValue());
        }
        return jsonObject;
    }

    public static final JSONObject toJSONObject(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), obj);
            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
            return jSONObjectAnyToJSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.for24", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static final void LIZ(Map<String, Object> map) {
        Map map2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Double) {
                Number number = (Number) value;
                long jDoubleValue = (long) number.doubleValue();
                if (number.doubleValue() == jDoubleValue) {
                    map.put(entry.getKey(), Long.valueOf(jDoubleValue));
                }
            } else if (TypeIntrinsics.isMutableMap(value) && TypeIntrinsics.isMutableMap(value) && (map2 = (Map) value) != null) {
                LIZ(map2);
            }
        }
    }

    public static final void LIZIZ(Map<String, Object> map) {
        Map map2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Number) {
                map.put(entry.getKey(), value.toString());
            } else if (TypeIntrinsics.isMutableMap(value) && TypeIntrinsics.isMutableMap(value) && (map2 = (Map) value) != null) {
                LIZIZ(map2);
            }
        }
    }

    public static final String getString(Map<String, ? extends Object> map, String key) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public static final Boolean LIZJ(String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj != null) {
            if (Intrinsics.areEqual(obj, BooleanCompanionObject.INSTANCE)) {
                return (Boolean) obj;
            }
            if (Intrinsics.areEqual(obj, StringCompanionObject.INSTANCE)) {
                return Boolean.valueOf(Boolean.parseBoolean((String) obj));
            }
            return null;
        }
        return null;
    }

    public static final Integer LIZLLL(String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj != null) {
            if (Intrinsics.areEqual(obj, IntCompanionObject.INSTANCE)) {
                return (Integer) obj;
            }
            if (Intrinsics.areEqual(obj, StringCompanionObject.INSTANCE)) {
                return Integer.valueOf(((Integer) obj).intValue());
            }
            return null;
        }
        return null;
    }

    public static final Long LJ(String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj != null) {
            if (Intrinsics.areEqual(obj, LongCompanionObject.INSTANCE)) {
                return (Long) obj;
            }
            if (Intrinsics.areEqual(obj, StringCompanionObject.INSTANCE)) {
                return Long.valueOf(((Long) obj).longValue());
            }
            return null;
        }
        return null;
    }

    public static final Double getDouble(Map<String, ? extends Object> map, String key) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj == null) {
            return null;
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) obj);
    }
}
