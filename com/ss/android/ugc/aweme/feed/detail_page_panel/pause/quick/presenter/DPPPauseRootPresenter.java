package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.presenter;

import X.C03MO;
import X.C1225190hsY;
import X.C857370XdU;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.DPPC2FeedBuildModule;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class DPPPauseRootPresenter extends C1225190hsY {
    public boolean s;

    public final void LJJJLL() {
        if (this.s) {
            return;
        }
        this.s = true;
        DetailPagePanelParams detailPagePanelParams = this.q;
        if (detailPagePanelParams == null) {
            return;
        }
        LJJJZ(detailPagePanelParams);
        getQContext().getUiManager().setVisibility(DPPC2FeedBuildModule.class, 0);
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData2;
        super.LJJJJJL(qModel);
        if (C857370XdU.LIZLLL()) {
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ.u) != null) {
                qArchLiveData2.observe(getQContext().lifecycleOwner(), new C03MO(new ALambdaS910S0100000_26(this, 135)));
            }
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ2.w) != null) {
                qArchLiveData.observe(getQContext().lifecycleOwner(), new C03MO(new ALambdaS910S0100000_26(this, 136)));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJZ(com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams r9) {
        /*
            X.0cfr r0 = r9.feedItemFragment
            X.0hzY r1 = X.C1229410hzM.LIZLLL(r0)
            java.lang.String r3 = r9.d
            int r2 = r3.hashCode()
            r0 = -1262770898(0xffffffffb4bba52e, float:-3.4951648E-7)
            if (r2 == r0) goto Le3
            r0 = 839717743(0x320d136f, float:8.211699E-9)
            if (r2 == r0) goto Ld7
            r0 = 1213031916(0x484d65ec, float:210327.69)
            if (r2 != r0) goto Lef
            java.lang.String r0 = "click_recommend_button"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lef
            java.lang.String r6 = "pause_btn"
        L25:
            if (r1 == 0) goto L4b
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow> r0 = r1.l
            if (r0 == 0) goto L4b
            java.lang.Object r3 = r0.getValue()
            com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow r3 = (com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow) r3
            if (r3 == 0) goto L4b
            java.lang.String r2 = r3.M
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.getAweme()
            java.lang.String r0 = r0.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L4b
            java.lang.String r0 = r9.q
            boolean r0 = X.C1229330hzE.LIZ(r3, r0)
            if (r0 == 0) goto L67
        L4b:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r9.getAweme()
            java.lang.String r0 = "getAweme(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r3 = r9.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r4 = 0
            r5 = 0
            java.lang.String r7 = r9.q
            r8 = 8
            com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow r3 = X.C1229970i0G.LIZ(r2, r3, r4, r5, r6, r7, r8)
        L67:
            if (r1 == 0) goto L70
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow> r0 = r1.l
            if (r0 == 0) goto L70
            r0.setValue(r3)
        L70:
            X.0hzY r2 = r9.LLIIIZ()
            if (r2 == 0) goto L90
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r0 = r2.a
            r0.setValue(r9)
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r2.g
            java.lang.String r0 = r9.c
            r1.setValue(r0)
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r2.h
            java.lang.String r0 = r9.getEventType()
            r1.setValue(r0)
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow> r0 = r2.l
            r0.setValue(r3)
        L90:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.String r0 = "panel_refresh"
            r4.put(r0, r1)
            java.lang.String r1 = "is_from_preload"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r4.put(r1, r0)
            java.util.List r0 = r3.nl1()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lf3
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel<T, K>$a r0 = r3.f10126t
            com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel<T, K extends X.0Lhw<T>> r0 = com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel.this
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.c
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto Lc9
            r3.qU(r4)
        Lc9:
            com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel r0 = r9.LLIIJI()
            if (r0 == 0) goto Ld6
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<java.lang.Boolean> r0 = r0.n
            if (r0 == 0) goto Ld6
            r0.setValue(r1)
        Ld6:
            return
        Ld7:
            java.lang.String r0 = "video_play_pause"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lef
            java.lang.String r6 = "bottom_panel"
            goto L25
        Le3:
            java.lang.String r0 = "related_content_click"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lef
            java.lang.String r6 = "pause_mode"
            goto L25
        Lef:
            java.lang.String r6 = "title"
            goto L25
        Lf3:
            r1 = 1
            java.lang.String r0 = "flow already has data, do nothing"
            X.C1070760drT.LIZIZ(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.presenter.DPPPauseRootPresenter.LJJJZ(com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams):void");
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        DetailPagePanelParams detailPagePanelParams;
        super.mustBind(qModel, qUIManager);
        if (C857370XdU.LIZLLL() || (detailPagePanelParams = this.q) == null) {
            return;
        }
        LJJJZ(detailPagePanelParams);
    }
}
