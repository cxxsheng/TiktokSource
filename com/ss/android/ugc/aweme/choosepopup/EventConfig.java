package com.ss.android.ugc.aweme.choosepopup;

import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class EventConfig implements Serializable {

    @SerializedName("name")
    public final String name;

    @SerializedName("params")
    public final Map<String, String> params;

    public final EventConfig copy(String str, Map<String, String> map) {
        return new EventConfig(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventConfig)) {
            return false;
        }
        EventConfig eventConfig = (EventConfig) obj;
        return Intrinsics.areEqual(this.name, eventConfig.name) && Intrinsics.areEqual(this.params, eventConfig.params);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.params;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventConfig(name=");
        sb.append(this.name);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public EventConfig() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Number, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Long] */
    public final void mob$follow_shot_impl_release() {
        String str = this.name;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (!false) && str != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Map<String, String> map = this.params;
            if (map != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String value = entry.getValue();
                    if (value == null || Intrinsics.areEqual(value, JSONObject.NULL) || (value instanceof Number) || (value instanceof Boolean) || (value instanceof Character) || (value instanceof CharSequence)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    Object key = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (Intrinsics.areEqual(value2, JSONObject.NULL)) {
                        value2 = null;
                    } else if (value2 instanceof CharSequence) {
                        value2 = value2.toString();
                    }
                    linkedHashMap2.put(key, value2);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    Object key2 = entry3.getKey();
                    ?? value3 = entry3.getValue();
                    if (value3 instanceof Number) {
                        value3 = (Number) value3;
                        Intrinsics.checkNotNullParameter(value3, "<this>");
                        long jLongValue = value3.longValue();
                        if (value3 instanceof Double) {
                            if (value3.doubleValue() == jLongValue) {
                                value3 = Long.valueOf(jLongValue);
                            }
                        } else if (value3 instanceof Float) {
                            if (value3.floatValue() == jLongValue) {
                                value3 = Long.valueOf(jLongValue);
                            }
                        } else {
                            value3 = Long.valueOf(jLongValue);
                        }
                    }
                    linkedHashMap3.put(key2, value3);
                }
                Set setKeySet = linkedHashMap3.keySet();
                if (setKeySet != null && eventMapBuilderNewBuilder != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10));
                    for (Object obj : setKeySet) {
                        arrayList.add(TuplesKt.to(obj, linkedHashMap3.get(obj)));
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        CommonUtilsKt.LJJ(eventMapBuilderNewBuilder, pair.getSecond(), (String) pair.getFirst());
                    }
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.choosepopup.EventConfig", "com.ss.android.ugc.aweme.choosepopup.EventConfig", "mob$follow_shot_impl_release", "()V", "0");
        }
    }

    public EventConfig(String str, Map<String, String> map) {
        this.name = str;
        this.params = map;
    }
}
