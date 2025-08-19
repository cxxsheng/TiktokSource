package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils;

import X.C0GP2;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0003000_9;
import kotlin.jvm.internal.ALambdaS0S2011000_9;
import kotlin.jvm.internal.ALambdaS1S2001000_9;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIProfilePortraitMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String createRoleStatus, String roleCardType) {
        Intrinsics.checkNotNullParameter(createRoleStatus, "createRoleStatus");
        Intrinsics.checkNotNullParameter(roleCardType, "roleCardType");
        CreativeMonitorExperiment.LJII("click_lora_ai_background", new ALambdaS21S2000000_9(createRoleStatus, roleCardType, 5));
    }

    public static String LIZ(AiPortraitTaskStatusEnum portraitTaskStatus, boolean z) {
        Intrinsics.checkNotNullParameter(portraitTaskStatus, "portraitTaskStatus");
        int i = C0GP2.LIZ[portraitTaskStatus.ordinal()];
        int i2 = 3;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    i2 = 0;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (z) {
                i2 = 2;
            } else {
                i2 = 1;
            }
        }
        return String.valueOf(i2);
    }

    public static void LIZLLL(int i, String enterFrom, String createRoleStatus) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(createRoleStatus, "createRoleStatus");
        CreativeMonitorExperiment.LJII("enter_lora_ai_page", new ALambdaS1S2001000_9(enterFrom, i, createRoleStatus, 0));
    }

    public static void LIZIZ(int i, int i2, int i3, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS0S0003000_9(i, i2, i3, 0));
    }

    public static void LJ(int i, String enterFrom, String createRoleStatus, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(createRoleStatus, "createRoleStatus");
        CreativeMonitorExperiment.LJII("enter_lora_ai_record_page", new ALambdaS0S2011000_9(enterFrom, createRoleStatus, z, i, 1));
    }

    public static void LJFF(final String propId, final String aigcType, final int i, final List list, final boolean z, final Integer num, final Integer num2, final String str, final String enterFrom) {
        Intrinsics.checkNotNullParameter(propId, "propId");
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("show_aigc_record_card", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfilePortraitMobUtils$mobShowAigcRecordCard$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int i2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("prop_id", propId);
                creativeMobEvent.appendParam("aigc_type", aigcType);
                creativeMobEvent.appendParam("is_create_role", i);
                List<String> list2 = list;
                if (list2 != null) {
                    creativeMobEvent.appendParam("role_id_list", list2);
                    creativeMobEvent.appendParam("used_role_cnt", list.size());
                }
                int i3 = 1;
                if (z) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                creativeMobEvent.appendParam("lora_ai_material_type", i2);
                creativeMobEvent.appendParam("status", num);
                Integer num3 = num2;
                if (num3 != null) {
                    if (num3.intValue() != 1) {
                        i3 = 0;
                    }
                    creativeMobEvent.appendParam("is_inviter", i3);
                }
                creativeMobEvent.appendParam("enter_from", enterFrom);
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("record_type", str2);
                return Unit.INSTANCE;
            }
        });
    }
}
