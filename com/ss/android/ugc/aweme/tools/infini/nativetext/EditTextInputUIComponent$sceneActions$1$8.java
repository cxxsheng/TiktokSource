package com.ss.android.ugc.aweme.tools.infini.nativetext;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class EditTextInputUIComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public EditTextInputUIComponent$sceneActions$1$8(Object obj) {
        super(1, obj, EditTextInputUIComponent.class, "changeFontColor", "changeFontColor(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((EditTextInputUIComponent) this.receiver).p1().E70(null, null, null, Integer.valueOf(i), null);
    }
}
