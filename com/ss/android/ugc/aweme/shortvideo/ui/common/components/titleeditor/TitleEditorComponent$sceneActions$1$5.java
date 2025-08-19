package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public TitleEditorComponent$sceneActions$1$5(Object obj) {
        super(1, obj, TitleEditorComponent.class, "onTitleEditorFocusChange", "onTitleEditorFocusChange(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((TitleEditorComponent) this.receiver).f12611J.LJFF(Boolean.valueOf(z));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
