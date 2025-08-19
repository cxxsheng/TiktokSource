package com.ss.android.ugc.aweme.memories.utils;

import X.C09H4;
import X.C0LCR;
import X.C1387660m6b;
import X.C676990QaE;
import X.C761090Tma;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.settings.AnnualMemoryAggregateConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS17S0000100_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes5.dex */
public final class AnnualMemoryDataUtil {
    public static final AnnualMemoryDataUtil LIZ = new AnnualMemoryDataUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(247));
    public static final String LIZJ;
    public static final Lazy LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static long LJIIIIZZ;
    public static boolean LJIIIZ;
    public static int LJIIJ;

    public static C676990QaE LIZ() {
        return (C676990QaE) LIZIZ.getValue();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ().LJI);
        sb.append("_keva");
        LIZJ = StringBuilderCache.release(sb);
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(321));
    }

    public static void LIZJ() {
        try {
            if (Intrinsics.areEqual(AnnualMemoryAggregateConfig.LIZ().LIZLLL(), Boolean.TRUE)) {
                if (System.currentTimeMillis() - ((Keva) LIZLLL.getValue()).getLong("last_preload_remote_video_time", 0L) > AnnualMemoryAggregateConfig.LIZ().LJIIL() * 60 * 1000) {
                    IExternalService.Companion.asyncSpi(null).execute(AFLambdaS365S0000000_12.get$arr$(506));
                }
                List<String> listLJI = AnnualMemoryAggregateConfig.LIZ().LJI();
                if (listLJI == null || !listLJI.isEmpty()) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(new C09H4(CoroutineExceptionHandler.Key)), null, new AnnualMemoryDataUtil$preloadRemoteVideo$1$2(listLJI, null), 2, null);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.ut.ann78", "prerem1vi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJFF(int i) {
        LJIIJ = i;
    }

    public static void LJI(long j) {
        LJ = j;
    }

    public static void LJII(boolean z) {
        LJI = z;
    }

    public static void LJIIIIZZ(long j) {
        LJFF = j;
    }

    public static void LIZIZ(long j) {
        CreativeMonitorExperiment.LJII("annual_memory_perf", new ALambdaS17S0000100_12(j, 1));
    }

    public static void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(AnnualMemoryAggregateConfig.LIZ().LJIIIIZZ(), Boolean.TRUE)) {
            C0LCR.LIZ.getClass();
            C1387660m6b.LIZ().LJIIIIZZ(LIZ());
            C761090Tma.LIZJ.LJIIJ("annual activity erase album because of config");
        }
        C0LCR.LIZ.getClass();
        if (C1387660m6b.LIZ().LIZJ(LIZ().LJI) && C1387660m6b.LIZ().LJIIIZ(LIZ().LJI) < 1) {
            C1387660m6b.LIZ().LJIIIIZZ(LIZ());
            C761090Tma.LIZJ.LJIIJ("annual activity erase album because of data");
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnnualMemoryDataUtil$prepareData$1(context, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(androidx.fragment.app.FragmentActivity r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil$queryAnnualData$1
            if (r0 == 0) goto L8d
            r11 = r14
            com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil$queryAnnualData$1 r11 = (com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil$queryAnnualData$1) r11
            int r2 = r11.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8d
            int r2 = r2 - r1
            r11.label = r2
        L12:
            java.lang.Object r1 = r11.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r2 = 1
            if (r0 == 0) goto L5e
            if (r0 != r2) goto La7
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            X.0LLO r1 = (X.C0LLO) r1
            if (r1 == 0) goto La2
            java.util.List<com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData> r2 = r1.LIZ
            if (r2 == 0) goto La2
            Y.AComparatorS66S0000000_12 r1 = new Y.AComparatorS66S0000000_12
            r0 = 10
            r1.<init>(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.sortedWith(r2, r1)
            if (r0 == 0) goto La2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r0.iterator()
        L40:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData r0 = (com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData) r0
            java.lang.String r0 = r0.getUri()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r0 = r0.getPath()
            if (r0 == 0) goto L40
            r2.add(r0)
            goto L40
        L5e:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0m6b r0 = X.C0LCR.LIZ
            r0.getClass()
            X.0LCR r0 = X.C1387660m6b.LIZ()
            r5 = r13
            r0.LIZIZ(r5)
            X.0LCR r4 = X.C1387660m6b.LIZ()
            X.0QaE r6 = LIZ()
            r7 = 0
            X.0LCS r0 = com.ss.android.ugc.aweme.memories.settings.AnnualMemoryAggregateConfig.LIZ()
            int r0 = r0.LJIILIIL()
            long r9 = (long) r0
            r0 = 2
            long r0 = (long) r0
            long r9 = r9 * r0
            r11.label = r2
            java.lang.Object r1 = r4.LJFF(r5, r6, r7, r9, r11)
            if (r1 != r3) goto L22
            return r3
        L8d:
            com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil$queryAnnualData$1 r11 = new com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil$queryAnnualData$1
            r11.<init>(r12, r14)
            goto L12
        L93:
            X.0LCS r0 = com.ss.android.ugc.aweme.memories.settings.AnnualMemoryAggregateConfig.LIZ()
            int r0 = r0.LJIILIIL()
            java.util.List r0 = kotlin.collections.CollectionsKt.take(r2, r0)
            if (r0 == 0) goto La2
            return r0
        La2:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        La7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil.LJ(androidx.fragment.app.FragmentActivity, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
