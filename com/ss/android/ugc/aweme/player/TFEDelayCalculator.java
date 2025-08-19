package com.ss.android.ugc.aweme.player;

import X.AnonymousClass0223;
import X.C19948612uf;
import X.C595102Dq;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.player.ab.PlayerLaunchOpt;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.FloatList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TFEDelayCalculator {
    public static final Keva LIZ = PlayerLaunchOpt.LIZJ();
    public static final FloatList LIZIZ = PlayerSettingCenter.getTfeDelayDefaultParamsConfig();
    public static final FloatList LIZJ = PlayerSettingCenter.getTfeDelayFailedParamsConfig();

    @JvmStatic
    public static final void LIZIZ() {
        AnonymousClass0223.LIZ(AFLambdaS338S0000000_40.get$arr$(737));
    }

    public static float LIZ(FloatList floatList) {
        float fFloatValue;
        Object objLJFF;
        String string;
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("static");
        Float fValueOf = null;
        if (c19948612ufLJIIL != null && (objLJFF = c19948612ufLJIIL.LJFF("overall_score", null)) != null && (string = objLJFF.toString()) != null) {
            fValueOf = Float.valueOf(Float.parseFloat(string));
        }
        if (fValueOf != null) {
            LIZ.storeFloat("keva_key_overall_score", fValueOf.floatValue());
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = LIZ.getFloat("keva_key_overall_score", -1.0f);
        }
        if (floatList == null || floatList.size() != 5) {
            return -1.0f;
        }
        float fFloatValue2 = floatList.get(0).floatValue();
        float fFloatValue3 = floatList.get(1).floatValue() - fFloatValue;
        Float f = floatList.get(2);
        Intrinsics.checkNotNullExpressionValue(f, "get(...)");
        float fFloatValue4 = fFloatValue2 + (fFloatValue3 * f.floatValue());
        Float f2 = floatList.get(3);
        Intrinsics.checkNotNullExpressionValue(f2, "get(...)");
        float fFloatValue5 = f2.floatValue();
        Float f3 = floatList.get(4);
        Intrinsics.checkNotNullExpressionValue(f3, "get(...)");
        return Math.max(fFloatValue5, Math.min(fFloatValue4, f3.floatValue()));
    }
}
