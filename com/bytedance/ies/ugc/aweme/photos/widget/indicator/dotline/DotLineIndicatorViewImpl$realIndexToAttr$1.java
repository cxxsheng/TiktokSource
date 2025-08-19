package com.bytedance.ies.ugc.aweme.photos.widget.indicator.dotline;

import X.C975170bNI;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes17.dex */
public final /* synthetic */ class DotLineIndicatorViewImpl$realIndexToAttr$1 extends FunctionReferenceImpl implements Function3<Integer, Integer, Float, Integer> {
    public DotLineIndicatorViewImpl$realIndexToAttr$1(Object obj) {
        super(3, obj, C975170bNI.class, "calculateFractionInt", "calculateFractionInt(IIF)I", 0);
    }

    public final Integer invoke(int i, int i2, float f) {
        this.receiver.getClass();
        return Integer.valueOf((int) ((i * (1 - f)) + (i2 * f)));
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2, Float f) {
        return invoke(num.intValue(), num2.intValue(), f.floatValue());
    }
}
