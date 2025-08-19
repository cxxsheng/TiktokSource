package com.ss.android.ugc.aweme.c2recommend.service.preloadtask;

import X.C1240930iHw;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.api.PreloadTaskPriority;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.exp.C2PreloadDataTypeExp;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2PrefetchTaskWhenLaunchIdle implements IC2LaunchPreloadTask {
    public static volatile C2PrefetchTaskWhenLaunchIdle LIZIZ;

    public static C2PrefetchTaskWhenLaunchIdle LIZJ() {
        if (LIZIZ == null) {
            synchronized (C2PrefetchTaskWhenLaunchIdle.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2PrefetchTaskWhenLaunchIdle();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final int priority() {
        return PreloadTaskPriority.PREFETCH_WHEN_LAUNCH_IDLE.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a7  */
    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r5) {
        /*
            r4 = this;
            java.lang.String r0 = "paramsMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchBeat.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.exp.C2PrefetchStrategy.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto La7
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.exp.C2PrefetchStrategy.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L47
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchBeat.LIZ
            java.lang.Object r0 = r0.getValue()
            X.02iG r0 = (X.C704502iG) r0
            boolean r0 = r0.LIZIZ()
        L30:
            java.lang.String r3 = "launchIdlePrefetch"
            if (r0 == 0) goto Lab
            X.0iHw r2 = X.C1240930iHw.LIZIZ
            java.lang.String r0 = "冷启idea预请求数据"
            r2.i(r3, r0)
            java.util.Set<java.lang.String> r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchHelper.LIZ
            com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType r0 = com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType.COLD_LAUNCH_IDLE
            X.1BHC r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchHelper.LIZ(r0, r1)
            com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchHelper.LIZLLL(r0)
            return
        L47:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.exp.C2PrefetchStrategy.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L62
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchBeat.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.02iG r0 = (X.C704502iG) r0
            boolean r0 = r0.LIZIZ()
            goto L30
        L62:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.exp.C2PrefetchStrategy.LIZLLL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchBeat.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.02iG r0 = (X.C704502iG) r0
            boolean r0 = r0.LIZIZ()
            goto L30
        L7d:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.exp.C2PrefetchStrategy.LJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La9
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchBeat.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.02iG r0 = (X.C704502iG) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto La9
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchBeat.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.02iG r0 = (X.C704502iG) r0
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto La9
        La7:
            r0 = 1
            goto L30
        La9:
            r0 = 0
            goto L30
        Lab:
            X.0iHw r1 = X.C1240930iHw.LIZIZ
            java.lang.String r0 = "冷启idea预请求数据，不满足条件"
            r1.i(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.service.preloadtask.C2PrefetchTaskWhenLaunchIdle.LIZ(java.util.Map):void");
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final boolean LIZIZ(C2PreloadType preloadType, Map<String, ? extends Object> paramsMap) {
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("冷启 preloadType ");
        sb.append(preloadType);
        c1240930iHw.i("launchIdlePrefetch", StringBuilderCache.release(sb));
        if (preloadType == C2PreloadType.COLD_LAUNCH_IDLE) {
            C2RecommendPreRenderAb.LIZ.getClass();
            if (C2RecommendPreRenderAb.LJFF() && C2PreloadDataTypeExp.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
