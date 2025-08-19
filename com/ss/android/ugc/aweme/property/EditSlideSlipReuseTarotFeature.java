package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("slide_generic_template_reuse_tarot_feature")
/* loaded from: classes32.dex */
public final class EditSlideSlipReuseTarotFeature {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(588));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && ExtractFeatureOptV2.LIZ()) {
            return true;
        }
        return false;
    }
}
