package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core;

import X.C1057960dWp;
import X.C1225190hsY;
import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedInteractPositionExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.behavior.DPPPanelQuitPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.behavior.DPPSysBarColorPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.behavior.DPPVideoTransPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class DetailPagePanelRootModule extends QUIModule {
    public final View a;
    public final DetailPagePanelParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DetailPagePanelRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new DPPSysBarColorPresenter());
        qGroupPresenter2.add(new DPPPanelQuitPresenter());
        qGroupPresenter2.add(new DPPVideoTransPresenter());
        qGroupPresenter2.add(new C1225190hsY() { // from class: X.0hsi
            @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                Aweme aweme;
                super.LJJJJJL(qModel);
                DetailPagePanelParams detailPagePanelParams = this.q;
                String str = null;
                if (detailPagePanelParams != null) {
                    aweme = detailPagePanelParams.getAweme();
                } else {
                    aweme = null;
                }
                if (!DetailPagePanelProxy.LJIIJJI(aweme)) {
                    getQuery().LJIIJ(R.id.ggi).LJIIL();
                    getQuery().LJIIJ(R.id.gf__res_0x7f0a2dfd).LJIIL();
                    int iLIZ = DetailPagePanelC2FeedInteractPositionExp.LIZ();
                    if (iLIZ != 1 && iLIZ != 0) {
                        getQuery().LJIIJ(R.id.oa4).LJIIL();
                        return;
                    }
                    AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.oa4);
                    asyncQueryLJIIJ.LJJIJLIJ(0);
                    View viewLJJIJL = asyncQueryLJIIJ.LJJIJL();
                    if (viewLJJIJL == null) {
                        return;
                    }
                    C1214150hak.LJFF(viewLJJIJL, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    viewLJJIJL.requestLayout();
                    return;
                }
                AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.ggi);
                asyncQueryLJIIJ2.LJJIJLIJ(0);
                View viewLJJIJL2 = asyncQueryLJIIJ2.LJJIJL();
                if (viewLJJIJL2 != null) {
                    C1214150hak.LJFF(viewLJJIJL2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    C1214150hak.LJIIIIZZ(viewLJJIJL2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    viewLJJIJL2.requestLayout();
                }
                AsyncQuery asyncQueryLJIIJ3 = getQuery().LJIIJ(R.id.ggj);
                asyncQueryLJIIJ3.LJ(R.color.__res_0x7f0600f2);
                View viewLJJIJL3 = asyncQueryLJIIJ3.LJJIJL();
                if (viewLJJIJL3 != null) {
                    C1044620dBJ.LJJJJZI(viewLJJIJL3, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null);
                }
                AsyncQuery asyncQueryLJIIJ4 = getQuery().LJIIJ(R.id.ggk);
                asyncQueryLJIIJ4.LJ(R.color.__res_0x7f0600f2);
                View viewLJJIJL4 = asyncQueryLJIIJ4.LJJIJL();
                if (viewLJJIJL4 != null) {
                    C1044620dBJ.LJJJJZI(viewLJJIJL4, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null);
                }
                AsyncQuery asyncQueryLJIIJ5 = getQuery().LJIIJ(R.id.ggl);
                DetailPagePanelParams detailPagePanelParams2 = this.q;
                if (detailPagePanelParams2 != null) {
                    str = detailPagePanelParams2.f9846t;
                }
                asyncQueryLJIIJ5.LJJIII(str);
                asyncQueryLJIIJ5.LJJIIJZLJL(R.color.TextPrimary);
                asyncQueryLJIIJ5.LJJIJ(15.0f, 2);
                Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "defaultFromStyle(...)");
                asyncQueryLJIIJ5.LJJIJIIJIL(typefaceDefaultFromStyle);
                getQuery().LJIIJ(R.id.gf__res_0x7f0a2dfd).LJIIL();
            }
        });
        qGroupPresenter2.add(new C1057960dWp());
        return qGroupPresenter2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0141  */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.kiwi.ui.QUIModule> subModules() {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.core.DetailPagePanelRootModule.subModules():java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailPagePanelRootModule(View rootView, DetailPagePanelParams detailPagePanelParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = detailPagePanelParams;
    }
}
