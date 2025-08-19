package com.bytedance.commerce.base.number;

import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class NumberUtilKt {
    /* renamed from: float, reason: not valid java name */
    public static final float m391float(double d) {
        return new BigDecimal(String.valueOf(d)).floatValue();
    }
}
