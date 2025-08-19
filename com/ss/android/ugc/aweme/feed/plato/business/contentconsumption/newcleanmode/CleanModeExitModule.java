package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode;

import X.C23592096d;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.experiment.LPPEnableCleanModeAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CleanModeExitModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CleanModeExitModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedKtAsyncPresenter() { // from class: X.096Y
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJ() {
                getQuery().LJIIJ(R.id.dun).LJJIJLIJ(8);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJI(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                C2002107m4.Yk1(getQContext().activity(), getQContext().activity(), new InterfaceC2137908Ja() { // from class: X.08c6
                    @Override // X.InterfaceC2137908Ja
                    public final void Uj(Aweme aweme) {
                        getQuery().LJIIJ(R.id.dun).LJJIJLIJ(8);
                    }
                });
                if (!ViewLeakFixV3.LIZ()) {
                    fragment = LJJIZ().fragment;
                }
                CleanModeServiceImpl.LJJIIJ().observeHolderClean(fragment, LJJIZ().getEventType(), new AObjectS144S0100000_4(this, 51));
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                RelativeLayout.LayoutParams layoutParams;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                RelativeLayout.LayoutParams layoutParams2;
                boolean zIsPinchingOrStableView = FeedPinchService.INSTANCE.getPinchService().isPinchingOrStableView(getQContext().activity(), LJJIZ().getEventType());
                boolean zIsCleanModeOn = CleanModeService.INSTANCE.isCleanModeOn(LJJIZ().fragment, LJJIZ().getEventType());
                if (zIsCleanModeOn && !zIsPinchingOrStableView) {
                    getQuery().LJIIJ(R.id.dun).LJJIJLIJ(0);
                } else {
                    getQuery().LJIIJ(R.id.dun).LJJIJLIJ(8);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bind module=");
                sb.append(this);
                sb.append(", pinchOn=");
                sb.append(zIsPinchingOrStableView);
                sb.append(", cleanModeOn=");
                sb.append(zIsCleanModeOn);
                sb.append('}');
                ALog.i("CleanModeExitModule", StringBuilderCache.release(sb));
                Aweme aweme = LJJIZ().getAweme();
                if (!C21629519e6.LJJLI(aweme) && !C21629519e6.LJJLIIIJLJLI(aweme) && !C21629519e6.LJJJJI(aweme)) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q.a, R.id.jm);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q.a, R.id.duo)) != null) {
                        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                        if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                            layoutParams2.addRule(2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getId());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
                        }
                        View viewLJJIJL = getQuery().LJIIJ(R.id.dun).LJJIJL();
                        if (viewLJJIJL != null) {
                            LayoutParamExtensionsKt.setLayoutMarginBottom(viewLJJIJL, ECDensityUtil.INSTANCE.getDp(12));
                        }
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q.a, R.id.ig2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q.a, R.id.duo)) != null) {
                        ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams4) != null) {
                            layoutParams.addRule(2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getId());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                        }
                        View viewLJJIJL2 = getQuery().LJIIJ(R.id.dun).LJJIJL();
                        if (viewLJJIJL2 != null) {
                            LayoutParamExtensionsKt.setLayoutMarginBottom(viewLJJIJL2, ECDensityUtil.INSTANCE.getDp(4));
                        }
                    }
                }
                getQuery().LJIIJ(R.id.dun).LJFF(new ACListenerS18S0200000_4(this, aweme, 150));
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanModeExitModule(View rootView) {
        super(R.id.duo);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (LPPEnableCleanModeAB.LIZ() && ((C23592096d) LPPEnableCleanModeAB.LIZIZ.getValue()).LIZJ() == 0) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d08cd, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
