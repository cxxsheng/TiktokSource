package com.ss.android.ugc.aweme.following.ui.moreOption.option;

import X.C0XNL;
import X.C1115400f1T;
import X.C19315810an;
import X.C19455710xM;
import X.C19455810xN;
import X.C194766111t;
import X.C2050407tr;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class TopSwitchOption extends C19455810xN {
    public final int f;
    public final int g;

    @Override // X.C19455810xN, X.AbstractViewOnClickListenerC19455010xF
    public final int LIZIZ() {
        return 0;
    }

    @Override // X.C19455810xN, X.AbstractViewOnClickListenerC19455010xF
    public final int LIZJ() {
        return this.g;
    }

    @Override // X.C19455810xN, X.AbstractViewOnClickListenerC19455010xF
    public final int LIZLLL() {
        return this.f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopSwitchOption(C19455710xM param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.f = R.string.__res_0x7f116f1a;
        this.g = R.color.TextReverse;
    }

    @Override // X.C19455810xN, android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, TopSwitchOption.class.getName());
            LJ(this, view);
        }
    }

    public static void LJ(final TopSwitchOption topSwitchOption, View view) throws Resources.NotFoundException {
        String simpleName;
        String secUid;
        final String string;
        String str;
        DuxSwitch duxSwitch;
        final User user = topSwitchOption.a.LIZLLL;
        String uid = user.getUid();
        if (uid != null && uid.length() != 0 && (secUid = user.getSecUid()) != null && secUid.length() != 0) {
            final boolean z = !user.isTop;
            if (user.newFriendType == 1) {
                string = topSwitchOption.a.LIZ.getResources().getString(R.string.__res_0x7f113279);
            } else {
                string = topSwitchOption.a.LIZ.getResources().getString(R.string.__res_0x7f11327a, C1115400f1T.LIZ());
            }
            Intrinsics.checkNotNull(string);
            if (C1115400f1T.LIZIZ() && z) {
                DmtToast.makeNeutralToast(topSwitchOption.a.LIZ, string, 1).show();
                if (view != null && (duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.right_switch)) != null) {
                    duxSwitch.setCheckedWithoutFeedback(false);
                }
            } else {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", topSwitchOption.a.LIZJ);
                eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
                if (z) {
                    str = "top";
                } else {
                    str = "untop";
                }
                eventMapBuilderNewBuilder.appendParam("button_type", str);
                if (!TextUtils.isEmpty(topSwitchOption.a.LJFF)) {
                    eventMapBuilderNewBuilder.appendParam("enter_method", topSwitchOption.a.LJFF);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("top_following", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption", "com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption", "com_ss_android_ugc_aweme_following_ui_moreOption_option_TopSwitchOption__onClick$___twin___", "(Landroid/view/View;)V", "0");
                boolean zLIZJ = C19315810an.LIZJ(topSwitchOption.a.LIZLLL);
                String uid2 = topSwitchOption.a.LIZLLL.getUid();
                String str2 = "";
                if (uid2 == null) {
                    uid2 = "";
                }
                C2050407tr c2050407tr = new C2050407tr(uid2, zLIZJ, topSwitchOption.a.LJFF);
                String uid3 = user.getUid();
                if (uid3 == null) {
                    uid3 = "";
                }
                String secUid2 = user.getSecUid();
                if (secUid2 != null) {
                    str2 = secUid2;
                }
                C19455710xM c19455710xM = topSwitchOption.a;
                C194766111t.LIZIZ(uid3, str2, z ? 1 : 0, c19455710xM.LIZ, c19455710xM.LIZJ, c2050407tr, 0, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.following.ui.moreOption.option.TopSwitchOption.onClick.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        user.isTop = z;
                        if (C1115400f1T.LIZIZ() && !z) {
                            DmtToast.makeNeutralToast(topSwitchOption.a.LIZ, string, 1).show();
                        }
                        return Unit.INSTANCE;
                    }
                }, 320);
            }
        } else {
            DmtToast.makeNeutralToast(topSwitchOption.a.LIZ, "参数错误", 1).show();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(topSwitchOption.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.mor4.opt1.TopSwitchOption", "com_ss_android_ugc_aweme_following_ui_moreOption_option_TopSwitchOption_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
