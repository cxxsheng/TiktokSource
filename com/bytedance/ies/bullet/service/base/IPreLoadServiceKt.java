package com.bytedance.ies.bullet.service.base;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class IPreLoadServiceKt {
    public static final int toPreloadPriority(int i) {
        if (i != 0) {
            return i != 1 ? 3 : 2;
        }
        return 1;
    }

    public static final List<String> toStringList(JSONArray jSONArray) throws JSONException {
        int length;
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        if (jSONArray.length() > 0 && jSONArray.length() - 1 >= 0) {
            int i = 0;
            while (true) {
                if (jSONArray.get(i) instanceof String) {
                    Object obj = jSONArray.get(i);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    arrayList.add(obj);
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    public static final PreloadConfig toPreloadConfig(JSONObject jSONObject) {
        List arrayList;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("font");
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(UGCMonitor.TYPE_VIDEO);
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("gecko_channel");
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("js");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                String strOptString = jSONObject2.optString("url");
                if (strOptString != null && strOptString.length() != 0) {
                    String strOptString2 = jSONObject2.optString("url");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "item.optString(\"url\")");
                    arrayList2.add(new PreloadImageConfig(strOptString2, toPreloadPriority(jSONObject2.optInt("priority", 0)), jSONObject2.optBoolean("serial", false), jSONObject2.optBoolean("enableMemory", true)));
                }
            }
        }
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i2);
                String strOptString3 = jSONObject3.optString("url");
                if (strOptString3 != null && strOptString3.length() != 0) {
                    String strOptString4 = jSONObject3.optString("url");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "item.optString(\"url\")");
                    arrayList3.add(new PreloadFontConfig(strOptString4, toPreloadPriority(jSONObject3.optInt("priority", 0)), jSONObject3.optBoolean("serial", false), jSONObject3.optBoolean("enableMemory", true), jSONObject3.optLong("expire", 600000L)));
                }
            }
        }
        if (jSONArrayOptJSONArray3 != null) {
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                JSONObject jSONObject4 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray3, i3);
                String strOptString5 = jSONObject4.optString("id");
                if (strOptString5 != null && strOptString5.length() != 0) {
                    String strOptString6 = jSONObject4.optString("id");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "item.optString(\"id\")");
                    boolean zOptBoolean = jSONObject4.optBoolean("h265", true);
                    String strOptString7 = jSONObject4.optString("uri");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "item.optString(\"uri\")");
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject4, "url");
                    if (jSONArray == null || (arrayList = toStringList(jSONArray)) == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList4.add(new PreloadVideoConfig(strOptString6, zOptBoolean, strOptString7, arrayList, toPreloadPriority(jSONObject4.optInt("priority", 0)), jSONObject4.optBoolean("serial", false), jSONObject4.optBoolean("enableMemory", true), jSONObject4.optLong("expire", 600000L)));
                }
            }
        }
        if (jSONArrayOptJSONArray4 != null) {
            int length4 = jSONArrayOptJSONArray4.length();
            for (int i4 = 0; i4 < length4; i4++) {
                JSONObject jSONObject5 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray4, i4);
                Intrinsics.checkNotNullExpressionValue(jSONObject5, "this.getJSONObject(i)");
                String strOptString8 = jSONObject5.optString("channel");
                if (strOptString8 != null && strOptString8.length() != 0) {
                    String strOptString9 = jSONObject5.optString("channel");
                    Intrinsics.checkNotNullExpressionValue(strOptString9, "it.optString(\"channel\")");
                    arrayList5.add(new PreloadGeckoChannelConfig(strOptString9, toPreloadPriority(jSONObject5.optInt("priority", 0)), false));
                }
            }
        }
        if (jSONArrayOptJSONArray5 != null) {
            int length5 = jSONArrayOptJSONArray5.length();
            for (int i5 = 0; i5 < length5; i5++) {
                JSONObject jSONObject6 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray5, i5);
                String strOptString10 = jSONObject6.optString("url");
                if (strOptString10 != null && strOptString10.length() != 0) {
                    String strOptString11 = jSONObject6.optString("url");
                    Intrinsics.checkNotNullExpressionValue(strOptString11, "item.optString(\"url\")");
                    int preloadPriority = toPreloadPriority(jSONObject6.optInt("priority", 0));
                    boolean zOptBoolean2 = jSONObject6.optBoolean("serial", false);
                    boolean zOptBoolean3 = jSONObject6.optBoolean("enableMemory", true);
                    String strOptString12 = jSONObject6.optString("memoryPriority");
                    Intrinsics.checkNotNullExpressionValue(strOptString12, "item.optString(\"memoryPriority\")");
                    arrayList6.add(new PreloadJsConfig(strOptString11, preloadPriority, zOptBoolean2, zOptBoolean3, strOptString12, jSONObject6.optLong("expire", 600000L)));
                }
            }
        }
        if (arrayList5.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList5, new Comparator() { // from class: com.bytedance.ies.bullet.service.base.IPreLoadServiceKt$toPreloadConfig$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PreloadBaseConfig) t3).getPriority()), Integer.valueOf(((PreloadBaseConfig) t2).getPriority()));
                }
            });
        }
        if (arrayList2.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new Comparator() { // from class: com.bytedance.ies.bullet.service.base.IPreLoadServiceKt$toPreloadConfig$$inlined$sortByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PreloadImageConfig) t3).getPriority()), Integer.valueOf(((PreloadImageConfig) t2).getPriority()));
                }
            });
        }
        if (arrayList3.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new Comparator() { // from class: com.bytedance.ies.bullet.service.base.IPreLoadServiceKt$toPreloadConfig$$inlined$sortByDescending$3
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PreloadFontConfig) t3).getPriority()), Integer.valueOf(((PreloadFontConfig) t2).getPriority()));
                }
            });
        }
        if (arrayList4.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList4, new Comparator() { // from class: com.bytedance.ies.bullet.service.base.IPreLoadServiceKt$toPreloadConfig$$inlined$sortByDescending$4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PreloadVideoConfig) t3).getPriority()), Integer.valueOf(((PreloadVideoConfig) t2).getPriority()));
                }
            });
        }
        return new PreloadConfig(arrayList5, arrayList2, arrayList3, arrayList4, arrayList6);
    }

    public static final void forEach(JSONArray jSONArray, Function1<? super JSONObject, Unit> action) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
            action.invoke(jSONObject);
        }
    }
}
