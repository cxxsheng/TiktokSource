package com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.common;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_smart_post_config")
/* loaded from: classes.dex */
public final class SearchSmartPostConfigEpt {
    public static final SearchSmartPostConfigEpt LIZ = new SearchSmartPostConfigEpt();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SearchSmartPostConfigEpt$config$2) new Function0<JsonObject>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.common.SearchSmartPostConfigEpt$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JsonObject invoke() {
            ABManager aBManager = ABManager.getInstance();
            SearchSmartPostConfigEpt searchSmartPostConfigEpt = SearchSmartPostConfigEpt.LIZ;
            return (JsonObject) aBManager.getValueSafely(true, "search_smart_post_config", 31744, JsonObject.class, null);
        }
    });
    public static final Map<String, Boolean> LIZJ = new LinkedHashMap();
    public static final Map<String, Long> LIZLLL = new LinkedHashMap();
    public static final Map<String, Long> LJ = new LinkedHashMap();
    public static final Map<String, Map<String, List<String>>> LJFF = new LinkedHashMap();

    public static long LIZ(String channel) {
        Object objCreateFailure;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Long l = (Long) ((LinkedHashMap) LIZLLL).get(channel);
        if (l == null) {
            Object obj = null;
            try {
                JsonObject jsonObject = (JsonObject) LIZIZ.getValue();
                if (jsonObject != null && (asJsonObject = jsonObject.getAsJsonObject(channel)) != null && (jsonElement = asJsonObject.get("expire_duration")) != null) {
                    objCreateFailure = Long.valueOf(jsonElement.getAsLong());
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.str.sma.com.SearchSmartPostConfigEpt", "exp1du", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            l = (Long) obj;
            if (l == null) {
                l = 1000L;
            }
            LIZLLL.put(channel, l);
        }
        return l.longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(String channel, Function2 action) {
        LinkedHashMap linkedHashMap;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        JsonElement jsonElement;
        JsonArray asJsonArray;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(action, "action");
        Map map = (Map) ((LinkedHashMap) LJFF).get(channel);
        if (map == null) {
            Map<String, List<String>> map2 = null;
            try {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                JsonObject jsonObject = (JsonObject) LIZIZ.getValue();
                if (jsonObject != null && (asJsonObject = jsonObject.getAsJsonObject(channel)) != null && (asJsonObject2 = asJsonObject.getAsJsonObject("feature_config")) != null && (setEntrySet = asJsonObject2.entrySet()) != null) {
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        CharSequence charSequence = (CharSequence) entry.getKey();
                        if (charSequence != null && charSequence.length() != 0 && (jsonElement = (JsonElement) entry.getValue()) != null && (asJsonArray = jsonElement.getAsJsonArray()) != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                            Iterator<JsonElement> it2 = asJsonArray.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(it2.next().getAsString());
                            }
                            linkedHashMap2.put(entry.getKey(), arrayList);
                            Object key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                            action.invoke(key, arrayList);
                        }
                    }
                }
                Result.m1866constructorimpl(linkedHashMap2);
                linkedHashMap = linkedHashMap2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.str.sma.com.SearchSmartPostConfigEpt", "feacon", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                linkedHashMap = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(linkedHashMap)) {
                map2 = linkedHashMap;
            }
            LJFF.put(channel, map2);
            return;
        }
        for (Map.Entry entry2 : map.entrySet()) {
            action.invoke(entry2.getKey(), entry2.getValue());
        }
    }
}
