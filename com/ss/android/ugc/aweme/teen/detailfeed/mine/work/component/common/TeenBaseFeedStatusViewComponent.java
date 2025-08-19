package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import X.AbstractC2139608Jr;
import X.C1304650jwi;
import X.C1306160jz9;
import X.InterfaceC1658006Ul;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenBaseFeedStatusViewComponent extends TeenBaseFragmentComponent {
    public final Lazy b = TeenBaseFragmentComponent.LLIFFJFJJ(this, C1306160jz9.class);
    public final Lazy c = LLII(C1304650jwi.class);
    public final Lazy d = UiExtKt.LJJI(new ALambdaS844S0100000_13(this, 700));
    public final Lazy e = UiExtKt.LJJI(new ALambdaS844S0100000_13(this, 699));
    public final Lazy f = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 758));
    public final Lazy g = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 759));

    public final LoadMoreFrameLayout LLIIZ() {
        return (LoadMoreFrameLayout) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        C1304650jwi c1304650jwi = (C1304650jwi) this.c.getValue();
        if (c1304650jwi != null) {
            LLIILZL(c1304650jwi.d, new TeenBaseFeedStatusViewComponent$initViewModel$1(this));
            LLIILZL(c1304650jwi.d, new TeenBaseFeedStatusViewComponent$initViewModel$2(this));
            LLIILZL(c1304650jwi.e, new TeenBaseFeedStatusViewComponent$initViewModel$3(this));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        LoadMoreFrameLayout loadMoreFrameLayoutLLIIZ;
        DmtDefaultView dmtDefaultView;
        DmtDefaultView dmtDefaultView2;
        View viewInflate;
        super.onViewCreated(view, bundle);
        DmtStatusView dmtStatusView = (DmtStatusView) this.d.getValue();
        String str = null;
        if (dmtStatusView != null) {
            Context context = getContext();
            if (context == null) {
                dmtDefaultView = null;
            } else {
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
                builder.desc(R.string.__res_0x7f1150e1);
                DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                dmtDefaultView = new DmtDefaultView(context, null);
                dmtDefaultView.setStatus(dmtDefaultStatusBuild);
            }
            Context context2 = getContext();
            if (context2 == null) {
                dmtDefaultView2 = null;
            } else {
                DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context2);
                builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
                builder2.title(R.string.__res_0x7f11b48d);
                builder2.desc(R.string.__res_0x7f11b489);
                builder2.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4124));
                DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
                Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild2, "build(...)");
                dmtDefaultView2 = new DmtDefaultView(context2, null);
                dmtDefaultView2.setStatus(dmtDefaultStatusBuild2);
            }
            Context context3 = getContext();
            if (context3 == null) {
                viewInflate = null;
            } else {
                viewInflate = LayoutInflater.from(context3).inflate(R.layout.__res_0x7f0d361e, (ViewGroup) null);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z68);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f11b77c));
            }
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder.setEmptyView(dmtDefaultView);
            builderCreateDefaultBuilder.setErrorView(dmtDefaultView2);
            builderCreateDefaultBuilder.LJFF(viewInflate);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.onColorModeChange(1);
            dmtStatusView.setUseScreenHeight((int) UIUtils.dip2Px(dmtStatusView.getContext(), 52.0f));
            dmtStatusView.setForceDarkTheme(Boolean.TRUE);
            dmtStatusView.showOnRefresh(false);
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) this.e.getValue();
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setCanTouch(false);
        }
        if (Intrinsics.areEqual(((C1306160jz9) this.b.getValue()).LIZIZ(), Boolean.FALSE) && (loadMoreFrameLayoutLLIIZ = LLIIZ()) != null) {
            loadMoreFrameLayoutLLIIZ.setEnableLoadMore(false);
        }
        LoadMoreFrameLayout loadMoreFrameLayoutLLIIZ2 = LLIIZ();
        if (loadMoreFrameLayoutLLIIZ2 != null) {
            loadMoreFrameLayoutLLIIZ2.setLoadMoreListener(new InterfaceC1658006Ul() { // from class: X.0jx3
                @Override // X.InterfaceC1658006Ul
                public final void onLoadMore() {
                    MutableLiveData<Boolean> mutableLiveData;
                    C1304650jwi c1304650jwi = (C1304650jwi) this.LIZ.c.getValue();
                    if (c1304650jwi != null && (mutableLiveData = c1304650jwi.i) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                }
            });
        }
        String strLIZLLL = ((C1306160jz9) this.b.getValue()).LIZLLL();
        if (StringUtilsKt.isNonNullOrEmpty(strLIZLLL)) {
            str = strLIZLLL;
        }
        LoadMoreFrameLayout loadMoreFrameLayoutLLIIZ3 = LLIIZ();
        if (loadMoreFrameLayoutLLIIZ3 != null) {
            loadMoreFrameLayoutLLIIZ3.setLoadMoreEmptyText(str);
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = (FeedSwipeRefreshLayout) this.e.getValue();
        if (feedSwipeRefreshLayout2 != null) {
            feedSwipeRefreshLayout2.setViewPager((AbstractC2139608Jr) this.g.getValue());
        }
        LoadMoreFrameLayout loadMoreFrameLayoutLLIIZ4 = LLIIZ();
        if (loadMoreFrameLayoutLLIIZ4 != null) {
            loadMoreFrameLayoutLLIIZ4.LIZJ();
        }
        LoadMoreFrameLayout loadMoreFrameLayoutLLIIZ5 = LLIIZ();
        if (loadMoreFrameLayoutLLIIZ5 != null) {
            VerticalViewPager verticalViewPager = (VerticalViewPager) this.g.getValue();
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) this.e.getValue();
            loadMoreFrameLayoutLLIIZ5.b = verticalViewPager;
            loadMoreFrameLayoutLLIIZ5.c = doubleBallSwipeRefreshLayout;
        }
    }
}
