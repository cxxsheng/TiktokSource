package com.ss.ugc.android.editor.core.draft;

import X.C0SHZ;
import X.C0SLJ;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DraftManager implements C0SLJ {
    public final C0SHZ LIZ;
    public final Lazy LIZIZ;

    @Override // X.C0SLJ
    public final void LIZ() {
        ((C0SLJ) this.LIZIZ.getValue()).LIZ();
    }

    public DraftManager(C0SHZ editorContext) {
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        this.LIZ = editorContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1376));
    }
}
