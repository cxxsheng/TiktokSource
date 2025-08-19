package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.InterfaceC758870Tj0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorComponent$sceneActions$1$14 extends FunctionReferenceImpl implements Function0<Unit> {
    public TitleEditorComponent$sceneActions$1$14(Object obj) {
        super(0, obj, TitleEditorComponent.class, "notifyExpandAreaShow", "notifyExpandAreaShow()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        TitleEditorComponent titleEditorComponent = (TitleEditorComponent) this.receiver;
        InterfaceC758870Tj0 interfaceC758870Tj0 = (InterfaceC758870Tj0) titleEditorComponent.i.getValue(titleEditorComponent, TitleEditorComponent.N[7]);
        if (interfaceC758870Tj0 != null) {
            interfaceC758870Tj0.yO();
        }
    }
}
