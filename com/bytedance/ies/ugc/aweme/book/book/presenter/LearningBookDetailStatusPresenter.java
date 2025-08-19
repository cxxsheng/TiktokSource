package com.bytedance.ies.ugc.aweme.book.book.presenter;

import X.C1165104aM;
import X.C192278104b;
import Y.ACListenerS14S0300000_13;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LearningBookDetailStatusPresenter extends LearningBookDetailBasePresenter {
    public DmtStatusView e;
    public View f;
    public View g;
    public DuxButton h;
    public ImageView i;
    public DmtTextView j;
    public DmtTextView k;

    static {
        TiktokSkinHelper.isNightMode();
    }

    @Override // X.C10FX
    public final void X() {
        a0().n.observe(getFragment(), new C1165104aM(new ALambdaS922S0100000_38(this, 40)));
    }

    @Override // X.C10FX
    public final void W() throws Throwable {
        int fullScreenHeight;
        this.e = (DmtStatusView) getQuery().find(R.id.okm).view();
        this.f = U(R.id.okd);
        this.g = U(R.id.okn);
        Context context = getQContext().context();
        View view = null;
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d215b, null, false);
        this.h = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oms);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.olp);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.omq);
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.omr);
        DuxButton duxButton = this.h;
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS14S0300000_13(context, duxButton, this, 0));
        }
        DmtStatusView dmtStatusView = this.e;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshStatusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setErrorView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView2 = this.e;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshStatusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.setForceDarkTheme(Boolean.TRUE);
        DmtStatusView dmtStatusView3 = this.e;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshStatusView");
            dmtStatusView3 = null;
        }
        dmtStatusView3.setForceLightTheme(Boolean.FALSE);
        BookDetailParams bookDetailParamsZk1 = a0().Zk1();
        if (bookDetailParamsZk1 != null && bookDetailParamsZk1.getFullScreen()) {
            z = true;
        }
        if (z) {
            FragmentActivity fragmentActivityRequireActivity = getFragment().requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            fullScreenHeight = ScreenUtils.getFullScreenHeight(fragmentActivityRequireActivity);
        } else {
            Intrinsics.checkNotNullExpressionValue(getFragment().requireActivity(), "requireActivity(...)");
            fullScreenHeight = (int) (ScreenUtils.getFullScreenHeight(r0) * 0.73d);
        }
        View view2 = this.g;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
        } else {
            view = view2;
        }
        view.getLayoutParams().height = fullScreenHeight;
        a0().n.setValue(C192278104b.LIZ);
    }
}
