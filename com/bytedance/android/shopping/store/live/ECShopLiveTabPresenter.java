package com.bytedance.android.shopping.store.live;

import X.C1164804aJ;
import X.C598070NRa;
import X.C603250Nea;
import X.InterfaceC603750NfO;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopLiveTabPresenter extends ECShopBasePresenter {
    public final C603250Nea r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7266t;
    public final Lazy u;
    public View v;

    public final void M0() {
        FragmentManager childFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        View view = this.s;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.v;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.v;
        if (view3 != null) {
            view3.setAlpha(0.0f);
        }
        if (this.f7266t) {
            return;
        }
        this.f7266t = true;
        Fragment fragment = this.a;
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null && (fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction()) != null) {
            Fragment fragment2 = (Fragment) this.u.getValue();
            Intrinsics.checkNotNull(fragment2);
            fragmentTransactionBeginTransaction.add(R.id.x83, fragment2);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECShopLiveTabPresenter(Fragment fragment) {
        InterfaceC603750NfO interfaceC603750NfO;
        super(fragment);
        C603250Nea c603250NeaUH = null;
        if ((fragment instanceof InterfaceC603750NfO) && (interfaceC603750NfO = (InterfaceC603750NfO) fragment) != null) {
            c603250NeaUH = interfaceC603750NfO.uH();
        }
        this.r = c603250NeaUH;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 466));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<C598070NRa> mutableLiveData;
        this.v = getQuery().find(R.id.x83).view();
        this.s = getQuery().find(R.id.x99).view();
        View view = this.v;
        if (view != null) {
            view.setVisibility(8);
        }
        C603250Nea c603250Nea = this.r;
        if (c603250Nea != null && (mutableLiveData = c603250Nea.k) != null) {
            mutableLiveData.observe(i0(), new C1164804aJ(new ALambdaS898S0100000_14(this, 325)));
        }
        d0().C.LIZIZ(i0(), new AObjectS152S0100000_14(this, 234), false);
    }
}
