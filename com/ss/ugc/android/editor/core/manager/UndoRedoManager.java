package com.ss.ugc.android.editor.core.manager;

import X.C0SHZ;
import X.C0SM5;
import X.InterfaceC722940SHh;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class UndoRedoManager implements InterfaceC722940SHh {
    public final C0SHZ LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC722940SHh
    public final ArrayList<C0SM5> LIZ() {
        return (ArrayList) this.LJ.getValue();
    }

    @Override // X.InterfaceC722940SHh
    public final boolean LIZIZ() {
        return ((NLEEditor) this.LIZJ.getValue()).LIZIZ();
    }

    @Override // X.InterfaceC722940SHh
    public final boolean LJ() {
        return ((NLEEditor) this.LIZJ.getValue()).LIZ();
    }

    @Override // X.InterfaceC722940SHh
    public final void LIZJ(C0SM5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.LJ.getValue()).contains(listener)) {
            ((ArrayList) this.LJ.getValue()).remove(listener);
        }
    }

    @Override // X.InterfaceC722940SHh
    public final void LIZLLL(C0SM5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LJ.getValue()).contains(listener)) {
            ((ArrayList) this.LJ.getValue()).add(listener);
        }
    }

    public UndoRedoManager(C0SHZ editorContext) {
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        this.LIZ = editorContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1382));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1380));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1381));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(445));
    }
}
