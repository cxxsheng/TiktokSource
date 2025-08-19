package com.ss.android.ugc.aweme.tools.infini.im;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS2S2110000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMRecognizeSenseLogger {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CreativeMonitorExperiment.LIZIZ(6, "ImLog_Recognize_Sense", msg);
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CreativeMonitorExperiment.LIZIZ(4, "ImLog_Recognize_Sense", msg);
    }

    public static void LIZLLL(IMRecognizeSenseEntryData iMRecognizeSenseEntryData) {
        CreativeMonitorExperiment.LJII("facial_features_challenge_confirm_page_show", new ALambdaS896S0100000_12(iMRecognizeSenseEntryData, 1054));
    }

    public static void LJ(IMRecognizeSenseEntryData iMRecognizeSenseEntryData) {
        CreativeMonitorExperiment.LJII("facial_features_challenge_generate_page_click", new ALambdaS137S1100000_12(iMRecognizeSenseEntryData, "cancel", 100));
    }

    public static void LJI(IMRecognizeSenseEntryData data, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS896S0100000_12(data, 1055));
    }

    public static void LIZJ(IMRecognizeSenseEntryData iMRecognizeSenseEntryData, String actionType, String imgSource, boolean z) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(imgSource, "imgSource");
        CreativeMonitorExperiment.LJII("facial_features_challenge_confirm_page_click", new ALambdaS2S2110000_12(iMRecognizeSenseEntryData, actionType, imgSource, z, 5));
    }

    public static void LJFF(final String actionType, final String stage, final String state, Double d, String str, Integer num, Long l, int i) {
        final Integer num2 = num;
        final String str2 = str;
        final Double d2 = d;
        final Long l2 = null;
        if ((i & 8) != 0) {
            d2 = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            num2 = null;
        }
        if ((i & 64) == 0) {
            l2 = l;
        }
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        ThreadExtensionKt.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger$mobPerformState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final String str3 = actionType;
                final String str4 = stage;
                final String str5 = state;
                final Double d3 = d2;
                final Integer num3 = num2;
                final String str6 = str2;
                final Long l3 = l2;
                CreativeMonitorExperiment.LJII("im_face_puzzle_perform_state", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger$mobPerformState$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("action_type", str3);
                        creativeMobEvent.appendParam("stage", str4);
                        creativeMobEvent.appendParam("state", str5);
                        Double d4 = d3;
                        if (d4 != null) {
                            creativeMobEvent.appendParam("facial_cover_rate", Double.valueOf(d4.doubleValue()));
                        }
                        Integer num4 = num3;
                        if (num4 != null) {
                            creativeMobEvent.appendParam("error_code", num4.intValue());
                        }
                        String str7 = str6;
                        if (str7 != null) {
                            creativeMobEvent.appendParam("effect_type", str7);
                        }
                        Long l4 = l3;
                        if (l4 != null) {
                            creativeMobEvent.appendParam("duration", l4.longValue());
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }
}
