package com.ss.android.ugc.aweme.mix.refactor.dialog;

import X.C0NQ6;
import X.C1229490hzU;
import X.C1699990uEM;
import X.InterfaceC1512505pI;
import X.InterfaceC1700010uEO;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.playlet.service.IPlayletPocketService;
import com.ss.android.ugc.aweme.playlet.service.PlayletPocketService;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class BaseListFragment extends Fragment implements InterfaceC1700010uEO, InterfaceC1512505pI, SceneInterface {
    public final Lazy c = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 569));
    public final Lazy d = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 567));
    public final Lazy e = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 566));
    public final Lazy f = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 568));

    public void AV() {
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/refactor/dialog/BaseListFragment";
    }

    public String getSceneSimpleName() {
        return "BaseListFragment";
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
    }

    public void refresh() {
    }

    public boolean uV() {
        return true;
    }

    public boolean vV() {
        return true;
    }

    public boolean wV() {
        return true;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return vV();
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.e.getValue();
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.f.getValue();
    }

    public final SmartRefreshLayout zV() {
        return (SmartRefreshLayout) this.d.getValue();
    }

    public void initRecyclerView() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
            recyclerView.setNestedScrollingEnabled(true);
            recyclerView.addItemDecoration(new C0NQ6(0));
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext(), 1));
        }
        RecyclerView recyclerView2 = getRecyclerView();
        if (recyclerView2 != null) {
            C1699990uEM.LIZ(recyclerView2, this);
        }
    }

    public void initRefreshLayout() {
        IPlayletPocketService iPlayletPocketServiceLIZJ;
        final SmartRefreshLayout smartRefreshLayoutZV = zV();
        if (smartRefreshLayoutZV != null) {
            smartRefreshLayoutZV.setEnabled(true);
            smartRefreshLayoutZV.setNestedScrollingEnabled(false);
            smartRefreshLayoutZV.LJIL(0.0f);
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletPocketService.class, false);
            if (serviceFromMap != null) {
                iPlayletPocketServiceLIZJ = (IPlayletPocketService) serviceFromMap;
            } else {
                iPlayletPocketServiceLIZJ = PlayletPocketService.LIZJ();
            }
            C1229490hzU c1229490hzULIZ = iPlayletPocketServiceLIZJ.LIZ(smartRefreshLayoutZV.getContext());
            if (c1229490hzULIZ != null) {
                smartRefreshLayoutZV.LIZ(c1229490hzULIZ);
            }
            smartRefreshLayoutZV.H0 = new OnRefreshListener() { // from class: X.0uE8
                @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                public final void onRefresh(RefreshLayout it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (!NetworkUtils.isNetworkAvailable(smartRefreshLayoutZV.getContext())) {
                        DuxToast.showText(smartRefreshLayoutZV.getContext(), R.string.network_unavailable);
                        SmartRefreshLayout smartRefreshLayoutZV2 = this.zV();
                        if (smartRefreshLayoutZV2 != null) {
                            smartRefreshLayoutZV2.finishRefresh();
                            return;
                        }
                        return;
                    }
                    this.AV();
                }
            };
        }
    }

    @Override // X.InterfaceC1700010uEO
    public void LLZL(int i) {
        if (i == 1) {
            if (uV()) {
                AV();
            }
        } else {
            if (i != 2) {
                return;
            }
            loadMore();
        }
    }

    public final DmtTextView xV(int i) {
        int i2;
        Resources resources;
        DmtTextView dmtTextView = new DmtTextView(getContext());
        if (wV()) {
            i2 = R.color.__res_0x7f060095;
        } else {
            i2 = R.color.TextPrimary;
        }
        Context context = getContext();
        if (context != null && (resources = context.getResources()) != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
        }
        dmtTextView.setTextSize(15.0f);
        dmtTextView.setText(i);
        dmtTextView.setGravity(17);
        return dmtTextView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        builderCreateDefaultBuilder.setEmptyView(xV(R.string.__res_0x7f112420));
        DmtTextView dmtTextViewXV = xV(R.string.__res_0x7f115413);
        builderCreateDefaultBuilder.setErrorView(dmtTextViewXV);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewXV, new ACListenerS40S0100000_2(this, 3175));
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.setBuilder(builderCreateDefaultBuilder);
        }
        initRefreshLayout();
        initRecyclerView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a0a, viewGroup, false);
    }
}
