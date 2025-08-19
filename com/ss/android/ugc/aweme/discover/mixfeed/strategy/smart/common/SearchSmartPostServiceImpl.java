package com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.common;

import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.smart.common.ISearchSmartPostService;
import com.ss.android.ugc.aweme.search.smart.feature.ISearchSmartFeatureService;
import com.ss.android.ugc.aweme.search.smart.feature.SearchSmartFeatureConfig;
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
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class SearchSmartPostServiceImpl implements ISearchSmartPostService {
    public static volatile SearchSmartPostServiceImpl LJI;
    public final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();
    public final Map<String, AtomicLong> LIZJ = new LinkedHashMap();
    public final Map<String, AtomicLong> LIZLLL = new LinkedHashMap();
    public final Map<String, AtomicLong> LJ = new LinkedHashMap();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 108));

    public static SearchSmartPostServiceImpl LIZIZ() {
        if (LJI == null) {
            synchronized (SearchSmartPostServiceImpl.class) {
                if (LJI == null) {
                    LJI = new SearchSmartPostServiceImpl();
                }
            }
        }
        return LJI;
    }

    @Override // com.ss.android.ugc.aweme.search.smart.common.ISearchSmartPostService
    public final JSONObject LIZ(String channel) {
        boolean z;
        long j;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!LIZJ(channel)) {
            return null;
        }
        String str = this.LIZIZ.get(channel);
        boolean z2 = true;
        if (str == null) {
            z = true;
        } else {
            z = false;
        }
        SearchSmartPostConfigEpt.LIZ.getClass();
        long jLIZ = SearchSmartPostConfigEpt.LIZ(channel);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicLong atomicLong = (AtomicLong) ((LinkedHashMap) this.LIZLLL).get(channel);
        if (atomicLong != null) {
            j = atomicLong.get();
        } else {
            j = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - j <= jLIZ) {
            z2 = false;
        }
        AtomicLong atomicLong2 = (AtomicLong) ((LinkedHashMap) this.LIZJ).get(channel);
        if (atomicLong2 != null) {
            atomicLong2.get();
        }
        if (!z && !z2) {
            return AnchorV3PromotionRequestParamKt.toJSONObject(str);
        }
        SearchSmartFeatureConfig searchSmartFeatureConfig = new SearchSmartFeatureConfig(SearchSmartFeatureConfig.FeatureType.BIZS_AND_KEYS);
        SearchSmartPostConfigEpt.LIZIZ(channel, new ALambdaS938S0100000_1(searchSmartFeatureConfig, 6));
        Object objLIZ = ISearchSmartFeatureService.Companion.instance().LIZ(searchSmartFeatureConfig);
        if (!(objLIZ instanceof JSONObject)) {
            return null;
        }
        return (JSONObject) objLIZ;
    }

    public final boolean LIZJ(String channel) {
        Object objCreateFailure;
        boolean z;
        Intrinsics.checkNotNullParameter(channel, "channel");
        SearchSmartPostConfigEpt.LIZ.getClass();
        Boolean bool = (Boolean) ((LinkedHashMap) SearchSmartPostConfigEpt.LIZJ).get(channel);
        if (bool == null) {
            Object obj = null;
            try {
                JsonObject jsonObject = (JsonObject) SearchSmartPostConfigEpt.LIZIZ.getValue();
                if (jsonObject != null && jsonObject.getAsJsonObject(channel) != null) {
                    z = true;
                } else {
                    z = false;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.str.sma.com.SearchSmartPostConfigEpt", "gcha2ena", "java/lang/Throwable", ProfileManager.VERSION);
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
            SearchSmartPostConfigEpt.LIZJ.put(channel, bool);
        }
        if (bool.booleanValue() && ((Boolean) this.LJFF.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.smart.common.ISearchSmartPostService
    public final String getGeneralFeature(String channel) {
        boolean z;
        long j;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!LIZJ(channel)) {
            return null;
        }
        String str = this.LIZIZ.get(channel);
        boolean z2 = true;
        if (str == null) {
            z = true;
        } else {
            z = false;
        }
        SearchSmartPostConfigEpt.LIZ.getClass();
        long jLIZ = SearchSmartPostConfigEpt.LIZ(channel);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicLong atomicLong = (AtomicLong) ((LinkedHashMap) this.LIZLLL).get(channel);
        if (atomicLong != null) {
            j = atomicLong.get();
        } else {
            j = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - j <= jLIZ) {
            z2 = false;
        }
        AtomicLong atomicLong2 = (AtomicLong) ((LinkedHashMap) this.LIZJ).get(channel);
        if (atomicLong2 != null) {
            atomicLong2.get();
        }
        if (z || z2) {
            SearchSmartFeatureConfig searchSmartFeatureConfig = new SearchSmartFeatureConfig(SearchSmartFeatureConfig.FeatureType.BIZS_AND_KEYS);
            SearchSmartPostConfigEpt.LIZIZ(channel, new ALambdaS938S0100000_1(searchSmartFeatureConfig, 5));
            return ISearchSmartFeatureService.Companion.instance().tryGetStringFeature(searchSmartFeatureConfig);
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13, types: [T, java.lang.Object, java.util.concurrent.atomic.AtomicLong] */
    /* JADX WARN: Type inference failed for: r3v12, types: [T, java.lang.Object, java.util.concurrent.atomic.AtomicLong] */
    @Override // com.ss.android.ugc.aweme.search.smart.common.ISearchSmartPostService
    public final void updateGeneralFeature(final String channel) {
        Object objCreateFailure;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!LIZJ(channel)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r2 = ((LinkedHashMap) this.LIZLLL).get(channel);
        objectRef.element = r2;
        if (r2 == 0) {
            ?? atomicLong = new AtomicLong(0L);
            objectRef.element = atomicLong;
            this.LIZLLL.put(channel, atomicLong);
        }
        long j = jCurrentTimeMillis - ((AtomicLong) objectRef.element).get();
        SearchSmartPostConfigEpt.LIZ.getClass();
        Long l = (Long) ((LinkedHashMap) SearchSmartPostConfigEpt.LJ).get(channel);
        if (l == null) {
            Object obj = null;
            try {
                JsonObject jsonObject = (JsonObject) SearchSmartPostConfigEpt.LIZIZ.getValue();
                if (jsonObject != null && (asJsonObject = jsonObject.getAsJsonObject(channel)) != null && (jsonElement = asJsonObject.get("update_duration")) != null) {
                    objCreateFailure = Long.valueOf(jsonElement.getAsLong());
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.str.sma.com.SearchSmartPostConfigEpt", "udu", "java/lang/Throwable", ProfileManager.VERSION);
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
        AtomicLong atomicLong2 = (AtomicLong) ((LinkedHashMap) this.LIZJ).get(channel);
        if (atomicLong2 == null) {
            atomicLong2 = new AtomicLong(0L);
            this.LIZJ.put(channel, atomicLong2);
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? r22 = ((LinkedHashMap) this.LJ).get(channel);
        objectRef2.element = r22;
        if (r22 == 0) {
            ?? atomicLong3 = new AtomicLong(0L);
            objectRef2.element = atomicLong3;
            this.LJ.put(channel, atomicLong3);
        }
        atomicLong2.set(jCurrentTimeMillis);
        ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.common.SearchSmartPostServiceImpl.updateGeneralFeature.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                SearchSmartFeatureConfig searchSmartFeatureConfig = new SearchSmartFeatureConfig(SearchSmartFeatureConfig.FeatureType.BIZS_AND_KEYS);
                SearchSmartPostConfigEpt searchSmartPostConfigEpt = SearchSmartPostConfigEpt.LIZ;
                String str = channel;
                ALambdaS938S0100000_1 aLambdaS938S0100000_1 = new ALambdaS938S0100000_1(searchSmartFeatureConfig, 7);
                searchSmartPostConfigEpt.getClass();
                SearchSmartPostConfigEpt.LIZIZ(str, aLambdaS938S0100000_1);
                Object stringFeature = ISearchSmartFeatureService.Companion.instance().getStringFeature(searchSmartFeatureConfig);
                ConcurrentHashMap<String, String> concurrentHashMap = this.LIZIZ;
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
}
