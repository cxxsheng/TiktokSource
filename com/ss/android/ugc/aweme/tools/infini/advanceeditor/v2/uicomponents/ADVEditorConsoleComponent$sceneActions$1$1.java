package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents;

import X.C0SN4;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class ADVEditorConsoleComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function1<C0SN4, Unit> {
    public ADVEditorConsoleComponent$sceneActions$1$1(Object obj) {
        super(1, obj, ADVEditorConsoleComponent.class, "registerToEditorPlayground", "registerToEditorPlayground(Lcom/ss/ugc/android/editor/components/base/console/ConsoleBar;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0SN4 c0sn4) {
        invoke2(c0sn4);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0SN4 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ADVEditorConsoleComponent) this.receiver).t0().qP0(p0);
    }
}
