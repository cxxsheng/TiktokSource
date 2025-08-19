package com.ss.android.ugc.aweme.detail.widget;

import X.AbstractC550300LbN;
import X.C0GZD;
import X.C0LMC;
import X.C1318760kJT;
import X.C547910LUc;
import X.C547920LUd;
import X.InterfaceC202373140i;
import X.InterfaceC550250LbI;
import Y.AObjectS151S0100000_13;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.PagerAdapter;
import com.ss.android.ugc.aweme.im.service.experiment.ImDetailFragmentNewCallback;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class IMCommonDetailBottomView extends AbstractC550300LbN {
    public final View q;
    public C0LMC r;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550300LbN
    public final boolean LJIILLIIL() {
        return false;
    }

    public void LJJIFFI() {
    }

    public void LJJIII() {
    }

    public final PagerAdapter S4() {
        InterfaceC202373140i adapter;
        C0LMC c0lmc = this.r;
        if (c0lmc != null) {
            adapter = c0lmc.getAdapter();
        } else {
            adapter = null;
        }
        if (!(adapter instanceof PagerAdapter)) {
            return null;
        }
        return (PagerAdapter) adapter;
    }

    public final void LJJII(InterfaceC550250LbI managerCtx) {
        Intrinsics.checkNotNullParameter(managerCtx, "managerCtx");
        this.i = managerCtx;
        this.r = managerCtx.r2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCommonDetailBottomView(View mView) {
        super(mView, new C547920LUd());
        Intrinsics.checkNotNullParameter(mView, "mView");
        InterfaceC550250LbI.u0.getClass();
        this.q = mView;
    }

    @Override // X.AbstractC550300LbN
    public final void LJIJ(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C547910LUc viewModel = this.i.getViewModel();
        if (((Boolean) ImDetailFragmentNewCallback.LIZ.getValue()).booleanValue()) {
            viewModel.g.observe(owner, new C0GZD(new ALambdaS897S0100000_13(this, 128)));
        } else {
            viewModel.f.observe(owner, new AObjectS151S0100000_13(this, 27));
        }
    }
}
