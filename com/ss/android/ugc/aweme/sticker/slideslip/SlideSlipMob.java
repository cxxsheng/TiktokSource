package com.ss.android.ugc.aweme.sticker.slideslip;

import X.C0QNC;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SlideSlipMob {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static Pair LIZIZ(SlipEffect slipEffect) {
        String tabName;
        String effectId;
        if (slipEffect instanceof C0QNC) {
            C0QNC c0qnc = (C0QNC) slipEffect;
            tabName = c0qnc.getTabName();
            effectId = c0qnc.getEffect().getEffectId();
        } else {
            tabName = "";
            effectId = "";
        }
        return TuplesKt.to(tabName, effectId);
    }

    public static HashMap LIZ(ShortVideoContext shortVideoContext) {
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", "video_shoot_page");
        pairArr[1] = TuplesKt.to("creation_id", shortVideoContext.F);
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[2] = TuplesKt.to("shoot_way", shootWay);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    public static void LJ(ShortVideoContext shortVideoContext, SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("click_prop_slide_bar_more", new ALambdaS489S0200000_16(shortVideoContext, (ShortVideoContext) LIZIZ(slipEffect), (Pair<String, String>) 299));
    }

    public static void LJFF(ShortVideoContext shortVideoContext, String enterMethod) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("prop_slide_bar_show", new ALambdaS141S1100000_16(shortVideoContext, enterMethod, 50));
    }

    public static void LIZLLL(ShortVideoContext shortVideoContext, SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Pair pairLIZIZ = LIZIZ(slipEffect);
        if (((CharSequence) pairLIZIZ.getSecond()).length() > 0) {
            return;
        }
        CreativeMonitorExperiment.LJII("prop_cancel", new ALambdaS489S0200000_16(shortVideoContext, (ShortVideoContext) pairLIZIZ, (Pair<String, String>) 298));
    }

    public static void LIZJ(ShortVideoContext shortVideoContext, String enterMethod, SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("close_prop_slide_bar", new ALambdaS98S1200000_16(shortVideoContext, (ShortVideoContext) enterMethod, (String) LIZIZ(slipEffect), (Pair<String, String>) 23));
    }

    public static void LJI(final long j, final boolean z, final String clickMethod, final String dataSource, final ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        CreativeMonitorExperiment.LJII("tools_performance_slide_slip_fetch_data", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipMob$mobSlideFetchData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("is_cache", Boolean.valueOf(z));
                creativeMobEvent.appendParam("click_method", clickMethod);
                creativeMobEvent.appendParam("data_source", dataSource);
                creativeMobEvent.appendParam("enter_from", "video_shoot_page");
                creativeMobEvent.appendParam("creation_id", shortVideoContext.F);
                String shootWay = shortVideoContext.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                creativeMobEvent.appendParam("shoot_way", shootWay);
                return Unit.INSTANCE;
            }
        });
    }
}
