package com.ss.android.ugc.aweme.tools.infini.applytemplate.async;

import X.C500380Jd3;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MobExtensionKt {
    public static final void LIZJ(final int i, final String str, final String str2) {
        final String str3 = "notification";
        CreativeMonitorExperiment.LJII("aigc_template_async_to_edit", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt$mobAigcAsyncToEdit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                String str4 = str;
                if (str4 == null) {
                    str4 = "";
                }
                creativeMobEvent.appendParam("mv_id", str4);
                creativeMobEvent.appendParam("error_msg", str2);
                creativeMobEvent.appendParam("enter_from", str3);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZ(final int i, final String enterFrom, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("aigc_template_async_download_resource", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt$mobAigcAsyncDownloadResource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                String str3 = str;
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam("mv_id", str3);
                creativeMobEvent.appendParam("error_msg", str2);
                creativeMobEvent.appendParam("enter_from", enterFrom);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZIZ(final int i, final String effectId, final String taskId, final String aigcGeneratedMode, final int i2, final String errorMsg, final CreationData creationData, final String aigcType) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(aigcGeneratedMode, "aigcGeneratedMode");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        CreativeMonitorExperiment.LJII("aigc_template_async_save_draft", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.applytemplate.async.MobExtensionKt$mobAigcAsyncToDraft$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("task_id", taskId);
                creativeMobEvent.appendParam("mv_id", effectId);
                creativeMobEvent.appendParam("effect_id", effectId);
                creativeMobEvent.appendParam("error_msg", errorMsg);
                creativeMobEvent.appendParam("aigc_loading_type", i2);
                creativeMobEvent.appendParam("aigc_generated_mode", aigcGeneratedMode);
                String shootWay = creationData.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                creativeMobEvent.appendParam("shoot_way", shootWay);
                String creationId = creationData.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                creativeMobEvent.appendParam("creation_id", creationId);
                creativeMobEvent.appendParam("aigc_type", aigcType);
                return Unit.INSTANCE;
            }
        });
    }
}
