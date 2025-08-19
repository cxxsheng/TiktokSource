package com.ss.android.ugc.aweme.bizmodule.c2feed.preload;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.GrouponCacheSaasData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("groupon_homepage_data_cache_setting")
/* loaded from: classes.dex */
public final class NearbyC2CacheCardFilterConfigSettings {
    public static final NearbyC2CacheCardFilterConfigSettings LIZ = new NearbyC2CacheCardFilterConfigSettings();

    @Group
    public static final NearbyC2HomepageDataCacheSetting LIZIZ = new NearbyC2HomepageDataCacheSetting(Boolean.FALSE, 0L, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((NearbyC2CacheCardFilterConfigSettings$value$2) new Function0<NearbyC2HomepageDataCacheSetting>() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2CacheCardFilterConfigSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ NearbyC2HomepageDataCacheSetting invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                NearbyC2HomepageDataCacheSetting nearbyC2HomepageDataCacheSetting = NearbyC2CacheCardFilterConfigSettings.LIZIZ;
                NearbyC2HomepageDataCacheSetting nearbyC2HomepageDataCacheSetting2 = (NearbyC2HomepageDataCacheSetting) settingsManager.getValueSafely("groupon_homepage_data_cache_setting", NearbyC2HomepageDataCacheSetting.class, nearbyC2HomepageDataCacheSetting);
                if (nearbyC2HomepageDataCacheSetting2 != null) {
                    return nearbyC2HomepageDataCacheSetting2;
                }
                return nearbyC2HomepageDataCacheSetting;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.NearbyC2CacheCardFilterConfigSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return NearbyC2CacheCardFilterConfigSettings.LIZIZ;
            }
        }
    });

    public static NearbyC2HomepageDataCacheSetting LJ() {
        return (NearbyC2HomepageDataCacheSetting) LIZJ.getValue();
    }

    public static boolean LJI() {
        return Intrinsics.areEqual(LJ().getTransformerCacheDirectly(), Boolean.TRUE);
    }

    public static long LIZ() {
        Long cacheValidTimeInHour = LJ().getCacheValidTimeInHour();
        if (cacheValidTimeInHour != null) {
            return cacheValidTimeInHour.longValue();
        }
        return 0L;
    }

    public static boolean LJFF(Integer num) {
        Map<String, String> filterCardByKey;
        String string;
        NearbyC2CacheCardFilterConfig filterConfig = LJ().getFilterConfig();
        if (filterConfig != null && (filterCardByKey = filterConfig.getFilterCardByKey()) != null) {
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            if (filterCardByKey.containsKey(string)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static NearbyC2FeedData LIZJ(String rawData) {
        boolean z;
        List<Integer> filterCardTypeList;
        Integer num;
        List<Integer> filterCardTypeList2;
        String string;
        NearbyC2CacheCardFilterConfig filterConfig;
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        if (rawData.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        Type type = new TypeToken<NearbyC2FeedData<NearbyC2CardData>>() { // from class: X.01zA
        }.getType();
        Gson gson = GsonHolder.LIZIZ().getGson();
        NearbyC2CacheCardFilterConfig filterConfig2 = LJ().getFilterConfig();
        if (filterConfig2 != null) {
            filterCardTypeList = filterConfig2.getFilterCardTypeList();
        } else {
            filterCardTypeList = null;
        }
        if (filterCardTypeList == null && ((filterConfig = LJ().getFilterConfig()) == null || filterConfig.getFilterCardByKey() == null)) {
            try {
                return (NearbyC2FeedData) GsonProtectorUtils.fromJson(gson, rawData, type);
            } catch (JsonParseException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.pre1.nea16", "fild", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                return null;
            }
        }
        try {
            JsonElement jsonElement = new JsonParser().parse(rawData);
            if (jsonElement.isJsonObject() && jsonElement.getAsJsonObject().has("diamondCacheList")) {
                JsonArray asJsonArray = jsonElement.getAsJsonObject().getAsJsonArray("diamondCacheList");
                JsonArray jsonArray = new JsonArray();
                for (int size = asJsonArray.size() - 1; -1 < size; size--) {
                    if (asJsonArray.get(size).isJsonObject()) {
                        JsonObject asJsonObject = asJsonArray.get(size).getAsJsonObject();
                        if (asJsonObject.has("nearbyC2DynamicCard")) {
                            JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("nearbyC2DynamicCard");
                            if (asJsonObject2.has("card_type") && asJsonObject2.getAsJsonPrimitive("card_type").isNumber()) {
                                JsonPrimitive asJsonPrimitive = asJsonObject2.getAsJsonPrimitive("card_type");
                                if (asJsonPrimitive != null && (string = asJsonPrimitive.toString()) != null) {
                                    num = NumberOperationKt.toInt(string);
                                } else {
                                    num = null;
                                }
                                NearbyC2CacheCardFilterConfig filterConfig3 = LJ().getFilterConfig();
                                if (filterConfig3 != null && (filterCardTypeList2 = filterConfig3.getFilterCardTypeList()) != null && CollectionsKt___CollectionsKt.contains(filterCardTypeList2, num)) {
                                    jsonArray.add(asJsonObject);
                                } else if (LJFF(num)) {
                                    LIZIZ(num, asJsonObject);
                                }
                            }
                        }
                    }
                }
                Iterator<JsonElement> it = jsonArray.iterator();
                while (it.hasNext()) {
                    asJsonArray.remove(it.next());
                }
            }
            return (NearbyC2FeedData) gson.fromJson(jsonElement, type);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.pre1.nea16", "fild", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static GrouponCacheSaasData LIZLLL(String rawData) {
        boolean z;
        List<Integer> filterCardTypeList;
        List<Integer> filterCardTypeList2;
        String string;
        NearbyC2CacheCardFilterConfig filterConfig;
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        if (rawData.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Integer num = null;
        if (z) {
            return null;
        }
        Type type = new TypeToken<GrouponCacheSaasData>() { // from class: X.01zB
        }.getType();
        Gson gson = GsonHolder.LIZIZ().getGson();
        NearbyC2CacheCardFilterConfig filterConfig2 = LJ().getFilterConfig();
        if (filterConfig2 != null) {
            filterCardTypeList = filterConfig2.getFilterCardTypeList();
        } else {
            filterCardTypeList = null;
        }
        if (filterCardTypeList == null && ((filterConfig = LJ().getFilterConfig()) == null || filterConfig.getFilterCardByKey() == null)) {
            try {
                return (GrouponCacheSaasData) GsonProtectorUtils.fromJson(gson, rawData, type);
            } catch (JsonParseException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.pre1.nea16", "fildfosaa", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                return null;
            }
        }
        try {
            JsonElement jsonElement = GsonProtectorUtils.parse(new JsonParser(), rawData);
            if (jsonElement.isJsonObject() && jsonElement.getAsJsonObject().has("diamondCacheList")) {
                JsonArray asJsonArray = jsonElement.getAsJsonObject().getAsJsonArray("diamondCacheList");
                JsonArray jsonArray = new JsonArray();
                int size = asJsonArray.size() - 1;
                while (-1 < size) {
                    if (asJsonArray.get(size).isJsonObject()) {
                        JsonObject asJsonObject = asJsonArray.get(size).getAsJsonObject();
                        if (asJsonObject.has("nearbyC2DynamicCard")) {
                            JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("nearbyC2DynamicCard");
                            if (asJsonObject2.has("card_type") && asJsonObject2.getAsJsonPrimitive("card_type").isNumber()) {
                                JsonPrimitive asJsonPrimitive = asJsonObject2.getAsJsonPrimitive("card_type");
                                if (asJsonPrimitive != null && (string = asJsonPrimitive.toString()) != null) {
                                    num = NumberOperationKt.toInt(string);
                                }
                                NearbyC2CacheCardFilterConfig filterConfig3 = LJ().getFilterConfig();
                                if (filterConfig3 != null && (filterCardTypeList2 = filterConfig3.getFilterCardTypeList()) != null && CollectionsKt___CollectionsKt.contains(filterCardTypeList2, num)) {
                                    jsonArray.add(asJsonObject);
                                } else if (LJFF(num)) {
                                    LIZIZ(num, asJsonObject);
                                }
                            }
                        }
                    }
                    size--;
                    num = null;
                }
                Iterator<JsonElement> it = jsonArray.iterator();
                while (it.hasNext()) {
                    asJsonArray.remove(it.next());
                }
            }
            return (GrouponCacheSaasData) GsonProtectorUtils.fromJson(gson, jsonElement, type);
        } catch (JsonParseException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.c2.pre1.nea16", "fildfosaa", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZIZ(Integer num, JsonObject jsonObject) {
        Map<String, String> filterCardByKey;
        String string;
        if (jsonObject.isJsonObject()) {
            JsonObject asJsonObject = jsonObject.getAsJsonObject();
            NearbyC2CacheCardFilterConfig filterConfig = LJ().getFilterConfig();
            if (filterConfig != null && (filterCardByKey = filterConfig.getFilterCardByKey()) != null) {
                if (num != null) {
                    string = num.toString();
                } else {
                    string = null;
                }
                String str = filterCardByKey.get(string);
                if (str != null) {
                    asJsonObject.remove(str);
                }
            }
        }
    }
}
