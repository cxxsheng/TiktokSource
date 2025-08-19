package com.ss.android.ugc.aweme.nativetext;

import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$11 extends FunctionReferenceImpl implements Function4<CharSequence, Integer, Integer, Integer, Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$11(Object obj) {
        super(4, obj, BaseNativeTextInputUIComponent.class, "onTextChange", "onTextChange(Ljava/lang/CharSequence;III)V", 0);
    }

    public final void invoke(CharSequence charSequence, int i, int i2, int i3) {
        ((BaseNativeTextInputUIComponent) this.receiver).P0(i, i2, i3, charSequence);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
        invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }
}
