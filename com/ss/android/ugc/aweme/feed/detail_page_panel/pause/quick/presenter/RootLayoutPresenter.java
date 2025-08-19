package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.presenter;

import X.C1225190hsY;
import X.InterfaceC1229060hyn;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class RootLayoutPresenter extends C1225190hsY {
    public final Lazy s = FeedDescExternalKt.LIZLLL(AFLambdaS323S0000000_25.get$arr$(256));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9853t = FeedDescExternalKt.LIZLLL(new ALambdaS857S0100000_26(this, 270));

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        View viewRootView;
        boolean z;
        super.mustBind(qModel, qUIManager);
        if (qUIManager != null && (viewRootView = qUIManager.rootView()) != null) {
            final DetailPagePausePanelLayout detailPagePausePanelLayout = (DetailPagePausePanelLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.f0g);
            if (detailPagePausePanelLayout != null) {
                detailPagePausePanelLayout.setCollapsedHeight(((Number) this.f9853t.getValue()).intValue());
                final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                detailPagePausePanelLayout.LIZ(new InterfaceC1229060hyn() { // from class: X.0hys
                    @Override // X.InterfaceC1229060hyn
                    public final void LIZ(int i) {
                        QArchLiveData<Boolean> qArchLiveData;
                        QArchLiveData<Boolean> qArchLiveData2;
                        QArchLiveData<Boolean> qArchLiveData3;
                        QArchLiveData<Boolean> qArchLiveData4;
                        if (i < detailPagePausePanelLayout.getCollapsedOffset() - iRoundToInt) {
                            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = this.LJJJJZ();
                            if (detailPagePanelViewModelLJJJJZ == null || (qArchLiveData4 = detailPagePanelViewModelLJJJJZ.w) == null || !Intrinsics.areEqual(qArchLiveData4.getValue(), Boolean.TRUE)) {
                                C1070760drT.LIZIZ("onC2FeedShow = true", true);
                                DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = this.LJJJJZ();
                                if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData3 = detailPagePanelViewModelLJJJJZ2.w) != null) {
                                    qArchLiveData3.setValue(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ3 = this.LJJJJZ();
                        if (detailPagePanelViewModelLJJJJZ3 != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ3.w) != null && Intrinsics.areEqual(qArchLiveData2.getValue(), Boolean.FALSE)) {
                            return;
                        }
                        C1070760drT.LIZIZ("onC2FeedShow = false", true);
                        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ4 = this.LJJJJZ();
                        if (detailPagePanelViewModelLJJJJZ4 == null || (qArchLiveData = detailPagePanelViewModelLJJJJZ4.w) == null) {
                            return;
                        }
                        qArchLiveData.setValue(Boolean.FALSE);
                    }

                    @Override // X.InterfaceC1229060hyn
                    public final void LIZIZ(DetailPagePausePanelLayout.DetailPagePausePanelState state) {
                        QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData;
                        QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData2;
                        Intrinsics.checkNotNullParameter(state, "state");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onStateChanged: ");
                        sb.append(state);
                        sb.append(", target = ");
                        sb.append(detailPagePausePanelLayout.getTargetState());
                        C1070760drT.LIZIZ(StringBuilderCache.release(sb), true);
                        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = this.LJJJJZ();
                        if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ.v) != null) {
                            qArchLiveData2.setValue(detailPagePausePanelLayout.getTargetState());
                        }
                        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = this.LJJJJZ();
                        if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ2.u) != null) {
                            qArchLiveData.setValue(state);
                        }
                    }
                });
                Integer numLIZJ = DetailPagePauseConfig.LIZJ().LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                detailPagePausePanelLayout.setEnableDragOpen(z);
            }
            RadiusLayout radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.f0h);
            if (radiusLayout != null) {
                ViewGroup.LayoutParams layoutParams = radiusLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.height = (int) ((Number) this.s.getValue()).floatValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(radiusLayout, marginLayoutParams);
                float f = 20;
                radiusLayout.LJIIIIZZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f, 0.0f);
            }
        }
    }
}
