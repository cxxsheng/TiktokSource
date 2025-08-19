package com.bytedance.ies.ugc.aweme.classroom.course.video.loading.error;

import X.AbstractC843410Ww4;
import X.C844390Wxe;
import X.C844430Wxi;
import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class VideoLessonErrorPresenter extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f7617m;
    public final ViewModelLazy n;
    public final ViewModelLazy o;

    public VideoLessonErrorPresenter() {
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(82);
        int i = 0;
        this.n = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C844390Wxe.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
        this.o = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C844430Wxi.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), aFLambdaS318S0000000_20, i);
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) throws Throwable {
        ViewGroup viewGroup;
        this.f7617m = (DmtStatusView) getQuery().find(R.id._0_o_res_0x7f0ab1b4).view();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getQContext().context());
        builderCreateDefaultBuilder.setColorMode(1);
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(this, 105);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(QPresenterKt.getContext(this));
        View view = getView();
        DmtStatusView dmtStatusView = null;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d06ca, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rul);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(aLambdaS851S0100000_20, 1099));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builderCreateDefaultBuilder.setErrorView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        getView().setClickable(true);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        DmtStatusView dmtStatusView2 = this.f7617m;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        DmtStatusView dmtStatusView3 = this.f7617m;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView3 = null;
        }
        TimonTransmit.android_view_View_post(dmtStatusView3, new Runnable() { // from class: X.0Wxg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtStatusView dmtStatusView4 = this.a.f7617m;
                if (dmtStatusView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView4 = null;
                }
                dmtStatusView4.setForceDarkTheme(Boolean.TRUE);
            }
        });
        DmtStatusView dmtStatusView4 = this.f7617m;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView4 = null;
        }
        dmtStatusView4.setVisibility(0);
        DmtStatusView dmtStatusView5 = this.f7617m;
        if (dmtStatusView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView5;
        }
        dmtStatusView.showError(false);
    }
}
