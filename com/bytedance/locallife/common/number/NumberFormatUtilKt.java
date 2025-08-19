package com.bytedance.locallife.common.number;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NumberFormatUtilKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(280));

    public static final String LIZ(float f, int i) {
        double dDoubleValue = new BigDecimal(String.valueOf(f)).doubleValue();
        Lazy lazy = LIZ;
        DecimalFormat decimalFormat = (DecimalFormat) lazy.getValue();
        decimalFormat.setGroupingUsed(false);
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumIntegerDigits(1);
        decimalFormat.setMinimumFractionDigits(i);
        decimalFormat.setMaximumFractionDigits(i);
        String str = ((NumberFormat) lazy.getValue()).format(dDoubleValue);
        Intrinsics.checkNotNullExpressionValue(str, "safeDecimalFormat.format(this)");
        return str;
    }
}
