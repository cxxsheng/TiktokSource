package com.ss.android.ugc.aweme.tools.infini.nativetext;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditTextInputUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public EditTextInputUIComponent$sceneActions$1$1(Object obj) {
        super(0, obj, EditTextInputUIComponent.class, "clickCancel", "clickCancel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        EditTextInputUIComponent editTextInputUIComponent = (EditTextInputUIComponent) this.receiver;
        InfiniNativeTextData infiniNativeTextData = editTextInputUIComponent.s;
        if (infiniNativeTextData != null) {
            editTextInputUIComponent.p1().ie0(infiniNativeTextData);
        }
        editTextInputUIComponent.setState(new ALambdaS901S0100000_17(editTextInputUIComponent, 619));
        editTextInputUIComponent.LJJLIIIIJ(false);
    }
}
