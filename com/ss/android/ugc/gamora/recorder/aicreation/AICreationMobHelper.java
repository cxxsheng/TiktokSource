package com.ss.android.ugc.gamora.recorder.aicreation;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0133100_9;
import kotlin.jvm.internal.ALambdaS0S6000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(boolean z, long j, boolean z2, Integer num) {
        CreativeMonitorExperiment.LJII("ai_creation_huafeng_effects", new ALambdaS0S0133100_9(z, j, false, 0, 0, z2, 0, num, 0));
    }

    public static void LIZ(final long j, final String effectId, final String categoryKey, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        CreativeMonitorExperiment.LJII("ai_creation_cover", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AICreationMobHelper$mobAICreationCover$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("category_key", categoryKey);
                creativeMobEvent.appendParam("is_cache", z2 ? 1 : 0);
                creativeMobEvent.appendParam("effect_id", effectId);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(String clickContent, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(clickContent, "clickContent");
        CreativeMonitorExperiment.LJII("role_manage_click", new ALambdaS0S6000000_9(clickContent, str, str2, str3, str4, str5, 4));
    }

    public static void LIZJ(boolean z, long j, boolean z2, int i, int i2, int i3, boolean z3) {
        CreativeMonitorExperiment.LJII("ai_creation_my_effects", new ALambdaS0S0133100_9(z, j, z2, i, i2, z3, i3, null, 1));
    }

    public static void LIZLLL(final boolean z, final long j, final boolean z2, final int i, final int i2, final int i3, final String categoryKey, final boolean z3) {
        final Integer num = null;
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        CreativeMonitorExperiment.LJII("ai_creation_network_category", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AICreationMobHelper$mobNetworkCategory$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("is_preload", z2 ? 1 : 0);
                creativeMobEvent.appendParam("cursor", i);
                creativeMobEvent.appendParam("count", i2);
                creativeMobEvent.appendParam("is_cache", z3 ? 1 : 0);
                creativeMobEvent.appendParam("sorting_position", i3);
                creativeMobEvent.appendParam("category_key", categoryKey);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                return Unit.INSTANCE;
            }
        });
    }
}
