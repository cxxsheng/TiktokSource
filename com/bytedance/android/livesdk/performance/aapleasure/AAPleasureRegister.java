package com.bytedance.android.livesdk.performance.aapleasure;

import X.C282210Av2;
import X.InterfaceC282200Av1;
import com.bytedance.android.live.core.utils.GlobalHandler;
import java.util.HashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AAPleasureRegister {
    public static final HashMap<String, C282210Av2> LIZ = new HashMap<>();

    public static void LIZJ() {
        LIZ(AtomicAbilityLabel.live_resource_brightness_service, AFLambdaS302S0000000_6.get$arr$(289));
        LIZ(AtomicAbilityLabel.live_resource_trace_report, AFLambdaS302S0000000_6.get$arr$(295));
        LIZ(AtomicAbilityLabel.live_resource_preview_behavior, AFLambdaS302S0000000_6.get$arr$(296));
        LIZ(AtomicAbilityLabel.live_resource_report_logger_behavior, AFLambdaS302S0000000_6.get$arr$(297));
        LIZ(AtomicAbilityLabel.live_resource_preview_guide_anim, AFLambdaS302S0000000_6.get$arr$(298));
        LIZ(AtomicAbilityLabel.live_resource_preview_extend_area_anim, AFLambdaS302S0000000_6.get$arr$(299));
        LIZ(AtomicAbilityLabel.live_resource_preview_bottom_extend_anim, AFLambdaS302S0000000_6.get$arr$(300));
        LIZ(AtomicAbilityLabel.live_resource_preview_hot_comment_anim, AFLambdaS302S0000000_6.get$arr$(301));
        LIZ(AtomicAbilityLabel.live_resource_performance_behavior, AFLambdaS302S0000000_6.get$arr$(302));
        LIZ(AtomicAbilityLabel.live_resource_alogger_behavior, AFLambdaS302S0000000_6.get$arr$(279));
        LIZ(AtomicAbilityLabel.live_resource_user_behavior_monitor_behavior, AFLambdaS302S0000000_6.get$arr$(280));
        LIZ(AtomicAbilityLabel.live_resource_move_sampling_behavior, AFLambdaS302S0000000_6.get$arr$(281));
        LIZ(AtomicAbilityLabel.live_resource_multilink_radio_base_degrade, AFLambdaS302S0000000_6.get$arr$(282));
        LIZ(AtomicAbilityLabel.live_resource_multilink_video_link_enable, AFLambdaS302S0000000_6.get$arr$(283));
        LIZ(AtomicAbilityLabel.live_resource_multilink_toolbar_degrade, AFLambdaS302S0000000_6.get$arr$(284));
        LIZ(AtomicAbilityLabel.live_resource_multilink_shake_match, AFLambdaS302S0000000_6.get$arr$(285));
        LIZ(AtomicAbilityLabel.live_resource_multilink_sei_consume, AFLambdaS302S0000000_6.get$arr$(286));
        LIZ(AtomicAbilityLabel.live_resource_multilink_dynamic_bg, AFLambdaS302S0000000_6.get$arr$(287));
        LIZ(AtomicAbilityLabel.live_resource_multilink_video_effect, AFLambdaS302S0000000_6.get$arr$(288));
        LIZ(AtomicAbilityLabel.live_resource_multilink_base_degrade, AFLambdaS302S0000000_6.get$arr$(290));
        LIZ(AtomicAbilityLabel.live_resource_multilink_extreme_degrade, AFLambdaS302S0000000_6.get$arr$(291));
        LIZ(AtomicAbilityLabel.live_resource_multilink_battle_base_degrade, AFLambdaS302S0000000_6.get$arr$(292));
        LIZ(AtomicAbilityLabel.live_resource_multilink_ktv_base, AFLambdaS302S0000000_6.get$arr$(293));
        LIZ(AtomicAbilityLabel.live_resource_multilink_ktv_preview_song, AFLambdaS302S0000000_6.get$arr$(294));
    }

    public static void LIZ(AtomicAbilityLabel atomicAbilityLabel, Function0 function0) {
        InterfaceC282200Av1 interfaceC282200Av1 = (InterfaceC282200Av1) function0.invoke();
        if (interfaceC282200Av1 != null) {
            C282210Av2 c282210Av2 = new C282210Av2(atomicAbilityLabel.getLabel());
            c282210Av2.LIZIZ = interfaceC282200Av1;
            GlobalHandler.LIZIZ().post(new AtomicAbilityHolder$injectAbility$1(c282210Av2, MapsKt__MapsKt.emptyMap()));
            LIZ.put(atomicAbilityLabel.getLabel(), c282210Av2);
        }
    }

    public static void LIZIZ(String label, InterfaceC282200Av1 ability) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(ability, "ability");
        HashMap<String, C282210Av2> map = LIZ;
        if (map.containsKey(label)) {
            C282210Av2 c282210Av2 = map.get(label);
            if (c282210Av2 != null) {
                c282210Av2.LIZIZ = ability;
                c282210Av2.LIZJ = 0;
                c282210Av2.LIZLLL = "0";
                c282210Av2.LIZ(2);
                return;
            }
            return;
        }
        C282210Av2 c282210Av22 = new C282210Av2(label);
        c282210Av22.LIZIZ = ability;
        GlobalHandler.LIZIZ().post(new AtomicAbilityHolder$injectAbility$1(c282210Av22, MapsKt__MapsKt.emptyMap()));
        map.put(label, c282210Av22);
    }
}
