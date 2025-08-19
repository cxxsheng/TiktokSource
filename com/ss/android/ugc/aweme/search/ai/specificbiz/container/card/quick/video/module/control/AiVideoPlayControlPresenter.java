package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.module.control;

import X.C0XNL;
import X.C1184770gpM;
import X.C1200500hEj;
import X.C1207240hPb;
import X.C866680XsV;
import X.C882050YcC;
import Y.AObjectS159S0100000_21;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.PauseActionType;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.PlayActionType;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.VideoPlayState;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.data.AiVideoCardInfo;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AiVideoPlayControlPresenter extends C882050YcC<C1207240hPb<AiVideoCardInfo>> implements View.OnClickListener {
    public ImageView d;
    public ImageView e;
    public ImageView f;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 845));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(444));
    public final AObjectS159S0100000_21 h = new AObjectS159S0100000_21(this, 330);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184770gpM<VideoPlayState> c1184770gpM;
        super.onUnBind();
        C866680XsV c866680XsV = (C866680XsV) this.c.getValue();
        if (c866680XsV != null && (c1184770gpM = c866680XsV.b) != null) {
            c1184770gpM.removeObserver(this.h);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            U(this, view);
        } else {
            OperateMonitor.onClick(view, AiVideoPlayControlPresenter.class.getName());
            U(this, view);
        }
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<AiVideoCardInfo> model) {
        C1184770gpM<VideoPlayState> c1184770gpM;
        Intrinsics.checkNotNullParameter(model, "model");
        Query queryFind = getQuery().find(R.id.iv_play);
        queryFind.clickListener(this);
        this.d = (ImageView) queryFind.viewNullable();
        Query queryFind2 = getQuery().find(R.id.naa);
        queryFind2.clickListener(this);
        this.e = (ImageView) queryFind2.viewNullable();
        this.f = (ImageView) getQuery().find(R.id.kf__res_0x7f0a4712).viewNullable();
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setVisibility(4);
        }
        ImageView imageView3 = this.e;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        C866680XsV c866680XsV = (C866680XsV) this.c.getValue();
        if (c866680XsV != null && (c1184770gpM = c866680XsV.b) != null) {
            c1184770gpM.observeForever(this.h);
        }
    }

    public final void V(boolean z) {
        if (z) {
            ImageView imageView = this.f;
            if (imageView != null && imageView.getVisibility() == 0) {
                return;
            }
            String str = this.a;
            Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
            C1200500hEj.LIZJ(str, "showLoading");
            ImageView imageView2 = this.f;
            if (imageView2 != null) {
                imageView2.startAnimation((Animation) this.g.getValue());
            }
            ImageView imageView3 = this.f;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(0);
            return;
        }
        ImageView imageView4 = this.f;
        if (imageView4 != null && imageView4.getVisibility() == 4) {
            return;
        }
        String str2 = this.a;
        Intrinsics.checkNotNullExpressionValue(str2, "<get-TAG>(...)");
        C1200500hEj.LIZJ(str2, "hideLoading");
        ImageView imageView5 = this.f;
        if (imageView5 != null) {
            imageView5.clearAnimation();
        }
        ImageView imageView6 = this.f;
        if (imageView6 == null) {
            return;
        }
        imageView6.setVisibility(4);
    }

    public static void U(AiVideoPlayControlPresenter aiVideoPlayControlPresenter, View view) {
        Integer numValueOf;
        aiVideoPlayControlPresenter.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.iv_play) {
                ImageView imageView = aiVideoPlayControlPresenter.d;
                if (imageView != null) {
                    imageView.setContentDescription(aiVideoPlayControlPresenter.getQContext().context().getString(R.string.__res_0x7f1130e6));
                }
                C866680XsV c866680XsV = (C866680XsV) aiVideoPlayControlPresenter.c.getValue();
                if (c866680XsV != null) {
                    c866680XsV.Zk1(PlayActionType.MANUAL_PLAY);
                }
            } else if (numValueOf.intValue() == R.id.naa) {
                ImageView imageView2 = aiVideoPlayControlPresenter.e;
                if (imageView2 != null) {
                    imageView2.setContentDescription(aiVideoPlayControlPresenter.getQContext().context().getString(R.string.__res_0x7f1130e5));
                }
                C866680XsV c866680XsV2 = (C866680XsV) aiVideoPlayControlPresenter.c.getValue();
                if (c866680XsV2 != null) {
                    c866680XsV2.Yk1(PauseActionType.MANUAL_PAUSE);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aiVideoPlayControlPresenter.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.vi.mod.con7.AiVideoPlayControlPresenter", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_card_quick_video_module_control_AiVideoPlayControlPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
