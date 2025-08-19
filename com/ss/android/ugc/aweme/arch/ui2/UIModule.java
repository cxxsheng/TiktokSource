package com.ss.android.ugc.aweme.arch.ui2;

import X.C08TW;
import X.InterfaceC1038770d1s;
import X.InterfaceC374110Ees;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class UIModule<S extends InterfaceC374110Ees, VM extends StateViewModel<S>> implements InterfaceC1038770d1s<S> {
    public final VM a;
    public Context b;
    public final boolean c;
    public View d;

    public void LJIL() {
    }

    public boolean LJJIFFI() {
        return this.c;
    }

    public final Context LJJ() {
        Context context = this.b;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public UIModule(VM viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.c = true;
    }

    @Override // X.InterfaceC1038990d2E
    public final void v6(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        VM vm = this.a;
        vm.getClass();
        vm.cl1(event);
    }

    public void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.b = context;
        this.d = rootView;
    }

    public final void LJJIII(LifecycleOwner lifecycleOwner) {
        if (LJJIFFI()) {
            this.a.el1(lifecycleOwner, new ALambdaS908S0100000_24(this, 107));
        }
    }
}
