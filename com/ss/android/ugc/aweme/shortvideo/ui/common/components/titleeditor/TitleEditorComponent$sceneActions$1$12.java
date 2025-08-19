package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorComponent$sceneActions$1$12 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TitleEditorComponent$sceneActions$1$12(Object obj) {
        super(1, obj, TitleEditorComponent.class, "onKeyboardHide", "onKeyboardHide(I)V", 0);
    }

    public final void invoke(int i) {
        ((TitleEditorComponent) this.receiver).LJII(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
