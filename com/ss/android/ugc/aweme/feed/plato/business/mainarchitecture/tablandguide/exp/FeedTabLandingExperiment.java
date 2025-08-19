package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp;

import X.C905303Yy;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("feed_tab_landing_guide_abtest_key")
/* loaded from: classes12.dex */
public final class FeedTabLandingExperiment {

    @Group(isDefault = true, value = "线上对照无组件")
    public static final C905303Yy LIZ = new C905303Yy();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(493));
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    public static C905303Yy LIZIZ() {
        return (C905303Yy) LIZIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    static {
        /*
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment r0 = new com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment
            X.03Yy r0 = new X.03Yy
            r0.<init>()
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment.LIZ = r0
            r0 = 493(0x1ed, float:6.91E-43)
            kotlin.jvm.internal.AFLambdaS297S0000000_1 r0 = kotlin.jvm.internal.AFLambdaS297S0000000_1.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS297S0000000_1 r0 = (kotlin.jvm.internal.AFLambdaS297S0000000_1) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment.LIZIZ = r0
            X.03Yy r0 = LIZIZ()
            java.lang.String[] r0 = r0.LIZIZ()
            r2 = 1
            if (r0 == 0) goto L26
            int r1 = r0.length
            r0 = 0
            if (r1 != 0) goto L27
        L26:
            r0 = 1
        L27:
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment.LIZJ = r0
            X.03Yy r0 = LIZIZ()
            java.lang.Boolean r0 = r0.LIZ()
            if (r0 == 0) goto L37
            boolean r2 = r0.booleanValue()
        L37:
            com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment.LIZLLL = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment.<clinit>():void");
    }

    public static boolean LIZ(String str) {
        String[] strArrLIZIZ;
        boolean zContains;
        if (str == null || str.length() == 0 || (strArrLIZIZ = LIZIZ().LIZIZ()) == null || strArrLIZIZ.length == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkExpValueInSupport value.tabLandSupportList?.contains(tabId) ");
        String[] strArrLIZIZ2 = LIZIZ().LIZIZ();
        if (strArrLIZIZ2 != null) {
            zContains = ArraysKt___ArraysKt.contains(strArrLIZIZ2, str);
        } else {
            zContains = false;
        }
        sb.append(zContains);
        StringBuilderCache.release(sb);
        String[] strArrLIZIZ3 = LIZIZ().LIZIZ();
        if (strArrLIZIZ3 == null) {
            return false;
        }
        return ArraysKt___ArraysKt.contains(strArrLIZIZ3, str);
    }
}
