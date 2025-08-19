package com.ss.android.ugc.aweme.sticker.flash_mob;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FlashMobStickerMobHelper {
    public static long LIZ;
    public static long LIZIZ;
    public static final /* synthetic */ int LIZJ = 0;

    public static void LIZ(String event, final String str, final String str2, final String str3, final String str4, final String str5, final Function1 function1) {
        Intrinsics.checkNotNullParameter(event, "event");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(event, "prop_move")) {
            if (jCurrentTimeMillis - LIZIZ >= 1000) {
                LIZIZ = jCurrentTimeMillis;
            } else {
                return;
            }
        } else if (Intrinsics.areEqual(event, "prop_adjust")) {
            if (jCurrentTimeMillis - LIZ < 1000) {
                return;
            } else {
                LIZ = jCurrentTimeMillis;
            }
        }
        CreativeMonitorExperiment.LJII(event, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobStickerMobHelper$mob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("content_source", str2);
                creativeMobEvent.appendParam("content_type", str3);
                creativeMobEvent.appendParam("creation_id", str4);
                creativeMobEvent.appendParam("shoot_way", str5);
                creativeMobEvent.appendParam("sticker_type", "flash_mob");
                Function1<EventMapBuilder, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(creativeMobEvent);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
