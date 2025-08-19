package com.ss.android.ugc.aweme.fastpublish;

import X.C425670Gfq;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class LightningMobKt {
    public static final void LIZIZ(String str, final Function1<? super EventMapBuilder, Unit> appendEventMap) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(appendEventMap, "appendEventMap");
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.fastpublish.LightningMobKt$mob$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                Function1<EventMapBuilder, Unit> function1 = appendEventMap;
                EventMapBuilder eventMapBuilder2 = eventMapBuilderNewBuilder;
                Intrinsics.checkNotNull(eventMapBuilder2);
                function1.invoke(eventMapBuilder2);
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, BaseShortVideoContext shortVideoContext, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (z) {
            str = "video_edit_page";
        } else {
            str = "video_post_page";
        }
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("creation_id", shortVideoContext.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("content_type", C425670Gfq.LIZIZ(shortVideoContext));
        eventMapBuilder.appendParam("content_source", C425670Gfq.LIZ(shortVideoContext));
        eventMapBuilder.appendParam("group_id", shortVideoContext.getEditContextModel().getOriginalGroupId());
    }
}
