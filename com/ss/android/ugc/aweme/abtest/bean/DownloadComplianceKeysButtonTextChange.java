package com.ss.android.ugc.aweme.abtest.bean;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

@ABKey("diversion_luna_btn_text_type")
/* loaded from: classes35.dex */
public final class DownloadComplianceKeysButtonTextChange {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(326));

    public static boolean LIZ() {
        if (GuideUseLunaUtils.LJIL(false) || ((Number) LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        if (((Number) LIZ.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
