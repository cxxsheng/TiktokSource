package com.ss.android.ugc.aweme.shortvideo.scan.base;

import X.C693740R2z;
import X.InterfaceC684450QmG;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanBEFViewViewModel extends JediViewModel<ScanBEFViewState> implements InterfaceC684450QmG, LifecycleOwner {
    public final ScanBEFViewComponent a;
    public final Lifecycle b;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ScanBEFViewState(new C693740R2z(), null);
    }

    @Override // X.InterfaceC684450QmG
    public final void Ty(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        setState(new ALambdaS67S1000000_16(path, 15));
    }

    @Override // X.InterfaceC684450QmG
    public final void rf(boolean z) {
        if (z) {
            this.a.B0();
        } else {
            this.a.A0();
        }
    }

    public ScanBEFViewViewModel(ScanBEFViewComponent scanBEFViewComponent, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(scanBEFViewComponent, "scanBEFViewComponent");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = scanBEFViewComponent;
        this.b = lifecycle;
    }
}
