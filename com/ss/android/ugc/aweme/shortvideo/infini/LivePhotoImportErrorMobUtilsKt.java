package com.ss.android.ugc.aweme.shortvideo.infini;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LivePhotoImportErrorMobUtilsKt {
    public static final void LIZ(final Integer num, final Integer num2, final String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("live_photo_import_error", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.infini.LivePhotoImportErrorMobUtilsKt$livePhotoImportErrorMob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("version", num);
                creativeMobEvent.appendParam("size", num2);
                creativeMobEvent.appendParam("error_msg", errorMsg);
                return Unit.INSTANCE;
            }
        });
    }
}
