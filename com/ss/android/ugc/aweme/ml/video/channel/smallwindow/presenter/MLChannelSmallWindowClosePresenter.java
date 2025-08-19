package com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter;

import X.C06TP;
import X.C1686390tsQ;
import Y.ACListenerS32S0300000_33;
import Y.ATListenerS639S0100000_33;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelGestureOpt;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MLChannelSmallWindowClosePresenter extends MLVideoChannelBaseQPresenter {
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    public final C1686390tsQ Y() {
        return (C1686390tsQ) this.i.getValue();
    }

    public MLChannelSmallWindowClosePresenter() {
        super(null);
        this.h = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 685));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 684));
        this.j = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 687));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 686));
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void V(MLChannelPlayableCardModel params) {
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        C1686390tsQ c1686390tsQY = Y();
        if (c1686390tsQY != null && (qArchLiveData = c1686390tsQY.k) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), new C06TP(new ALambdaS917S0100000_33(this, 478)));
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter
    public final void X(MLChannelPlayableCardModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.k.getValue();
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f083029);
        }
        DuxImageView duxImageView = (DuxImageView) this.k.getValue();
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS32S0300000_33(duxImageView, model, this, 3));
        }
        if (!MLChannelGestureOpt.LIZ()) {
            View view = (View) this.k.getValue();
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.06TO
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view2);
                        }
                        OperateMonitor.onLongClick(view2, C06TO.class.getName());
                        return LIZ(this, view2);
                    }

                    public static boolean LIZ(C06TO c06to, View view2) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(c06to.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.sma16.pre.MLChannelSmallWindowClosePresenter$onInit$2", "com_ss_android_ugc_aweme_ml_video_channel_smallwindow_presenter_MLChannelSmallWindowClosePresenter$onInit$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        C1685160tqR c1685160tqR = (C1685160tqR) c06to.a.j.getValue();
                        if (c1685160tqR != null) {
                            c1685160tqR.Yk1(true);
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
            View view2 = (View) this.k.getValue();
            if (view2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new ATListenerS639S0100000_33(this, 12));
            }
        }
        View view3 = (View) this.k.getValue();
        if (view3 != null) {
            view3.setContentDescription(QPresenterKt.getContext(this).getString(R.string.__res_0x7f115da6));
        }
    }
}
