package com.bytedance.sdk.xbridge.cn.registry.core.utils;

import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class IDLJSONUtils {
    public static final IDLJSONUtils LIZ = new IDLJSONUtils();

    public static Object LIZ(Object obj) {
        if (!(obj instanceof Number) && !(obj instanceof String) && !(obj instanceof Boolean)) {
            if (obj instanceof List) {
                return toJSONArray((List) obj);
            }
            if (obj instanceof Map) {
                return toJSONObject((Map) obj);
            }
            if (obj instanceof XBaseModel) {
                return ((XBaseModel) obj).toJSON();
            }
            return null;
        }
        return obj;
    }

    @JvmStatic
    public static final JSONArray toJSONArray(List<?> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JSONArray jSONArray = new JSONArray();
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(source);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        for (Object obj : listFilterNotNull) {
            LIZ.getClass();
            arrayList.add(LIZ(obj));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                jSONArray.put(next);
            }
        }
        return jSONArray;
    }

    @JvmStatic
    public static final JSONObject toJSONObject(Map<?, ?> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        ArrayList arrayList = new ArrayList(source.size());
        for (Map.Entry<?, ?> entry : source.entrySet()) {
            Object value = entry.getValue();
            Object key = entry.getKey();
            LIZ.getClass();
            arrayList.add(TuplesKt.to(key, LIZ(value)));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object first = pair.getFirst();
            if (first != null && (first instanceof String)) {
                jSONObject.put((String) first, pair.getSecond());
            }
        }
        return jSONObject;
    }
}
