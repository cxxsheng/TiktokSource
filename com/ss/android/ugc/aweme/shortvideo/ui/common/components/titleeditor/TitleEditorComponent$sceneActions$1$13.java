package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.InterfaceC748890TJc;
import X.InterfaceC758850Tiy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorComponent$sceneActions$1$13 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public TitleEditorComponent$sceneActions$1$13(Object obj) {
        super(1, obj, TitleEditorComponent.class, "onEditorExpandOrHide", "onEditorExpandOrHide(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        TitleEditorComponent titleEditorComponent = (TitleEditorComponent) this.receiver;
        InterfaceC748890TJc interfaceC748890TJcI0 = titleEditorComponent.I0();
        if (interfaceC748890TJcI0 != null) {
            interfaceC748890TJcI0.xd1(z);
        }
        if (z) {
            InterfaceC758850Tiy interfaceC758850TiyP0 = titleEditorComponent.P0();
            if (interfaceC758850TiyP0 != null) {
                interfaceC758850TiyP0.wq(false);
                return;
            }
            return;
        }
        InterfaceC758850Tiy interfaceC758850TiyP02 = titleEditorComponent.P0();
        if (interfaceC758850TiyP02 != null) {
            interfaceC758850TiyP02.Ma0();
        }
        InterfaceC758850Tiy interfaceC758850TiyP03 = titleEditorComponent.P0();
        if (interfaceC758850TiyP03 == null) {
            return;
        }
        interfaceC758850TiyP03.wq(true);
    }
}
