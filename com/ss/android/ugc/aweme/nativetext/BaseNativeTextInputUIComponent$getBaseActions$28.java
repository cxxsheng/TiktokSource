package com.ss.android.ugc.aweme.nativetext;

import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S0001000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$28 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public BaseNativeTextInputUIComponent$getBaseActions$28(Object obj) {
        super(1, obj, BaseNativeTextInputUIComponent.class, "onInputAreaHeightChanged", "onInputAreaHeightChanged(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        uIStateComponent.setState(new ALambdaS32S0001000_17(i, 1));
    }
}
