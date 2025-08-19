package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel;

import X.C513150Jxe;
import X.InterfaceC675030QTa;
import Y.AObjectS286S0100000_16;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class UnifyEditorPanelRootComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<InterfaceC675030QTa, Unit> {
    public UnifyEditorPanelRootComponent$sceneActions$1$1(Object obj) {
        super(1, obj, UnifyEditorPanelRootComponent.class, "onTrimComponentCreated", "onTrimComponentCreated(Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/panel/editpanel/trim/UnifyEditorTrimPanelApi;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC675030QTa interfaceC675030QTa) {
        invoke2(interfaceC675030QTa);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC675030QTa p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        UnifyEditorPanelRootComponent unifyEditorPanelRootComponent = (UnifyEditorPanelRootComponent) this.receiver;
        unifyEditorPanelRootComponent.getClass();
        p0.vc().observe(unifyEditorPanelRootComponent, new C513150Jxe(new ALambdaS900S0100000_16(unifyEditorPanelRootComponent, 1146)));
        p0.Ej1().observe(unifyEditorPanelRootComponent, new AObjectS286S0100000_16(unifyEditorPanelRootComponent, 576));
    }
}
