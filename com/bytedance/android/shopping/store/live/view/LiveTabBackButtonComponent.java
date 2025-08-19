package com.bytedance.android.shopping.store.live.view;

import X.InterfaceC778480UYx;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LiveTabBackButtonComponent implements InterfaceC778480UYx {
    public final Fragment LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC778480UYx
    public final void LIZ() {
    }

    @Override // X.InterfaceC778480UYx
    public final void LIZJ() {
    }

    @Override // X.InterfaceC778480UYx
    public final String tag() {
        return "external_left_back";
    }

    @Override // X.InterfaceC778480UYx
    public final ViewGroup LIZIZ() {
        return (ViewGroup) this.LIZIZ.getValue();
    }

    public LiveTabBackButtonComponent(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 57));
    }
}
