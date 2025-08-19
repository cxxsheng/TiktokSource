package com.ss.android.ugc.gamora.editor;

import X.C709730Rlw;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final /* synthetic */ class EditRootScene$compileStickers$1 extends FunctionReferenceImpl implements Function1<C709730Rlw, Unit> {
    public EditRootScene$compileStickers$1(Object obj) {
        super(1, obj, EditRootScene.class, "realGoNext", "realGoNext(Lcom/ss/android/ugc/gamora/editor/GoNextActionData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C709730Rlw c709730Rlw) {
        invoke2(c709730Rlw);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C709730Rlw p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((EditRootScene) this.receiver).LLLLLZL(p0);
    }
}
