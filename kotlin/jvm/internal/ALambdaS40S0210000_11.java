package kotlin.jvm.internal;

import X.C0XNL;
import android.view.View;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS234S0300000_11;

/* loaded from: classes4.dex */
public class ALambdaS40S0210000_11 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S0210000_11 aLambdaS40S0210000_11, Object obj) {
        final FollowAwemeModel followAwemeModel = (FollowAwemeModel) obj;
        if (followAwemeModel != null) {
            final Button button = (Button) aLambdaS40S0210000_11.l0;
            final boolean z = aLambdaS40S0210000_11.z2;
            final MoreMenuV1Dialog moreMenuV1Dialog = (MoreMenuV1Dialog) aLambdaS40S0210000_11.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog$initFollowBtnClickListener$2$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, MoreMenuV1Dialog$initFollowBtnClickListener$2$1$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(MoreMenuV1Dialog$initFollowBtnClickListener$2$1$1 moreMenuV1Dialog$initFollowBtnClickListener$2$1$1, View view) {
                    String simpleName;
                    if (z) {
                        MoreMenuV1Dialog moreMenuV1Dialog2 = moreMenuV1Dialog;
                        FollowAwemeModel followAwemeModel2 = followAwemeModel;
                        moreMenuV1Dialog2.openAwemeUserProfile(followAwemeModel2, new ALambdaS234S0300000_11(moreMenuV1Dialog2, button, followAwemeModel2, 11));
                    } else {
                        MoreMenuV1Dialog moreMenuV1Dialog3 = moreMenuV1Dialog;
                        FollowAwemeModel followAwemeModel3 = followAwemeModel;
                        moreMenuV1Dialog3.followDesignateAwemeUser(followAwemeModel3, new ALambdaS234S0300000_11(moreMenuV1Dialog3, button, followAwemeModel3, 12));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(moreMenuV1Dialog$initFollowBtnClickListener$2$1$1.toString());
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
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.mor.MoreMenuV1Dialog$initFollowBtnClickListener$2$1$1", "com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog$initFollowBtnClickListener$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S0210000_11 aLambdaS40S0210000_11, Object obj) {
        final FollowAwemeModel followAwemeModel = (FollowAwemeModel) obj;
        if (followAwemeModel != null) {
            final Button button = (Button) aLambdaS40S0210000_11.l0;
            final boolean z = aLambdaS40S0210000_11.z2;
            final MoreMenuV2Dialog moreMenuV2Dialog = (MoreMenuV2Dialog) aLambdaS40S0210000_11.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog$initFollowBtnClickListener$2$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, MoreMenuV2Dialog$initFollowBtnClickListener$2$1$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(MoreMenuV2Dialog$initFollowBtnClickListener$2$1$1 moreMenuV2Dialog$initFollowBtnClickListener$2$1$1, View view) {
                    String simpleName;
                    if (z) {
                        MoreMenuV2Dialog moreMenuV2Dialog2 = moreMenuV2Dialog;
                        FollowAwemeModel followAwemeModel2 = followAwemeModel;
                        moreMenuV2Dialog2.openAwemeUserProfile(followAwemeModel2, new ALambdaS234S0300000_11(moreMenuV2Dialog2, button, followAwemeModel2, 15));
                    } else {
                        MoreMenuV2Dialog moreMenuV2Dialog3 = moreMenuV2Dialog;
                        FollowAwemeModel followAwemeModel3 = followAwemeModel;
                        moreMenuV2Dialog3.followDesignateAwemeUser(followAwemeModel3, new ALambdaS234S0300000_11(moreMenuV2Dialog3, button, followAwemeModel3, 16));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(moreMenuV2Dialog$initFollowBtnClickListener$2$1$1.toString());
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
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.mor.MoreMenuV2Dialog$initFollowBtnClickListener$2$1$1", "com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog$initFollowBtnClickListener$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0210000_11(Button button, boolean z, MoreMenuV2Dialog moreMenuV2Dialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = button;
        this.z2 = z;
        this.l1 = moreMenuV2Dialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0210000_11(Button button, boolean z, MoreMenuV1Dialog moreMenuV1Dialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = button;
        this.z2 = z;
        this.l1 = moreMenuV1Dialog;
    }
}
