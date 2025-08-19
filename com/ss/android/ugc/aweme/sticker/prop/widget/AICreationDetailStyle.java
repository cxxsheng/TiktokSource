package com.ss.android.ugc.aweme.sticker.prop.widget;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("tools_ai_creation_detail_style")
/* loaded from: classes22.dex */
public final class AICreationDetailStyle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(529));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1 && AvOutsideServiceImpl.LIZ().abTestService().abAICreationAddEnable()) {
            return true;
        }
        return false;
    }
}
