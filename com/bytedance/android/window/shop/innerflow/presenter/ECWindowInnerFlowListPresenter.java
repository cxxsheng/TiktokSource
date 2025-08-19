package com.bytedance.android.window.shop.innerflow.presenter;

import X.C277770Ans;
import X.C357840Dtj;
import X.C597000NMx;
import X.C608070NmM;
import X.C608100NmP;
import X.C608120NmR;
import X.C611360Nrf;
import X.InterfaceC547280LRr;
import Y.ACListenerS51S0100000_14;
import Y.ASListenerS7S0100000_14;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.window.base.utils.playable.controller.playcontrol.WindowPlayControlStrategy;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowActivity;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowViewModel;
import com.bytedance.android.window.shop.innerflow.presenter.ECWindowInnerFlowListPresenter;
import com.bytedance.android.window.shop.innerflow.widget.ECWindowInnerFlowRecyclerView;
import com.bytedance.android.window.shop.widget.WindowStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowListPresenter extends QPresenter implements LifecycleEventObserver {
    public boolean b;
    public boolean c;
    public WindowStatusView d;
    public C608120NmR h;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 793));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 792));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 794));
    public final C608100NmP g = new InterfaceC547280LRr() { // from class: X.0NmP
        @Override // X.InterfaceC547280LRr
        public final void onError() {
            WindowStatusView windowStatusView = null;
            if (this.LIZ.T().getBasicItemCount() == 0) {
                WindowStatusView windowStatusView2 = this.LIZ.d;
                if (windowStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    windowStatusView = windowStatusView2;
                }
                windowStatusView.setVisibility(0);
                windowStatusView.setECStatus(2);
            } else {
                WindowStatusView windowStatusView3 = this.LIZ.d;
                if (windowStatusView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    windowStatusView = windowStatusView3;
                }
                windowStatusView.LIZIZ();
            }
            this.LIZ.c = false;
        }

        @Override // X.InterfaceC547280LRr
        public final void LIZ() {
            WindowStatusView windowStatusView = null;
            if (this.LIZ.T().getBasicItemCount() == 0) {
                WindowStatusView windowStatusView2 = this.LIZ.d;
                if (windowStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    windowStatusView = windowStatusView2;
                }
                windowStatusView.setVisibility(0);
                windowStatusView.setECStatus(2);
            } else {
                WindowStatusView windowStatusView3 = this.LIZ.d;
                if (windowStatusView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    windowStatusView = windowStatusView3;
                }
                windowStatusView.LIZIZ();
            }
            ECWindowInnerFlowListPresenter eCWindowInnerFlowListPresenter = this.LIZ;
            eCWindowInnerFlowListPresenter.c = false;
            eCWindowInnerFlowListPresenter.b = true;
            eCWindowInnerFlowListPresenter.T().LLLLJI(FooterStatus.NO_MORE);
        }

        @Override // X.InterfaceC547280LRr
        public final void LIZIZ(List<? extends AbstractC608220Nmb> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            WindowStatusView windowStatusView = this.LIZ.d;
            if (windowStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                windowStatusView = null;
            }
            windowStatusView.LIZIZ();
            ECWindowInnerFlowListPresenter eCWindowInnerFlowListPresenter = this.LIZ;
            eCWindowInnerFlowListPresenter.c = false;
            C608070NmM c608070NmMT = eCWindowInnerFlowListPresenter.T();
            synchronized (c608070NmMT) {
                int size = ((ArrayList) c608070NmMT.d).size();
                ((ArrayList) c608070NmMT.d).addAll(data);
                if (size == 0) {
                    c608070NmMT.notifyDataSetChanged();
                } else {
                    c608070NmMT.notifyItemRangeInserted(size, data.size());
                }
            }
        }
    };
    public final ASListenerS7S0100000_14 i = new ASListenerS7S0100000_14(this, 22);

    public final C608070NmM T() {
        return (C608070NmM) this.e.getValue();
    }

    public final ECWindowInnerFlowRecyclerView U() {
        return (ECWindowInnerFlowRecyclerView) this.a.getValue();
    }

    public final void V() {
        ((ECWindowInnerFlowViewModel) this.f.getValue()).al1(this.g);
        this.c = true;
        T().LLLLJI(FooterStatus.LOADING);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C608120NmR c608120NmR = this.h;
        if (c608120NmR != null) {
            c608120NmR.LIZ.LIZJ();
        }
        QContext qContext = getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof ECWindowInnerFlowActivity)) {
            fragmentActivityFindFragmentActivity = null;
        }
        ComponentActivity componentActivityActivity = (ECWindowInnerFlowActivity) fragmentActivityFindFragmentActivity;
        if (componentActivityActivity == null) {
            componentActivityActivity = qContext.activity();
        }
        componentActivityActivity.getLifecycle().removeObserver(this);
        super.onUnBind();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) throws Throwable {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (WindowStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ShoppingAsyncInflater shoppingAsyncInflater = ShoppingAsyncInflater.Companion.get(getQContext().context());
        WindowStatusView windowStatusView = this.d;
        FragmentActivity fragmentActivity = null;
        if (windowStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            windowStatusView = null;
        }
        View view$default = IAsyncInflater.DefaultImpls.getView$default(shoppingAsyncInflater, R.layout.__res_0x7f0d0f2c, windowStatusView, false, 4, null);
        ViewGroup.LayoutParams layoutParams = view$default.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        if (((ECWindowInnerFlowViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), ECWindowInnerFlowViewModel.class)).a.LIZJ == 0) {
            i = R.layout.__res_0x7f0d0e6b;
        } else {
            i = R.layout.__res_0x7f0d0e70;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getQContext().context());
        WindowStatusView windowStatusView2 = this.d;
        if (windowStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            windowStatusView2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, windowStatusView2, false);
        WindowStatusView windowStatusView3 = this.d;
        if (windowStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            windowStatusView3 = null;
        }
        windowStatusView3.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, view$default, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view$default, R.id.y8u), new ACListenerS51S0100000_14(this, 35));
        WindowStatusView windowStatusView4 = this.d;
        if (windowStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            windowStatusView4 = null;
        }
        windowStatusView4.setVisibility(0);
        windowStatusView4.setECStatus(0);
        U().setLayoutManager(new LinearLayoutManager(getQContext().context()));
        U().setAdapter(T());
        final int iLIZIZ = C357840Dtj.LIZIZ(12);
        U().addItemDecoration(new RecyclerView.ItemDecoration(iLIZIZ, iLIZIZ, iLIZIZ) { // from class: X.05UT
            public final int a;
            public final int b = 0;
            public final int c;
            public final int d;

            {
                this.a = iLIZIZ;
                this.c = iLIZIZ;
                this.d = iLIZIZ;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.top = this.b;
                outRect.left = this.a;
                outRect.right = this.c;
                outRect.bottom = this.d;
            }
        });
        C611360Nrf c611360Nrf = new C611360Nrf();
        ECWindowInnerFlowRecyclerView eCWindowInnerFlowRecyclerViewU = U();
        Intrinsics.checkNotNullExpressionValue(eCWindowInnerFlowRecyclerViewU, "<get-recyclerView>(...)");
        C608120NmR c608120NmR = new C608120NmR(c611360Nrf, new C597000NMx(eCWindowInnerFlowRecyclerViewU), null, WindowPlayControlStrategy.ORDER_FIRST);
        ECWindowInnerFlowRecyclerView eCWindowInnerFlowRecyclerViewU2 = U();
        Intrinsics.checkNotNullExpressionValue(eCWindowInnerFlowRecyclerViewU2, "<get-recyclerView>(...)");
        c608120NmR.LJ = eCWindowInnerFlowRecyclerViewU2;
        eCWindowInnerFlowRecyclerViewU2.addOnScrollListener(c608120NmR.LJII);
        this.h = c608120NmR;
        U().addOnScrollListener(this.i);
        V();
        QContext qContext = getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (fragmentActivityFindFragmentActivity instanceof ECWindowInnerFlowActivity) {
            fragmentActivity = fragmentActivityFindFragmentActivity;
        }
        ComponentActivity componentActivityActivity = (ECWindowInnerFlowActivity) fragmentActivity;
        if (componentActivityActivity == null) {
            componentActivityActivity = qContext.activity();
        }
        componentActivityActivity.getLifecycle().addObserver(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        C608120NmR c608120NmR;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277770Ans.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && (c608120NmR = this.h) != null) {
                c608120NmR.LIZ.LIZLLL();
                return;
            }
            return;
        }
        C608120NmR c608120NmR2 = this.h;
        if (c608120NmR2 == null) {
            return;
        }
        c608120NmR2.LIZ.LIZIZ();
    }
}
