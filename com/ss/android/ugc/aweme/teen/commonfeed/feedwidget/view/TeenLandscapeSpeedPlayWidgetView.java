package com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view;

import X.AbstractC1309630k4k;
import X.C09BC;
import X.C0XNL;
import X.C1309640k4l;
import X.C1318760kJT;
import X.C2203208dP;
import X.C2272108oW;
import X.C2272208oX;
import X.InterfaceC1308480k2t;
import X.InterfaceC1309030k3m;
import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedActionVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedInteraction;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenLandscapeSpeedPlayWidgetView extends AbstractC1309630k4k implements Observer<C09BC> {
    public DmtTextView j;
    public View k;
    public final Lazy l;

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenLandscapeSpeedPlayWidgetView(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.l = UiExtKt.LJJI(new ALambdaS835S0100000_4(this, 668));
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        DmtTextView dmtTextView;
        this.k = view;
        if (view != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yr__res_0x7f0aa1a9);
        } else {
            dmtTextView = null;
        }
        this.j = dmtTextView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenLandscapeSpeedPlayWidgetView$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, TeenLandscapeSpeedPlayWidgetView$initView$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(TeenLandscapeSpeedPlayWidgetView$initView$1 teenLandscapeSpeedPlayWidgetView$initView$1, View view2) {
                    C1318760kJT c1318760kJT = teenLandscapeSpeedPlayWidgetView$initView$1.a.a;
                    if (c1318760kJT != null) {
                        c1318760kJT.bl1(null, "hide_landscape_play_control_now");
                    }
                    TeenFeedActionVM teenFeedActionVM = (TeenFeedActionVM) teenLandscapeSpeedPlayWidgetView$initView$1.a.l.getValue();
                    if (teenFeedActionVM != null) {
                        teenFeedActionVM.sendAction(new TeenFeedInteraction.SwitchSpeedPlaySelector(true));
                    }
                    Intrinsics.checkNotNull(view2);
                    C2203208dP.LIZ(view2, C2203208dP.LIZJ(AFLambdaS356S0000000_4.get$arr$(595)));
                    TeenTrackMobHelper.LIZ.trackEvent(view2, "click_change_speed_entrance", CollectionsKt__CollectionsKt.mutableListOf("enter_from", "group_id", "author_id", "speed_mode", "pinch_zoom", "enter_method", "is_landscape_status"));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + teenLandscapeSpeedPlayWidgetView$initView$1.toString() + ',' + view2.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.v.TeenLandscapeSpeedPlayWidgetView$initView$1", "com_ss_android_ugc_aweme_teen_commonfeed_feedwidget_view_TeenLandscapeSpeedPlayWidgetView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        InterfaceC1308480k2t interfaceC1308480k2tLIZIZ;
        Fragment fragment;
        super.LJII(c1309640k4l);
        InterfaceC1309030k3m interfaceC1309030k3m = this.h;
        if (interfaceC1309030k3m != null) {
            interfaceC1308480k2tLIZIZ = interfaceC1309030k3m.LIZIZ();
        } else {
            interfaceC1308480k2tLIZIZ = null;
        }
        String strLIZJ = C2272208oX.LIZJ(C2272108oW.LIZ(interfaceC1308480k2tLIZIZ), UiExtKt.LJIILJJIL(R.string.__res_0x7f1188b6));
        DmtTextView dmtTextView = this.j;
        if (dmtTextView != null) {
            dmtTextView.setText(strLIZJ);
        }
        TeenFeedActionVM teenFeedActionVM = (TeenFeedActionVM) this.l.getValue();
        if (teenFeedActionVM != null && (fragment = this.e) != null) {
            teenFeedActionVM.b.observe(fragment, new AObjectS144S0100000_4(this, 263));
        }
    }
}
