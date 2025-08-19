package com.bytedance.android.shopping.slice;

import X.InterfaceC1896310zL0;
import com.bytedance.android.shopping.utils.LargeFontModeUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public final class SlcScaleProvider implements InterfaceC1896310zL0 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(702));

    @Override // X.InterfaceC1896310zL0
    public final float LIZ(String customScaleKey) {
        Intrinsics.checkNotNullParameter(customScaleKey, "customScaleKey");
        if (((Number) this.LIZ.getValue()).intValue() == 1) {
            if (Intrinsics.areEqual(customScaleKey, "original_view_no_extra_large") || Intrinsics.areEqual(customScaleKey, "original_view")) {
                return 1.0f;
            }
            return 0.0f;
        }
        return 0.0f;
    }

    @Override // X.InterfaceC1896310zL0
    public final float LIZIZ(String customScaleKey) {
        Intrinsics.checkNotNullParameter(customScaleKey, "customScaleKey");
        if (((Number) this.LIZ.getValue()).intValue() == 1 && Intrinsics.areEqual(customScaleKey, "original_view_no_extra_large")) {
            return RangesKt___RangesKt.coerceAtMost(1.15f, LargeFontModeUtil.LIZ());
        }
        return 0.0f;
    }
}
