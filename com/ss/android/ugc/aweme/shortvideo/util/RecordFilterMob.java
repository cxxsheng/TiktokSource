package com.ss.android.ugc.aweme.shortvideo.util;

import X.C0R29;
import X.C0R72;
import X.C0R74;
import X.C0SYF;
import X.C0T61;
import X.C756220Tej;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordFilterMob {
    public static Pair<? extends FilterBean, C0R72> LIZ;

    public static void LIZIZ() {
        CreativeMonitorExperiment.LJII("click_filter_box", AFLambdaS371S0000000_16.get$arr$(331));
    }

    public static void LIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("filter_deleted", new ALambdaS900S0100000_16(shortVideoContext, 754));
    }

    public static void LIZLLL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("click_modify_entrance", new ALambdaS489S0200000_16(shortVideoContext, shortVideoContext, 267));
    }

    public static void LJFF(ShortVideoContext shortVideoContext, FilterBean filterBean) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("show_filter", new ALambdaS489S0200000_16(shortVideoContext, filterBean, 269));
    }

    public static void LJI(ShortVideoContext shortVideoContext, EffectCategoryResponse tab) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(tab, "tab");
        CreativeMonitorExperiment.LJII("click_filter_tab", new ALambdaS482S0200000_9(shortVideoContext, tab, 119));
    }

    public static void LIZJ(ShortVideoContext shortVideoContext, FilterBean filterBean, C0R74 c0r74) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        CreativeMonitorExperiment.LJII("adjust_filter_complete", new ALambdaS239S0300000_16(shortVideoContext, filterBean, c0r74, 243));
    }

    public static void LJ(FragmentActivity activity, ShortVideoContext shortVideoContext, C0R29 event) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(event, "event");
        C0R72 c0r72 = event.LIZIZ;
        Intrinsics.checkNotNullParameter(c0r72, "<this>");
        if (Intrinsics.areEqual(c0r72.LIZ, "build_in")) {
            shortVideoContext.M4 = C0SYF.LJII(event.LIZ, event.LIZIZ.LIZIZ.LJIIL());
            shortVideoContext.N4 = event.LIZIZ.LIZJ.LIZJ(event.LIZ);
            if (event.LIZJ) {
                CreativeMonitorExperiment.LJFF("select_filter", C0T61.LIZIZ(shortVideoContext), new ALambdaS489S0200000_16(event, shortVideoContext, 268));
            }
        }
        C756220Tej.LIZ(29, String.valueOf(event.LIZ.getId()));
        C756220Tej.LIZ(7, String.valueOf(event.LIZ.getId()));
        C756220Tej.LIZ(30, event.LIZ.getResId());
        if (LIZ != null) {
            CreativeMonitorExperiment.LJII("adjust_filter_complete", new ALambdaS900S0100000_16(shortVideoContext, 755));
        }
        LIZ = TuplesKt.to(event.LIZ, event.LIZIZ);
    }
}
