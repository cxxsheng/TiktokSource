package com.ss.android.ugc.aweme.feed.cache;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.experiment.AsyncPrepareVideoExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheEnsureLaunchExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheSceneExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FeedCacheConfig {
    public static final Lazy<Boolean> LIZ;
    public static final Lazy<Boolean> LIZIZ;
    public static final Lazy<Boolean> LIZJ;
    public static final Lazy<Boolean> LIZLLL;
    public static final Lazy<Boolean> LJ;
    public static final Lazy<Integer> LJFF;
    public static final Lazy<Boolean> LJI;
    public static final Lazy<Boolean> LJII;
    public static final Lazy<Integer> LJIIIIZZ;
    public static final Lazy<Integer> LJIIIZ;
    public static final Lazy<Integer> LJIIJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$enable$2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
            /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
                /*
                    r8 = this;
                    com.ss.aweme.paas.CallScope r7 = new com.ss.aweme.paas.CallScope
                    r7.<init>()
                    com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                    com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                    com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                    boolean r0 = r7.getHasMatched()
                    if (r0 != 0) goto L4f
                    com.ss.aweme.paas.CallResult r6 = r7.getCallResult()
                    kotlin.Lazy<java.lang.Boolean> r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig.LIZ
                    com.ss.android.ugc.aweme.local_test.LocalTestApi r1 = com.ss.android.ugc.aweme.local_test.LocalTest.get()
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r0 = r0.getApplicationContext()
                    boolean r0 = r1.isOscarRun(r0)
                    r5 = 0
                    if (r0 != 0) goto L49
                    com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
                    r4 = 1
                    java.lang.String r0 = "mark_feed_cache_crowd"
                    r3 = 31744(0x7c00, float:4.4483E-41)
                    boolean r0 = r1.getBooleanValue(r4, r0, r3, r5)
                    r2 = 2
                    if (r0 == 0) goto L5b
                    com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
                    java.lang.String r0 = "enable_feed_cache_crowd"
                    int r0 = r1.getIntValue(r4, r0, r3, r5)
                    if (r0 == r4) goto L6d
                    if (r0 != r2) goto L5b
                L49:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                    r6.value = r0
                L4f:
                    com.ss.aweme.paas.CallResult r0 = r7.getCallResult()
                    T r0 = r0.value
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    return r0
                L5b:
                    int r0 = X.C01M8.LIZ
                    if (r0 == r4) goto L6d
                    if (r0 == r2) goto L49
                    com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
                    java.lang.String r0 = "is_feed_load_cache_v3"
                    int r0 = r1.getIntValue(r4, r0, r3, r5)
                    if (r0 != r4) goto L49
                L6d:
                    r5 = 1
                    goto L49
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$enable$2.invoke():java.lang.Object");
            }
        });
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$noneLauncherEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = true;
                if ((((Number) FeedCacheSceneExperiment.LIZ.getValue()).intValue() & 1) != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$noneColdBootEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                if ((((Number) FeedCacheSceneExperiment.LIZ.getValue()).intValue() & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$ensureLaunch$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Lazy lazy = FeedCacheEnsureLaunchExperiment.LIZ;
                return Boolean.valueOf(((Boolean) FeedCacheEnsureLaunchExperiment.LIZ.getValue()).booleanValue());
            }
        });
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$asyncPrepareVideo$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Lazy lazy = AsyncPrepareVideoExperiment.LIZ;
                return Boolean.valueOf(((Boolean) AsyncPrepareVideoExperiment.LIZ.getValue()).booleanValue());
            }
        });
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$pullType$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return 8;
            }
        });
        LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$cacheMaxBitRateEnabled$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.FALSE;
            }
        });
        LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$disableDashEnabled$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "feed_cache_disable_dash_enable", 31744, true));
            }
        });
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$feedRetryCount$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_cache_feed_retry_count", 31744, 0));
            }
        });
        LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$videoRetryCount$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_cache_video_retry_count", 31744, 0));
            }
        });
        LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig$Companion$videoDownloadOption$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_cache_video_download_option", 31744, 0));
            }
        });
    }
}
