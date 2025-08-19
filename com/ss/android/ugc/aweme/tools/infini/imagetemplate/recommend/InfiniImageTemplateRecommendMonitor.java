package com.ss.android.ugc.aweme.tools.infini.imagetemplate.recommend;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.model.ImageTemplateRecommendMobConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniImageTemplateRecommendMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ImageTemplateRecommendMobConfig imageTemplateRecommendMobConfig) {
        CreativeMonitorExperiment.LJII("image_template_recommend_fetch_effect_result", new ALambdaS934S0100000_50(imageTemplateRecommendMobConfig, 249));
    }

    public static void LIZIZ(final boolean z, String str, Long l, Long l2, Integer num, String str2, int i) {
        final Integer num2 = num;
        final Long l3 = l2;
        final Long l4 = l;
        final String str3 = str;
        final String str4 = null;
        if ((i & 2) != 0) {
            str3 = null;
        }
        if ((i & 4) != 0) {
            l4 = null;
        }
        if ((i & 8) != 0) {
            l3 = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 32) == 0) {
            str4 = str2;
        }
        CreativeMonitorExperiment.LJII("image_template_recommend_scan_result", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.recommend.InfiniImageTemplateRecommendMonitor$mobScanResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                String str5 = str3;
                Object obj = "";
                if (str5 == null) {
                    str5 = "";
                }
                creativeMobEvent.appendParam("tab_name", str5);
                Object obj2 = l4;
                if (obj2 == null) {
                    obj2 = "";
                }
                creativeMobEvent.appendParam("duration", obj2);
                Long l5 = l3;
                if (l5 != null) {
                    obj = l5;
                }
                creativeMobEvent.appendParam("total_duration", obj);
                Integer num3 = num2;
                if (num3 != null) {
                    creativeMobEvent.appendParam("error_code", num3.intValue());
                }
                String str6 = str4;
                if (str6 != null) {
                    creativeMobEvent.appendParam("error_msg", str6);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
