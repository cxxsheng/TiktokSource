package com.ss.android.ugc.aweme.tools.infini.im;

import X.C698970RNc;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class IMShootTogetherMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CreativeMonitorExperiment.LIZIZ(4, "pitaya_shoot_together", message);
    }

    public static void LIZIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CreativeMonitorExperiment.LIZIZ(4, "pitaya_shoot_together", message);
    }

    public static void LIZLLL(ShootTogetherEntryData data, String eventName) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS896S0100000_12(data, 1056));
    }

    public static void LIZJ(final ShootTogetherEntryData data, final C698970RNc result, final String moment, final long j, final long j2, final int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(moment, "moment");
        CreativeMonitorExperiment.LJII("chat_group_photo_identify", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.im.IMShootTogetherMob$reportFaceIdentifyMob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                MobUtilsKt.LJIJI(creativeMobEvent, data.getConversationId(), data.getToUserId(), data.getEnterFrom(), data.getEnterMethod());
                if (result.LIZ == 1) {
                    str = "success";
                } else {
                    str = "failed";
                }
                creativeMobEvent.appendParam("identify_result", str);
                creativeMobEvent.appendParam("identify_moment", moment);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("detect_duration", j2);
                creativeMobEvent.appendParam("type", result.LIZIZ);
                creativeMobEvent.appendParam("suppose_type", i);
                creativeMobEvent.appendParam("face_count", result.LIZJ);
                creativeMobEvent.appendParam("invalid", result.LIZLLL);
                creativeMobEvent.appendParam("occlusion", Double.valueOf(result.LJ));
                return Unit.INSTANCE;
            }
        });
    }
}
