package com.ss.android.ugc.aweme.profile.ui.action;

import X.C0XNL;
import X.C10VO;
import X.C10VT;
import X.C10W6;
import X.C10ZF;
import X.C19288910Ro;
import X.C19315810an;
import X.C19391710n2;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.friends.model.CancelFollowParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreNegativeConfirmNewPanel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.CancelFollowPrivateAccountDialog;
import com.ss.android.ugc.aweme.profile.ui.widget.ProfileMoreDialogParams;
import com.ss.android.ugc.aweme.profile.ui.widget.ProfileMoreItemDialog;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileCancelFollowAction extends C10VO {
    public final Lazy d;

    @Override // X.C10VR
    public final String getTag() {
        return "unfollow";
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        return C19315810an.LIZIZ(this.c);
    }

    public final void LIZLLL() {
        Lazy lazy = ProfileMoreNegativeConfirmNewPanel.LIZ;
        if (ProfileMoreNegativeConfirmNewPanel.LIZ(this.c)) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "已取消关注").show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.action.ProfileCancelFollowAction.LIZJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileCancelFollowAction(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(601));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ProfileCancelFollowAction.class.getName());
            LIZIZ(this, view);
        }
    }

    public static void LIZIZ(ProfileCancelFollowAction profileCancelFollowAction, View view) {
        boolean z;
        String simpleName;
        final FragmentActivity windowContext = profileCancelFollowAction.a.getWindowContext();
        C10ZF xPlanService = IMProxy.get().getXPlanService();
        User user = profileCancelFollowAction.c;
        if (user != null && user.getFollowStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        xPlanService.LIZJ(windowContext, z, new Runnable() { // from class: com.ss.android.ugc.aweme.profile.ui.action.ProfileCancelFollowAction.onClick.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = ProfileMoreNegativeConfirmNewPanel.LIZ;
                if (ProfileMoreNegativeConfirmNewPanel.LIZ(ProfileCancelFollowAction.this.c)) {
                    ProfileCancelFollowAction profileCancelFollowAction2 = ProfileCancelFollowAction.this;
                    profileCancelFollowAction2.getClass();
                    UrlModel urlModelLIZ = C10W6.LIZ(profileCancelFollowAction2.c);
                    FragmentActivity windowContext2 = profileCancelFollowAction2.a.getWindowContext();
                    User user2 = profileCancelFollowAction2.c;
                    Intrinsics.checkNotNull(user2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ProfileMoreItemDialog(profileCancelFollowAction2.a.getWindowContext(), new ProfileMoreDialogParams(urlModelLIZ, windowContext2.getString(R.string.__res_0x7f116d51, UserNameUtils.LIZIZ(user2, "")), profileCancelFollowAction2.a.getWindowContext().getString(R.string.__res_0x7f116d53), profileCancelFollowAction2.a.getWindowContext().getString(R.string.__res_0x7f116d52), new ALambdaS922S0100000_38(profileCancelFollowAction2, 762))));
                    C19288910Ro.LIZLLL(profileCancelFollowAction2.c, "show", profileCancelFollowAction2.b.getEnterMethod());
                    return;
                }
                User user3 = ProfileCancelFollowAction.this.c;
                if (user3 != null && user3.getFollowStatus() == 2) {
                    C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
                    ProfileCancelFollowAction profileCancelFollowAction3 = ProfileCancelFollowAction.this;
                    c19391710n2.LIZJ(new CancelFollowParams(profileCancelFollowAction3.c, profileCancelFollowAction3.a.getEnterFrom(), new ALambdaS869S0100000_38(ProfileCancelFollowAction.this, 628)));
                } else {
                    User user4 = ProfileCancelFollowAction.this.c;
                    if (user4 != null && user4.isSecret()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CancelFollowPrivateAccountDialog(windowContext, new ALambdaS922S0100000_38(ProfileCancelFollowAction.this, 761)));
                    } else {
                        ProfileCancelFollowAction.this.LIZJ();
                    }
                }
            }
        });
        profileCancelFollowAction.a.onClickCallBack();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(profileCancelFollowAction.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileCancelFollowAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileCancelFollowAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
