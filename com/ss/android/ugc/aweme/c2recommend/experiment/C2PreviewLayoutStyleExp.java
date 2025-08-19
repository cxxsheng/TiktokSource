package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@ABKey("c2_preview_layout_style")
/* loaded from: classes40.dex */
public final class C2PreviewLayoutStyleExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(275));

    public static C2PreviewLayoutType LIZ() {
        int iIntValue = ((Number) LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return C2PreviewLayoutType.HORIZONTAL;
            }
            return C2PreviewLayoutType.WINDOW;
        }
        return C2PreviewLayoutType.VERTICAL;
    }
}
