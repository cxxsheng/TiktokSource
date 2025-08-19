package com.ss.android.ugc.aweme.nativetext;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$27 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$27(Object obj) {
        super(1, obj, BaseNativeTextInputUIComponent.class, "onShouldChangeTextSizeByTextChange", "onShouldChangeTextSizeByTextChange(F)V", 0);
    }

    public final void invoke(float f) {
        ((BaseNativeTextInputUIComponent) this.receiver).N0(f);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }
}
