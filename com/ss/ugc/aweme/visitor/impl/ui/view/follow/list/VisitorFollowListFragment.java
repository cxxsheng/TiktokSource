package com.ss.ugc.aweme.visitor.impl.ui.view.follow.list;

import X.C1017930cUG;
import X.C1034260cub;
import X.C2283908qQ;
import X.InterfaceC1017920cUF;
import Y.ACListenerS42S0100000_4;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.ugc.aweme.visitor.impl.ui.presenter.VisitorProfileFollowListViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VisitorFollowListFragment extends AmeBaseFragment implements InterfaceC1017920cUF {
    public DuxTextView c;
    public LinearLayout d;
    public RecyclerView e;
    public DmtStatusView f;
    public DmtStatusView.Builder g;
    public C1034260cub h;
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 1017));
    public boolean k;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/ugc/aweme/visitor/impl/ui/view/follow/list/VisitorFollowListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisitorFollowListFragment";
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final VisitorProfileFollowListViewModel uV() {
        return (VisitorProfileFollowListViewModel) this.j.getValue();
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        if (this.k) {
            C1034260cub c1034260cub = this.h;
            if (c1034260cub != null) {
                c1034260cub.showLoadMoreLoading();
            }
            C1034260cub c1034260cub2 = this.h;
            if (c1034260cub2 != null) {
                c1034260cub2.setShowFooter(true);
            }
            uV().loadMore();
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.k = z;
        if (!z) {
            C1034260cub c1034260cub = this.h;
            if (c1034260cub != null) {
                c1034260cub.o = null;
                c1034260cub.setShowFooter(true);
            }
            C1034260cub c1034260cub2 = this.h;
            if (c1034260cub2 != null) {
                c1034260cub2.LLLLLLLLLL();
                return;
            }
            return;
        }
        C1034260cub c1034260cub3 = this.h;
        if (c1034260cub3 == null) {
            return;
        }
        c1034260cub3.o = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFollowEvent(X.C1328290kYq r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r6.LIZIZ()
            if (r0 == 0) goto L4b
            X.0cub r0 = r5.h
            if (r0 == 0) goto L12
            r0.onFollowEvent(r6)
        L12:
            com.ss.ugc.aweme.visitor.impl.ui.presenter.VisitorProfileFollowListViewModel r0 = r5.uV()
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.e
            java.lang.Object r4 = r0.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r6.LIZ
            r0 = 3
            r1 = 0
            r2 = 0
            if (r3 == r0) goto L4c
            r0 = 4
            if (r3 != r0) goto L38
            if (r4 == 0) goto L5d
            int r0 = r4.intValue()
            int r0 = r0 + (-1)
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L38:
            com.ss.ugc.aweme.visitor.impl.ui.presenter.VisitorProfileFollowListViewModel r0 = r5.uV()
            if (r4 == 0) goto L42
            int r2 = r4.intValue()
        L42:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r0.e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.setValue(r0)
        L4b:
            return
        L4c:
            if (r4 == 0) goto L5d
            int r0 = r4.intValue()
            int r0 = r0 + 1
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            goto L38
        L5d:
            r4 = r1
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.aweme.visitor.impl.ui.view.follow.list.VisitorFollowListFragment.onFollowEvent(X.0kYq):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        LinearLayout linearLayout;
        DuxTextView duxTextView;
        DmtStatusView dmtStatusView;
        DuxButtonTitleBar duxButtonTitleBar;
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        View view2 = getView();
        RecyclerView recyclerView = null;
        if (view2 != null && (duxButtonTitleBar = (DuxButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.title_bar)) != null) {
            duxButtonTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.0kYp
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view3) {
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view3) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                    }
                }
            });
        }
        View view3 = getView();
        if (view3 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.jct);
        } else {
            linearLayout = null;
        }
        this.d = linearLayout;
        View view4 = getView();
        if (view4 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.je__res_0x7f0a40a2);
        } else {
            duxTextView = null;
        }
        this.c = duxTextView;
        if (getContext() != null) {
            View view5 = getView();
            if (view5 != null) {
                dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.jc0);
            } else {
                dmtStatusView = null;
            }
            this.f = dmtStatusView;
            DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
            this.g = builder;
            builder.useDefaultLoadingView();
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d44dd, (ViewGroup) null);
            ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jcx)).setImageResource(R.drawable.__res_0x7f087483);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jcz)).setText(getString(R.string.__res_0x7f1131de));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jcw)).setText(getString(R.string.__res_0x7f1131dd));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jcy).setVisibility(8);
            DmtStatusView.Builder builder2 = this.g;
            if (builder2 != null) {
                builder2.setEmptyView(viewInflate);
            }
            View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d44dd, (ViewGroup) null);
            ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.jcx)).setImageResource(R.drawable.__res_0x7f087484);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.jcz)).setText(getString(R.string.__res_0x7f1131e1));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.jcw)).setText(getString(R.string.__res_0x7f1131e0));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.jcy);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(this, 597));
            DmtStatusView.Builder builder3 = this.g;
            if (builder3 != null) {
                builder3.setErrorView(viewInflate2);
            }
            DmtStatusView dmtStatusView2 = this.f;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(this.g);
            }
        }
        View view6 = getView();
        if (view6 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.jcv);
        }
        this.e = recyclerView;
        this.h = new C1034260cub();
        uV().c.observe(getViewLifecycleOwner(), new C2283908qQ(new ALambdaS912S0100000_28(this, 634)));
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getActivity());
            wrapLinearLayoutManager.setOrientation(1);
            recyclerView2.setLayoutManager(wrapLinearLayoutManager);
            recyclerView2.setAdapter(this.h);
            recyclerView2.setOnFlingListener(new C1017930cUG(this.e, this));
        }
        uV().f.observe(getViewLifecycleOwner(), new C2283908qQ(new ALambdaS888S0100000_4(this, 811)));
        uV().g.observe(getViewLifecycleOwner(), new C2283908qQ(new ALambdaS912S0100000_28(this, 635)));
        uV().d.observe(getViewLifecycleOwner(), new C2283908qQ(new ALambdaS912S0100000_28(this, 636)));
        uV().e.observe(getViewLifecycleOwner(), new C2283908qQ(new ALambdaS912S0100000_28(this, 637)));
        uV().h.observe(getViewLifecycleOwner(), new C2283908qQ(new ALambdaS912S0100000_28(this, 638)));
        DmtStatusView dmtStatusView3 = this.f;
        if (dmtStatusView3 != null) {
            dmtStatusView3.showLoading();
        }
        uV().refresh();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d44dc, viewGroup, false);
    }
}
