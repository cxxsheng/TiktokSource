package com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.paging;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.smart.feature.ISearchSmartFeatureService;
import com.ss.android.ugc.aweme.search.smart.feature.SearchSmartFeatureConfig;
import com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SearchSmartPagingServiceImpl implements ISearchSmartPagingService {
    public static volatile SearchSmartPagingServiceImpl LJFF;
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public final Map<String, AtomicLong> LIZIZ = new LinkedHashMap();
    public final Map<String, AtomicLong> LIZJ = new LinkedHashMap();
    public final Map<String, AtomicLong> LIZLLL = new LinkedHashMap();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 109));

    public static SearchSmartPagingServiceImpl LIZ() {
        if (LJFF == null) {
            synchronized (SearchSmartPagingServiceImpl.class) {
                if (LJFF == null) {
                    LJFF = new SearchSmartPagingServiceImpl();
                }
            }
        }
        return LJFF;
    }

    public final boolean LIZIZ(String channel) {
        Object objCreateFailure;
        boolean z;
        Intrinsics.checkNotNullParameter(channel, "channel");
        SearchSmartPagingConfigEpt.LIZ.getClass();
        Boolean bool = (Boolean) ((LinkedHashMap) SearchSmartPagingConfigEpt.LIZJ).get(channel);
        if (bool == null) {
            Object obj = null;
            try {
                JsonObject jsonObject = (JsonObject) SearchSmartPagingConfigEpt.LIZIZ.getValue();
                if (jsonObject != null && jsonObject.getAsJsonObject(channel) != null) {
                    z = true;
                } else {
                    z = false;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.str.sma.pag2.sea52", "gcha2ena", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            bool = (Boolean) obj;
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            SearchSmartPagingConfigEpt.LIZJ.put(channel, bool);
        }
        if (bool.booleanValue() && ((Boolean) this.LJ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13, types: [T, java.lang.Object, java.util.concurrent.atomic.AtomicLong] */
    /* JADX WARN: Type inference failed for: r3v12, types: [T, java.lang.Object, java.util.concurrent.atomic.AtomicLong] */
    @Override // com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService
    public final void updateGeneralFeature(final String channel) {
        Object objCreateFailure;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!LIZIZ(channel)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r2 = ((LinkedHashMap) this.LIZJ).get(channel);
        objectRef.element = r2;
        if (r2 == 0) {
            ?? atomicLong = new AtomicLong(0L);
            objectRef.element = atomicLong;
            this.LIZJ.put(channel, atomicLong);
        }
        long j = jCurrentTimeMillis - ((AtomicLong) objectRef.element).get();
        SearchSmartPagingConfigEpt.LIZ.getClass();
        Long l = (Long) ((LinkedHashMap) SearchSmartPagingConfigEpt.LJ).get(channel);
        if (l == null) {
            Object obj = null;
            try {
                JsonObject jsonObject = (JsonObject) SearchSmartPagingConfigEpt.LIZIZ.getValue();
                if (jsonObject != null && (asJsonObject = jsonObject.getAsJsonObject(channel)) != null && (jsonElement = asJsonObject.get("update_duration")) != null) {
                    objCreateFailure = Long.valueOf(jsonElement.getAsLong());
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.str.sma.pag2.sea52", "udu", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            l = (Long) obj;
            if (l == null) {
                l = 500L;
            }
        }
        if (j < l.longValue()) {
            return;
        }
        AtomicLong atomicLong2 = (AtomicLong) ((LinkedHashMap) this.LIZIZ).get(channel);
        if (atomicLong2 == null) {
            atomicLong2 = new AtomicLong(0L);
            this.LIZIZ.put(channel, atomicLong2);
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? r22 = ((LinkedHashMap) this.LIZLLL).get(channel);
        objectRef2.element = r22;
        if (r22 == 0) {
            ?? atomicLong3 = new AtomicLong(0L);
            objectRef2.element = atomicLong3;
            this.LIZLLL.put(channel, atomicLong3);
        }
        atomicLong2.set(jCurrentTimeMillis);
        ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.paging.SearchSmartPagingServiceImpl.updateGeneralFeature.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                SearchSmartFeatureConfig searchSmartFeatureConfig = new SearchSmartFeatureConfig(SearchSmartFeatureConfig.FeatureType.BIZS_AND_KEYS);
                SearchSmartPagingConfigEpt searchSmartPagingConfigEpt = SearchSmartPagingConfigEpt.LIZ;
                String str = channel;
                ALambdaS938S0100000_1 aLambdaS938S0100000_1 = new ALambdaS938S0100000_1(searchSmartFeatureConfig, 9);
                searchSmartPagingConfigEpt.getClass();
                SearchSmartPagingConfigEpt.LIZ(str, aLambdaS938S0100000_1);
                Object stringFeature = ISearchSmartFeatureService.Companion.instance().getStringFeature(searchSmartFeatureConfig);
                ConcurrentHashMap<String, String> concurrentHashMap = this.LIZ;
                String str2 = channel;
                if (stringFeature != null) {
                    string = stringFeature.toString();
                } else {
                    string = null;
                }
                concurrentHashMap.put(str2, string);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                objectRef2.element.set(jCurrentTimeMillis2 - jCurrentTimeMillis);
                objectRef.element.set(jCurrentTimeMillis2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.search.smart.paging.ISearchSmartPagingService
    public final String getGeneralFeature(String channel) {
        boolean z;
        Object objCreateFailure;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        long j;
        boolean z2;
        long j2;
        String str;
        long j3;
        boolean z3;
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Object obj = null;
        if (!LIZIZ(channel)) {
            return null;
        }
        String strTryGetStringFeature = this.LIZ.get(channel);
        if (strTryGetStringFeature == null) {
            z = true;
        } else {
            z = false;
        }
        SearchSmartPagingConfigEpt.LIZ.getClass();
        Long l = (Long) ((LinkedHashMap) SearchSmartPagingConfigEpt.LIZLLL).get(channel);
        if (l == null) {
            try {
                JsonObject jsonObject = (JsonObject) SearchSmartPagingConfigEpt.LIZIZ.getValue();
                if (jsonObject != null) {
                    asJsonObject = jsonObject.getAsJsonObject(channel);
                } else {
                    asJsonObject = null;
                }
                if (asJsonObject == null || (jsonElement = asJsonObject.get("expire_duration")) == null) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = Long.valueOf(jsonElement.getAsLong());
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.str.sma.pag2.sea52", "exp1du", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Long l2 = (Long) obj;
            if (l2 == null) {
                l = 1000L;
            } else {
                l = l2;
            }
            SearchSmartPagingConfigEpt.LIZLLL.put(channel, l);
        }
        long jLongValue = l.longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicLong atomicLong = (AtomicLong) ((LinkedHashMap) this.LIZJ).get(channel);
        if (atomicLong != null) {
            j = atomicLong.get();
        } else {
            j = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - j > jLongValue) {
            z2 = true;
        } else {
            z2 = false;
        }
        AtomicLong atomicLong2 = (AtomicLong) ((LinkedHashMap) this.LIZIZ).get(channel);
        if (atomicLong2 != null) {
            j2 = atomicLong2.get();
        } else {
            j2 = jCurrentTimeMillis;
        }
        long j4 = jCurrentTimeMillis - j2;
        if (!z && !z2) {
            str = "cache";
        } else {
            SearchSmartFeatureConfig searchSmartFeatureConfig = new SearchSmartFeatureConfig(SearchSmartFeatureConfig.FeatureType.BIZS_AND_KEYS);
            SearchSmartPagingConfigEpt searchSmartPagingConfigEpt = SearchSmartPagingConfigEpt.LIZ;
            ALambdaS938S0100000_1 aLambdaS938S0100000_1 = new ALambdaS938S0100000_1(searchSmartFeatureConfig, 8);
            searchSmartPagingConfigEpt.getClass();
            SearchSmartPagingConfigEpt.LIZ(channel, aLambdaS938S0100000_1);
            strTryGetStringFeature = ISearchSmartFeatureService.Companion.instance().tryGetStringFeature(searchSmartFeatureConfig);
            str = "no_lock";
        }
        AtomicLong atomicLong3 = (AtomicLong) ((LinkedHashMap) this.LIZLLL).get(channel);
        if (atomicLong3 != null) {
            j3 = atomicLong3.get();
        } else {
            j3 = 0;
        }
        if (strTryGetStringFeature == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("is_cache_empty", i);
            jSONObject.put("total_duration", j4);
            jSONObject.put("cache_duration", j3);
            if (z3) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("is_result_empty", i2);
            if (z2) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.put("is_expired", i3);
            jSONObject.put("expire_duration", jLongValue);
            jSONObject.put("data_source", str);
            jSONObject.put("channel", channel);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_smart_feature_obtain", jSONObject, "com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.paging.SearchSmartPagingEventHelper", "com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.paging.SearchSmartPagingEventHelper", "sendObtainEvent", "(ZJJZZJLjava/lang/String;Ljava/lang/String;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
            return strTryGetStringFeature;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.d.mix.str.sma.pag2.sea302", "senobte", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
            return strTryGetStringFeature;
        }
    }
}
