package com.ss.android.ugc.aweme.template;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class GenericTemplateMaterialSorterMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final boolean z) {
        CreativeMonitorExperiment.LJII("move_fragment", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.template.GenericTemplateMaterialSorterMob$mobDragEnd$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str7;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("enter_from", str2);
                creativeMobEvent.appendParam("mv_id", str3);
                creativeMobEvent.appendParam("mv_source", str4);
                creativeMobEvent.appendParam("mv_ability", str5);
                creativeMobEvent.appendParam("mv_provider", str6);
                if (z) {
                    str7 = ProfileManager.VERSION;
                } else {
                    str7 = "0";
                }
                creativeMobEvent.appendParam("is_success", str7);
                return Unit.INSTANCE;
            }
        });
    }
}
