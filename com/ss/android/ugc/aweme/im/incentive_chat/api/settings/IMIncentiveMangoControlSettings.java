package com.ss.android.ugc.aweme.im.incentive_chat.api.settings;

import X.C1855440yH5;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_incentive_mango_control_settings")
/* loaded from: classes31.dex */
public final class IMIncentiveMangoControlSettings {
    public static final IMIncentiveMangoControlSettings LIZ = new IMIncentiveMangoControlSettings();

    @Group(isDefault = true, value = "默认配置")
    public static final C1855440yH5 LIZIZ = new C1855440yH5(true, true, true, true, true, true, true, true, true, false);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(376));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(377));

    public static C1855440yH5 LIZ() {
        return (C1855440yH5) LIZLLL.getValue();
    }

    public final boolean LIZLLL() {
        if (LIZ().LJFF()) {
            long jLIZIZ = PlatformAbility.LIZIZ.getIncentive().LIZIZ();
            getClass();
            if (LIZIZ(jLIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(long j) {
        if (!LIZ().LIZ()) {
            return false;
        }
        if (LIZ().LIZIZ()) {
            return true;
        }
        Lazy lazy = LIZJ;
        if (j <= ((Number) ((Pair) lazy.getValue()).getFirst()).longValue() || j >= ((Number) ((Pair) lazy.getValue()).getSecond()).longValue()) {
            return false;
        }
        return true;
    }
}
