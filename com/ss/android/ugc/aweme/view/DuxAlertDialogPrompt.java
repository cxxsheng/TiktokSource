package com.ss.android.ugc.aweme.view;

import X.C0S0W;
import X.InterfaceC428000Gjb;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DuxAlertDialogPrompt extends DuxMultiStylePrompt {
    public final Lazy LJ;
    public boolean LJFF;
    public boolean LJI;

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final String LIZIZ() {
        return "alert";
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final void LIZJ() {
        ((InterfaceC428000Gjb) this.LJ.getValue()).dismiss();
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final boolean LIZLLL() {
        return ((InterfaceC428000Gjb) this.LJ.getValue()).isShowing();
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final void LJFF(int i, int i2) {
        ((InterfaceC428000Gjb) this.LJ.getValue()).show();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxAlertDialogPrompt(Context context, C0S0W config) {
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 860));
    }
}
