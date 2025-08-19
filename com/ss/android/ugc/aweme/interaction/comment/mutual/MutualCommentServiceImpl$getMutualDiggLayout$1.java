package com.ss.android.ugc.aweme.interaction.comment.mutual;

import X.C1065510dj0;
import X.C114K;
import X.InterfaceC1065460div;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;

/* loaded from: classes18.dex */
public final class MutualCommentServiceImpl$getMutualDiggLayout$1 implements InterfaceC1065460div {
    public final Lazy LIZ;

    public final void LIZIZ() {
        ((C114K) this.LIZ.getValue()).LIZJ();
    }

    public MutualCommentServiceImpl$getMutualDiggLayout$1(C1065510dj0 c1065510dj0) {
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(c1065510dj0, 406));
    }

    @Override // X.InterfaceC1065460div
    public final C114K LIZ(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != null) {
            ((C114K) this.LIZ.getValue()).setLifecycleOwner(lifecycleOwner);
        }
        return (C114K) this.LIZ.getValue();
    }
}
