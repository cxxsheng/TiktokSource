package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter;

import X.C1178404cV;
import X.C1225190hsY;
import X.InterfaceC1225400hst;
import android.util.TypedValue;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedFixedPanelAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.DetailPagePanelLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.HashSet;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class DPPStickBarPresenter extends C1225190hsY {
    public DetailPagePanelLayout s;

    /* renamed from: t, reason: collision with root package name */
    public View f9860t;
    public View u;
    public NestedScrollView v;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [androidx.core.widget.NestedScrollView] */
    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        Fragment fragmentLJJJJLL;
        DetailPagePanelLayout detailPagePanelLayout;
        Integer enableAutoExpand;
        QArchLiveData<Pair<Float, Float>> qArchLiveData;
        super.LJJJJJL(qModel);
        DetailPagePanelParams detailPagePanelParams = this.q;
        if (detailPagePanelParams == null || (fragmentLJJJJLL = LJJJJLL()) == null || (detailPagePanelLayout = (DetailPagePanelLayout) LJJJJLI(R.id.fz9)) == null) {
            return;
        }
        this.s = detailPagePanelLayout;
        View viewLJJJJLI = LJJJJLI(R.id.y5y);
        if (viewLJJJJLI == null) {
            return;
        }
        this.f9860t = viewLJJJJLI;
        View viewLJJJJLI2 = LJJJJLI(R.id.ggp);
        if (viewLJJJJLI2 == null) {
            return;
        }
        this.u = viewLJJJJLI2;
        NestedScrollView nestedScrollView = (NestedScrollView) LJJJJLI(R.id.f0a);
        if (nestedScrollView == null) {
            return;
        }
        this.v = nestedScrollView;
        View view = this.f9860t;
        DetailPagePanelLayout detailPagePanelLayout2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickyBar");
            view = null;
        }
        view.setZ(10.0f);
        if (DetailPagePanelC2FeedFixedPanelAB.LIZ()) {
            ?? r0 = this.v;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            } else {
                detailPagePanelLayout2 = r0;
            }
            detailPagePanelLayout2.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0hsb
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view2, int i, int i2, int i3, int i4) {
                    QArchLiveData<Boolean> qArchLiveData2;
                    QArchLiveData<Boolean> qArchLiveData3;
                    View view3 = this.LIZ.u;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("headerInfoContainer");
                        view3 = null;
                    }
                    if (i2 > view3.getHeight()) {
                        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = this.LIZ.LJJJJZ();
                        if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData3 = detailPagePanelViewModelLJJJJZ.x) != null) {
                            qArchLiveData3.setValue(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = this.LIZ.LJJJJZ();
                    if (detailPagePanelViewModelLJJJJZ2 == null || (qArchLiveData2 = detailPagePanelViewModelLJJJJZ2.x) == null) {
                        return;
                    }
                    qArchLiveData2.setValue(Boolean.FALSE);
                }
            });
            return;
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.i) != null) {
            qArchLiveData.observe(fragmentLJJJJLL, new C1178404cV(new ALambdaS499S0200000_26(detailPagePanelParams, this, 27)));
        }
        DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
        if (!DppAIPanelExp.LJFF(detailPagePanelParams.getEventType()) || (enableAutoExpand = DppAIPanelExp.LJ().getEnableAutoExpand()) == null || enableAutoExpand.intValue() != 1) {
            return;
        }
        DetailPagePanelLayout detailPagePanelLayout3 = this.s;
        if (detailPagePanelLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dppLayout");
        } else {
            detailPagePanelLayout2 = detailPagePanelLayout3;
        }
        InterfaceC1225400hst interfaceC1225400hst = new InterfaceC1225400hst() { // from class: X.0hsc
            @Override // X.InterfaceC1225400hst
            public final void onScrollStop() {
                float collapsedOffset;
                DetailPagePanelLayout detailPagePanelLayout4 = this.LIZ.s;
                if (detailPagePanelLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dppLayout");
                    detailPagePanelLayout4 = null;
                }
                View panelContainer = detailPagePanelLayout4.getPanelContainer();
                if (panelContainer != null) {
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + ScreenUtils.getStatusBarHeight();
                    int i = C1227770hwi.LIZIZ(detailPagePanelLayout4.getRecyclerViewContainer(), detailPagePanelLayout4.getPanelContainer())[1];
                    int top = panelContainer.getTop() + i;
                    float collapsedOffset2 = detailPagePanelLayout4.getCollapsedOffset() / 2;
                    if (panelContainer.getTop() <= collapsedOffset2 && top > iRoundToInt) {
                        collapsedOffset = iRoundToInt - i;
                    } else if (panelContainer.getTop() <= collapsedOffset2 || panelContainer.getTop() >= detailPagePanelLayout4.getCollapsedOffset()) {
                        return;
                    } else {
                        collapsedOffset = detailPagePanelLayout4.getCollapsedOffset();
                    }
                    if (collapsedOffset > 0.0f) {
                        detailPagePanelLayout4.q.LJIJ(panelContainer, panelContainer.getLeft(), (int) collapsedOffset);
                        detailPagePanelLayout4.invalidate();
                        detailPagePanelLayout4.o = true;
                    }
                }
            }
        };
        detailPagePanelLayout2.getClass();
        if (((HashSet) detailPagePanelLayout2.V).contains(interfaceC1225400hst)) {
            return;
        }
        ((HashSet) detailPagePanelLayout2.V).add(interfaceC1225400hst);
    }
}
