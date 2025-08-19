package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C0SNI;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorBottomBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<C0SNI, Unit> {
    public ADVEditorBottomBarComponent$sceneActions$1$1(Object obj) {
        super(1, obj, ADVEditorBottomBarComponent.class, "registerToEditorPlayground", "registerToEditorPlayground(Lcom/ss/ugc/android/editor/bottom/IBottomPanel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0SNI c0sni) {
        invoke2(c0sni);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0SNI p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ADVEditorBottomBarComponent) this.receiver).t0().pC0(p0);
    }
}
