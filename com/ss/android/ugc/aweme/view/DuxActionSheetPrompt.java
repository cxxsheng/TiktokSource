package com.ss.android.ugc.aweme.view;

import X.C0S0W;
import X.InterfaceC703660Rc9;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class DuxActionSheetPrompt extends DuxMultiStylePrompt {
    public final FragmentActivity LJ;
    public final Lazy LJFF;
    public boolean LJI;

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final String LIZIZ() {
        return "bottom";
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final boolean LIZLLL() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final void LIZJ() {
        ((InterfaceC703660Rc9) this.LJFF.getValue()).dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxActionSheetPrompt(FragmentActivity activity, C0S0W config) {
        super(activity, config);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJ = activity;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 859));
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final void LJFF(int i, int i2) {
        this.LJI = true;
        InterfaceC703660Rc9 interfaceC703660Rc9 = (InterfaceC703660Rc9) this.LJFF.getValue();
        FragmentManager supportFragmentManager = this.LJ.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        interfaceC703660Rc9.show(supportFragmentManager, "DuxActionSheetPrompt");
    }
}
