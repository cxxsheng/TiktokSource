package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick;

import X.C1077180e1p;
import X.C1111104Gc;
import X.C1225190hsY;
import X.C513910Jys;
import X.InterfaceC1229060hyn;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.DPPPanelHeaderPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS104S0400000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class DPPPanelHeaderPresenter extends C1225190hsY {
    public final Lazy s = FeedDescExternalKt.LIZLLL(new ALambdaS857S0100000_26(this, 269));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9851t = FeedDescExternalKt.LIZLLL(AFLambdaS297S0000000_1.get$arr$(303));
    public final Lazy u = FeedDescExternalKt.LIZLLL(AFLambdaS317S0000000_19.get$arr$(532));

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        DetailPagePausePanelLayout detailPagePausePanelLayout;
        QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData;
        super.LJJJJJL(qModel);
        Fragment fragmentLJJJJLL = LJJJJLL();
        if (fragmentLJJJJLL == null) {
            return;
        }
        TextView textView = (TextView) getQuery().LJIIJ(R.id.xmi).LJJIJL();
        TextView textView2 = (TextView) getQuery().LJIIJ(R.id.ggu).LJJIJL();
        View viewLJJIJL = getQuery().LJIIJ(R.id.nd__res_0x7f0a5a25).LJJIJL();
        View viewLJJIJL2 = getQuery().LJIIJ(R.id.ggt).LJJIJL();
        final View viewLJJIJL3 = getQuery().LJIIJ(R.id.ggs).LJJIJL();
        View view = fragmentLJJJJLL.getView();
        if (view != null && (detailPagePausePanelLayout = (DetailPagePausePanelLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f0g)) != null) {
            if (textView2 != null) {
                textView2.setTextSize(0, TypedValue.applyDimension(1, ((Number) this.u.getValue()).floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (textView != null) {
                C1111104Gc.LIZJ(textView, ((Number) this.u.getValue()).floatValue());
            }
            Integer numLJI = DetailPagePauseConfig.LIZJ().LJI();
            if (numLJI != null && numLJI.intValue() == 3 && textView2 != null) {
                ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams);
            }
            if (viewLJJIJL3 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewLJJIJL3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.height = ((Number) this.s.getValue()).intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJIJL3, marginLayoutParams2);
            }
            final int collapsedHeight = detailPagePausePanelLayout.getCollapsedHeight();
            final float screenHeight = (ScreenUtils.getScreenHeight() * 0.9f) - collapsedHeight;
            final int iIntValue = ((Number) this.f9851t.getValue()).intValue() - ((Number) this.s.getValue()).intValue();
            detailPagePausePanelLayout.LIZ(new InterfaceC1229060hyn() { // from class: X.0hyt
                @Override // X.InterfaceC1229060hyn
                public final void LIZIZ(DetailPagePausePanelLayout.DetailPagePausePanelState state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                }

                @Override // X.InterfaceC1229060hyn
                public final void LIZ(int i) {
                    float f = 1 - ((i - collapsedHeight) / screenHeight);
                    View view2 = viewLJJIJL3;
                    if (view2 != null) {
                        DPPPanelHeaderPresenter dPPPanelHeaderPresenter = this;
                        int i2 = iIntValue;
                        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                        layoutParams3.height = ((Number) dPPPanelHeaderPresenter.s.getValue()).intValue() + ((int) (i2 * f));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
                    }
                }
            });
            String strLIZLLL = DetailPagePauseConfig.LIZJ().LIZLLL();
            if (strLIZLLL != null && StringExtKt.isNotNullOrEmpty(strLIZLLL) && textView2 != null) {
                textView2.setText(strLIZLLL);
            }
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.u) != null) {
                qArchLiveData.observe(fragmentLJJJJLL, new C513910Jys(new ALambdaS104S0400000_26(this, textView2, viewLJJIJL, textView, 0)));
            }
            CJPayViewExtensionsKt.setDebouncingOnClickListener(viewLJJIJL2, new ALambdaS910S0100000_26(this, 134));
        }
    }

    public static final void LJJJLL(TextView textView, View view, TextView textView2, DetailPagePausePanelLayout.DetailPagePausePanelState detailPagePausePanelState) {
        if (detailPagePausePanelState == DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_EXPANDED) {
            if (textView != null) {
                ViewExtensionsKt.LJII(textView);
            }
            if (view != null) {
                ViewExtensionsKt.LJII(view);
            }
            C1077180e1p.LIZLLL(textView2, true);
            return;
        }
        if (detailPagePausePanelState != DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_COLLAPSED) {
            return;
        }
        C1077180e1p.LIZLLL(textView, true);
        C1077180e1p.LIZLLL(view, true);
        C1077180e1p.LIZLLL(textView2, false);
    }
}
