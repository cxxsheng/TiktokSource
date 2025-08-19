package com.ss.android.ugc.aweme.tools.infini.text.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS4S0110100_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TextMonitorKt {
    public static final void LIZJ(CreationData model, boolean z, long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("text_template_list_request", new ALambdaS4S0110100_9(model, z, j, 1));
    }

    public static final void LIZLLL(CreationData model, boolean z, long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("text_template_tab_request", new ALambdaS4S0110100_9(model, z, j, 2));
    }

    public static final void LIZ(final CreationData model, final long j, final long j2, final long j3) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("text_template_apply", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.util.TextMonitorKt$mobApplyTextTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                creativeMobEvent.appendParam("total_themes", System.currentTimeMillis() - j);
                creativeMobEvent.appendParam("apply_time", System.currentTimeMillis() - j2);
                creativeMobEvent.appendParam("ve_cost_time", j3);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZIZ(final CreationData model, final boolean z, final long j, final boolean z2) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("text_template_request", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.text.util.TextMonitorKt$mobRequestTextTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(model));
                creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(model));
                boolean z3 = z;
                String str2 = ProfileManager.VERSION;
                if (!z3) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                creativeMobEvent.appendParam("is_success", str);
                creativeMobEvent.appendParam("request_time", System.currentTimeMillis() - j);
                if (!z2) {
                    str2 = "0";
                }
                creativeMobEvent.appendParam("has_download", str2);
                return Unit.INSTANCE;
            }
        });
    }
}
