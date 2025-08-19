package com.ss.android.ugc.aweme.tools.infini.cover;

import com.ss.android.ugc.aweme.tools.infini.core.undo.UndoRedoApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class CoverEditOperateUIComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function0<Unit> {
    public CoverEditOperateUIComponent$sceneActions$1$8(Object obj) {
        super(0, obj, CoverEditOperateUIComponent.class, "redo", "redo()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        UndoRedoApi undoRedoApiP0 = ((CoverEditOperateUIComponent) this.receiver).P0();
        if (undoRedoApiP0 != null) {
            undoRedoApiP0.mi0();
        }
    }
}
