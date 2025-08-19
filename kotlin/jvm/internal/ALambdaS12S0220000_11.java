package kotlin.jvm.internal;

import O.O;
import X.C0XNL;
import X.C488690IzI;
import android.app.Application;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.component.livereservation.LiveReservationCardView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS12S0220000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0220000_11 aLambdaS12S0220000_11) {
        String strC;
        String str;
        BdpLoadImageOptions bdpLoadImageOptions;
        try {
            C488690IzI c488690IzI = (C488690IzI) aLambdaS12S0220000_11.l0;
            if (c488690IzI != null) {
                str = c488690IzI.LIZJ;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                C488690IzI c488690IzI2 = (C488690IzI) aLambdaS12S0220000_11.l0;
                Intrinsics.checkNotNull(c488690IzI2);
                bdpLoadImageOptions = new BdpLoadImageOptions(c488690IzI2.LIZJ);
            } else {
                bdpLoadImageOptions = new BdpLoadImageOptions(R.drawable.__res_0x7f084697);
            }
            int i = ((LiveReservationCardView) aLambdaS12S0220000_11.l1).imgAvatar.getLayoutParams().width / 2;
            BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
            Application context = ((LiveReservationCardView) aLambdaS12S0220000_11.l1).getContext();
            bdpLoadImageOptions.error(R.drawable.__res_0x7f084697);
            bdpLoadImageOptions.into(((LiveReservationCardView) aLambdaS12S0220000_11.l1).imgAvatar);
            bdpLoadImageOptions.angle(UIUtils.dip2Px(((LiveReservationCardView) aLambdaS12S0220000_11.l1).getContext(), i));
            bdpImageService.loadImage(context, bdpLoadImageOptions);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.liv433.LiveReservationCardView$setupBookData$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("LiveReservationCardView", e);
            ((LiveReservationCardView) aLambdaS12S0220000_11.l1).imgAvatar.setImageResource(R.drawable.__res_0x7f084697);
        }
        C488690IzI c488690IzI3 = (C488690IzI) aLambdaS12S0220000_11.l0;
        if (c488690IzI3 == null) {
            ((LiveReservationCardView) aLambdaS12S0220000_11.l1).liveInfoContainer.setVisibility(4);
            ((LiveReservationCardView) aLambdaS12S0220000_11.l1).btnBook.setVisibility(4);
        } else {
            ((LiveReservationCardView) aLambdaS12S0220000_11.l1).changeBookBtnStyle(c488690IzI3, aLambdaS12S0220000_11.z3, aLambdaS12S0220000_11.z2);
            ((LiveReservationCardView) aLambdaS12S0220000_11.l1).liveTitle.setText(((C488690IzI) aLambdaS12S0220000_11.l0).LIZLLL);
            TextView textView = ((LiveReservationCardView) aLambdaS12S0220000_11.l1).liveTime;
            if (!TextUtils.isEmpty(((C488690IzI) aLambdaS12S0220000_11.l0).LJ)) {
                new StringBuilder();
                strC = O.C(((C488690IzI) aLambdaS12S0220000_11.l0).LJ, " 开播");
            } else {
                strC = "";
            }
            textView.setText(strC);
            ((LiveReservationCardView) aLambdaS12S0220000_11.l1).liveInfoContainer.setVisibility(0);
            ((LiveReservationCardView) aLambdaS12S0220000_11.l1).btnBook.setVisibility(0);
            final LiveReservationCardView liveReservationCardView = (LiveReservationCardView) aLambdaS12S0220000_11.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveReservationCardView.imgAvatar, new View.OnClickListener() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardView$setupBookData$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$1__onClick$___twin___(View view) {
                    liveReservationCardView.onAvatarClick();
                }

                public static void com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveReservationCardView$setupBookData$1$1 liveReservationCardView$setupBookData$1$1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveReservationCardView$setupBookData$1$1, view);
                    } else {
                        OperateMonitor.onClick(view, liveReservationCardView$setupBookData$1$1.getClass().getName());
                        com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveReservationCardView$setupBookData$1$1, view);
                    }
                }

                public static void com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveReservationCardView$setupBookData$1$1 liveReservationCardView$setupBookData$1$1, View view) {
                    String simpleName;
                    liveReservationCardView$setupBookData$1$1.com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(liveReservationCardView$setupBookData$1$1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.com3.liv433.LiveReservationCardView$setupBookData$1$1", "com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            final LiveReservationCardView liveReservationCardView2 = (LiveReservationCardView) aLambdaS12S0220000_11.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveReservationCardView2.liveInfoContainer, new View.OnClickListener() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardView$setupBookData$1$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$2__onClick$___twin___(View view) {
                    liveReservationCardView2.onAvatarClick();
                }

                public static void com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveReservationCardView$setupBookData$1$2 liveReservationCardView$setupBookData$1$2, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveReservationCardView$setupBookData$1$2, view);
                    } else {
                        OperateMonitor.onClick(view, liveReservationCardView$setupBookData$1$2.getClass().getName());
                        com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveReservationCardView$setupBookData$1$2, view);
                    }
                }

                public static void com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveReservationCardView$setupBookData$1$2 liveReservationCardView$setupBookData$1$2, View view) {
                    String simpleName;
                    liveReservationCardView$setupBookData$1$2.com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$2__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(liveReservationCardView$setupBookData$1$2.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.com3.liv433.LiveReservationCardView$setupBookData$1$2", "com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            final LiveReservationCardView liveReservationCardView3 = (LiveReservationCardView) aLambdaS12S0220000_11.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveReservationCardView3.btnBook, new View.OnClickListener() { // from class: com.tt.miniapp.component.livereservation.LiveReservationCardView$setupBookData$1$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$3__onClick$___twin___(View view) {
                    liveReservationCardView3.onBookClick();
                }

                public static void com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveReservationCardView$setupBookData$1$3 liveReservationCardView$setupBookData$1$3, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveReservationCardView$setupBookData$1$3, view);
                    } else {
                        OperateMonitor.onClick(view, liveReservationCardView$setupBookData$1$3.getClass().getName());
                        com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveReservationCardView$setupBookData$1$3, view);
                    }
                }

                public static void com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveReservationCardView$setupBookData$1$3 liveReservationCardView$setupBookData$1$3, View view) {
                    String simpleName;
                    liveReservationCardView$setupBookData$1$3.com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$3__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(liveReservationCardView$setupBookData$1$3.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.com3.liv433.LiveReservationCardView$setupBookData$1$3", "com_tt_miniapp_component_livereservation_LiveReservationCardView$setupBookData$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x031b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS12S0220000_11 r21) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS12S0220000_11.invoke$0(kotlin.jvm.internal.ALambdaS12S0220000_11):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0220000_11(C488690IzI c488690IzI, boolean z, LiveReservationCardView liveReservationCardView, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = c488690IzI;
        this.z3 = z;
        this.l1 = liveReservationCardView;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S0220000_11(C488690IzI c488690IzI, LiveReservationCardView liveReservationCardView, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = c488690IzI;
        this.l1 = liveReservationCardView;
        this.z3 = z;
        this.z2 = z2;
    }
}
