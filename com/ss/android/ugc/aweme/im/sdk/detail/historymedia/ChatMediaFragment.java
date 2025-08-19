package com.ss.android.ugc.aweme.im.sdk.detail.historymedia;

import X.AbstractC1731930v3s;
import X.C0BIJ;
import X.C1019740cXB;
import X.C1731760v3b;
import X.C1847060y3Z;
import X.InterfaceC1017920cUF;
import X.InterfaceC1512505pI;
import X.InterfaceC398260Fcj;
import X.RunnableC1731840v3j;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel.BaseHistoryMediaViewModel;
import com.ss.android.ugc.aweme.im.sdk.widget.WrapGridLayoutManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ChatMediaFragment extends AbstractC1731930v3s implements InterfaceC1512505pI, InterfaceC1017920cUF, InterfaceC398260Fcj {
    public static final /* synthetic */ int k = 0;
    public RecyclerView e;
    public boolean j;
    public final /* synthetic */ C1847060y3Z c = new C1847060y3Z(0);
    public Map<Integer, View> d = new LinkedHashMap();
    public final boolean f = true;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 900));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 899));

    @Override // X.InterfaceC1324000kRv
    public final /* bridge */ /* synthetic */ View LJJI() {
        return null;
    }

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i) {
        return this.c.getDp(i);
    }

    @Override // X.AbstractC1731930v3s, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/detail/historymedia/ChatMediaFragment";
    }

    @Override // X.AbstractC1731930v3s, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChatMediaFragment";
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return xV().p;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        IMLog iMLog = IMLog.LIZ;
        loadMore();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public final C1731760v3b wV() {
        return (C1731760v3b) this.h.getValue();
    }

    public final BaseHistoryMediaViewModel xV() {
        return (BaseHistoryMediaViewModel) this.g.getValue();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        if (wV().a != 0) {
            IMLog iMLog = IMLog.LIZ;
            BaseHistoryMediaViewModel baseHistoryMediaViewModelXV = xV();
            if (baseHistoryMediaViewModelXV != null) {
                baseHistoryMediaViewModelXV.fl1();
                return;
            }
            return;
        }
        IMLog iMLog2 = IMLog.LIZ;
    }

    @Override // androidx.fragment.app.Fragment
    public final LayoutInflater onGetLayoutInflater(Bundle bundle) {
        Object objLIZ = this.c.LIZ(new ALambdaS559S0200000_34(this, bundle, 81));
        Intrinsics.checkNotNullExpressionValue(objLIZ, "hookLayoutInflater(...)");
        return (LayoutInflater) objLIZ;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        RecyclerView recyclerView;
        super.setUserVisibleHint(z);
        IMLog.LIZ(String.valueOf(z));
        if (z && !this.j && getUserVisibleHint() && (recyclerView = this.e) != null) {
            this.j = true;
            TimonTransmit.android_view_View_post(recyclerView, new RunnableC1731840v3j(this));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        View viewVV;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        this.e = recyclerView2;
        if (recyclerView2 != null) {
            final Context context = recyclerView2.getContext();
            recyclerView2.setLayoutManager(new WrapGridLayoutManager(context) { // from class: com.ss.android.ugc.aweme.im.sdk.detail.historymedia.ChatMediaFragment$initView$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return this.b.f;
                }
            });
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0hp9
                public static final int a = UnitUtils.dp2px(1.5d);

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    if (childAdapterPosition < 0) {
                        return;
                    }
                    if (childAdapterPosition < 3) {
                        outRect.top = UExKt.LIZIZ(1);
                    }
                    if ((childAdapterPosition + 1) % 3 != 0) {
                        outRect.right = a;
                    }
                    outRect.bottom = a;
                }
            });
            recyclerView2.setAdapter(wV());
            recyclerView2.addOnScrollListener(new C1019740cXB(recyclerView2, this, 3));
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        FragmentActivity activity = getActivity();
        View viewVV2 = null;
        if (activity != null) {
            viewVV = vV(R.string.__res_0x7f115413, activity, true);
            if (viewVV != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewVV, new ACListenerS43S0100000_6(this, 506));
            }
        } else {
            viewVV = null;
        }
        builderCreateDefaultBuilder.setErrorView(viewVV);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            viewVV2 = vV(R.string.__res_0x7f114274, activity2, false);
        }
        builderCreateDefaultBuilder.setEmptyView(viewVV2);
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        if (dmtStatusView != null) {
            dmtStatusView.reset();
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        if (xV() != null) {
            BaseHistoryMediaViewModel baseHistoryMediaViewModelXV = xV();
            Intrinsics.checkNotNull(baseHistoryMediaViewModelXV);
            baseHistoryMediaViewModelXV.d.observe(this, new C0BIJ(new ALambdaS918S0100000_34(this, 838)));
            BaseHistoryMediaViewModel baseHistoryMediaViewModelXV2 = xV();
            Intrinsics.checkNotNull(baseHistoryMediaViewModelXV2);
            baseHistoryMediaViewModelXV2.h.observe(this, new C0BIJ(new ALambdaS918S0100000_34(this, 839)));
            BaseHistoryMediaViewModel baseHistoryMediaViewModelXV3 = xV();
            Intrinsics.checkNotNull(baseHistoryMediaViewModelXV3);
            baseHistoryMediaViewModelXV3.f.observe(this, new C0BIJ(new ALambdaS918S0100000_34(this, 840)));
            BaseHistoryMediaViewModel baseHistoryMediaViewModelXV4 = xV();
            Intrinsics.checkNotNull(baseHistoryMediaViewModelXV4);
            baseHistoryMediaViewModelXV4.g.observe(this, new C0BIJ(new ALambdaS918S0100000_34(this, 841)));
        }
        if (!this.j && getUserVisibleHint() && (recyclerView = this.e) != null) {
            this.j = true;
            TimonTransmit.android_view_View_post(recyclerView, new RunnableC1731840v3j(this));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1aaa, viewGroup, false);
    }

    public final View vV(int i, Context context, boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d1b3b, null, false);
        if (z) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title)).setText(i);
        } else {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title)).setText("暂无内容");
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
