package com.ss.android.ugc.aweme.profile.edit.fragment.module;

import X.C0XNL;
import X.C107W;
import X.C864803Jj;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.edit.ProfileEditItemView;
import com.ss.android.ugc.aweme.profile.model.JobInformation;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class JobItemModule extends C107W {
    @Override // X.C107W
    public final void LJIIIIZZ() {
        LIZLLL().j.observe(LIZIZ(), new C864803Jj(new ALambdaS922S0100000_38(this, 674)));
    }

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (user.getJobInformation() != null) {
            LJII("edit_occupation_show");
            return true;
        }
        return false;
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, JobItemModule.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final void LJI(User user) {
        String jobName;
        Intrinsics.checkNotNullParameter(user, "user");
        if (user.getJobInformation() == null) {
            LIZJ().setVisibility(8);
        } else {
            LIZJ().setVisibility(0);
        }
        LIZJ().setLeftText(LJ(R.string.__res_0x7f1101a2));
        LIZJ().setHintText(LJ(R.string.__res_0x7f116d7f));
        ProfileEditItemView profileEditItemViewLIZJ = LIZJ();
        JobInformation jobInformation = user.getJobInformation();
        if (jobInformation != null) {
            jobName = jobInformation.getJobName();
        } else {
            jobName = null;
        }
        profileEditItemViewLIZJ.setRightText(jobName);
    }

    public static void LJIIJJI(JobItemModule jobItemModule, View view) {
        User curUser;
        JobInformation jobInformation;
        String jumpUrl;
        String jumpUrl2;
        jobItemModule.LJII("edit_occupation_click");
        String simpleName = null;
        if (view != null && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.getJobInformation() != null && (jobInformation = curUser.getJobInformation()) != null && (jumpUrl = jobInformation.getJumpUrl()) != null && jumpUrl.length() != 0) {
            Context context = view.getContext();
            StringBuilder sb = StringBuilderCache.get();
            JobInformation jobInformation2 = curUser.getJobInformation();
            if (jobInformation2 != null) {
                jumpUrl2 = jobInformation2.getJumpUrl();
            } else {
                jumpUrl2 = null;
            }
            sb.append(jumpUrl2);
            sb.append("&enter_from=personal_edit");
            SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(jobItemModule.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.JobItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_JobItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
