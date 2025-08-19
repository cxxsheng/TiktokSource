package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.c2feed;

import X.C03K1;
import X.C1B63;
import X.C1B8J;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class DPPPauseC2FeedUIComponent extends C1B8J {
    public final DetailPagePanelParams b;

    public DPPPauseC2FeedUIComponent(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b = params;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        QArchLiveData<Integer> qArchLiveData;
        RecyclerView recyclerView;
        DetailPagePausePanelLayout detailPagePausePanelLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        View view2 = this.b.a.getView();
        RecyclerView recyclerView2 = null;
        if ((view2 instanceof DetailPagePausePanelLayout) && (detailPagePausePanelLayout = (DetailPagePausePanelLayout) view2) != null) {
            C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null) {
                recyclerView2 = c1b63.getRecyclerView();
            }
            detailPagePausePanelLayout.setRecycleView(recyclerView2);
        }
        SmartRefreshLayout smartRefreshLayout = LJIILIIL().getViewContext().LIZIZ;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.F = true;
            smartRefreshLayout.W = true;
        }
        SmartRefreshLayout smartRefreshLayout2 = LJIILIIL().getViewContext().LIZIZ;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.G = true;
        }
        C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
        if (c1b632 != null && (recyclerView = c1b632.getRecyclerView()) != null) {
            recyclerView.setNestedScrollingEnabled(true);
        }
        DetailPagePanelViewModel detailPagePanelViewModelLLIIJI = this.b.LLIIJI();
        if (detailPagePanelViewModelLLIIJI != null && (qArchLiveData = detailPagePanelViewModelLLIIJI.r) != null) {
            qArchLiveData.observe(LJIILIIL().getFragment(), new C03K1(new ALambdaS910S0100000_26(this, 128)));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cwu);
        if ((TiktokSkinHelper.isNightMode() || this.b.LLIIIL()) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FrameLayout)) {
            View view3 = new View(view.getContext());
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF262626"), 0});
            gradientDrawable.setShape(0);
            view3.setBackground(gradientDrawable);
            ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).addView(view3, 0, new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
    }
}
