package com.ss.android.ugc.aweme.sticker.slideslip.config;

import X.C706930RhQ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@SettingsKey("sticker_bottom_slide_slip")
/* loaded from: classes9.dex */
public final class SlideSlipBottomStickerExperiment {

    @Group(isDefault = true, value = "default")
    public static final C706930RhQ LIZ = new C706930RhQ(false, false, false, false, true, 30, false, false, false, true, false, false, true, false, false, false, false, false, false, false, 0, false, false, -1, 10, -1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(713));

    public static C706930RhQ LIZIZ() {
        return (C706930RhQ) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        return LIZIZ().LJI();
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        return LIZIZ().LJIJI();
    }

    @JvmStatic
    public static final boolean LJ() {
        return LIZIZ().LJIJJLI();
    }

    @JvmStatic
    public static final int LJI() {
        return LIZIZ().LJJI();
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZIZ().LIZLLL() && ((Boolean) SlideSlipMasterConfig.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF() {
        if (LIZIZ().LJJ() && LIZIZ().LJIIZILJ()) {
            return true;
        }
        return false;
    }
}
