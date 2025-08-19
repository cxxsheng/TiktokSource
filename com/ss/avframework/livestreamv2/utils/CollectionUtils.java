package com.ss.avframework.livestreamv2.utils;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class CollectionUtils {
    public static final void merge(JSONObject merge, JSONObject target) throws JSONException {
        Intrinsics.checkNotNullParameter(merge, "$this$merge");
        Intrinsics.checkNotNullParameter(target, "target");
        Iterator<String> itKeys = target.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "target.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            merge.put(next, target.get(next));
        }
    }

    public static final void merge(JSONObject merge, Map<String, ?> target) {
        Intrinsics.checkNotNullParameter(merge, "$this$merge");
        Intrinsics.checkNotNullParameter(target, "target");
        for (Map.Entry<String, ?> entry : target.entrySet()) {
            merge.put(entry.getKey(), entry.getValue());
        }
    }

    public static final void merge(JSONObject merge, Collection<? extends Map.Entry<String, ?>> target) throws JSONException {
        Intrinsics.checkNotNullParameter(merge, "$this$merge");
        Intrinsics.checkNotNullParameter(target, "target");
        for (Map.Entry<String, ?> entry : target) {
            merge.put(entry.getKey(), entry.getValue());
        }
    }
}
