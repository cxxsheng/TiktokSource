package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed;

import X.C0ME3;
import X.C1229560hzb;
import X.C1B63;
import X.C1B8J;
import X.C513930Jyu;
import Y.ASListenerS16S0100000_26;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedNewShowMobExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechMiscHelper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes20.dex */
public final class DPPC2FeedUIComponent extends C1B8J {
    public final DetailPagePanelParams b;

    public DPPC2FeedUIComponent(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b = params;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        DetailPagePanelFlow detailPagePanelFlow;
        C1B63 c1b63;
        RecyclerView recyclerView;
        QArchLiveData<Pair<Boolean, View>> qArchLiveData;
        QArchLiveData<Integer> qArchLiveData2;
        RecyclerView recyclerView2;
        DetailPagePanelLayout detailPagePanelLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cwr);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            VisualSpeechMiscHelper.updateMarginLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS910S0100000_26(this, 144));
        }
        View view2 = this.b.a.getView();
        RecyclerView recyclerView3 = null;
        if ((view2 instanceof DetailPagePanelLayout) && (detailPagePanelLayout = (DetailPagePanelLayout) view2) != null) {
            C1B63 c1b632 = LJIILIIL().getViewContext().LIZ;
            if (c1b632 != null) {
                recyclerView3 = c1b632.getRecyclerView();
            }
            detailPagePanelLayout.setRecyclerView(recyclerView3);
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
        C1B63 c1b633 = LJIILIIL().getViewContext().LIZ;
        if (c1b633 != null && (recyclerView2 = c1b633.getRecyclerView()) != null) {
            recyclerView2.setNestedScrollingEnabled(true);
        }
        DetailPagePanelViewModel detailPagePanelViewModelLLIIJI = this.b.LLIIJI();
        if (detailPagePanelViewModelLLIIJI != null && (qArchLiveData2 = detailPagePanelViewModelLLIIJI.r) != null) {
            qArchLiveData2.observe(LJIILIIL().getFragment(), new C513930Jyu(new ALambdaS910S0100000_26(this, 145)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLLIIJI2 = this.b.LLIIJI();
        if (detailPagePanelViewModelLLIIJI2 != null && (qArchLiveData = detailPagePanelViewModelLLIIJI2.p) != null) {
            qArchLiveData.observe(LJIILIIL().getFragment(), new C513930Jyu(new ALambdaS910S0100000_26(this, 146)), true);
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1229560hzb.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        if (DPPC2FeedNewShowMobExp.LIZ() && (c1b63 = LJIILIIL().getViewContext().LIZ) != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(new ASListenerS16S0100000_26(this, 3));
        }
        DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
        if (DppAIPanelExp.LJFF(this.b.getEventType())) {
            C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = LJIILIIL().getArguments().LJFF;
            if ((c2FeedAbsFlow instanceof DetailPagePanelFlow) && (detailPagePanelFlow = (DetailPagePanelFlow) c2FeedAbsFlow) != null) {
                detailPagePanelFlow.R.observe(LJIILIIL().getFragment(), new C513930Jyu(new ALambdaS910S0100000_26(this, 148)));
            }
        }
    }
}
