package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.keva;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PadPIPKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(381));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(382));
    public static final String LIZJ;

    public static Keva LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static Keva LIZJ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static void LIZLLL() {
        LIZIZ().storeBoolean("has_click_pip_guide_dialog_button", true);
    }

    static {
        LIZIZ().getInt("msg_pip_guide_show_time", 0);
        LIZIZ().getInt("close_msg_pip_by_user", 0);
        LIZIZ().getInt("first_show_msg_guide_if_default_open", 0);
        LIZIZ().getLong("last_show_time_if_default_close", 0L);
        LIZJ = "win_close";
    }

    public static void LIZ(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                LIZIZ().storeInt("fast_close", LIZIZ().getInt("fast_close", 0) + 1);
            } else {
                LIZIZ().storeInt("fast_close", 0);
            }
        }
    }

    public static void LJ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(key, "pad_pip_enable_key")) {
            if (BgPIPPlayOptConfig.LIZ()) {
                LIZJ().storeBoolean("pip_key_switch", z);
                return;
            } else {
                LIZIZ().storeBoolean(key, z);
                return;
            }
        }
        if (Intrinsics.areEqual(key, "pip_key_switch")) {
            LIZJ().storeBoolean("pip_key_switch", z);
        } else {
            LIZIZ().storeBoolean(key, z);
        }
    }
}
