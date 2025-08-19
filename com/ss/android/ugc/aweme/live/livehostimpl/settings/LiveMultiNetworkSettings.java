package com.ss.android.ugc.aweme.live.livehostimpl.settings;

import X.C19827712bA;
import X.C855730Xaq;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ttnet.TTNetInit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("live_multi_network_config")
/* loaded from: classes35.dex */
public final class LiveMultiNetworkSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C19827712bA LIZ = new C19827712bA();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(759));

    public static boolean LIZ() {
        if (((C19827712bA) LIZIZ.getValue()).LIZ() && LiveAPIAbilitySettings.LIZ().LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Lazy lazy = LIZIZ;
        if (((C19827712bA) lazy.getValue()).LIZJ()) {
            int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
            if (LiveAPIAbilitySettings.LIZ().LIZ() && LIZ() && effectiveConnectionType <= ((C19827712bA) lazy.getValue()).LIZIZ() && effectiveConnectionType != 0 && C855730Xaq.LIZJ.LIZ(0, "key_switch_net_permission_r") == 1) {
                return true;
            }
            return false;
        }
        if (LiveAPIAbilitySettings.LIZ().LIZ() && LIZ() && TTNetInit.getEffectiveConnectionType() <= ((C19827712bA) lazy.getValue()).LIZIZ()) {
            return true;
        }
        return false;
    }
}
