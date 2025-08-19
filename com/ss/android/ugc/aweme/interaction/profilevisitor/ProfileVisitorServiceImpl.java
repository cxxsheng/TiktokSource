package com.ss.android.ugc.aweme.interaction.profilevisitor;

import X.C19512111Fk;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* loaded from: classes22.dex */
public final class ProfileVisitorServiceImpl implements IProfileVisitorService {
    public static volatile ProfileVisitorServiceImpl LIZ;

    public static ProfileVisitorServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (ProfileVisitorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ProfileVisitorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService
    public final boolean LIZ() {
        return !C19512111Fk.LIZIZ.disableProfileVisitor();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService
    public final boolean LIZIZ() {
        return !C19512111Fk.LIZIZ.disableProfileVisitor();
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService
    public final boolean LJ(Activity activity) {
        return activity instanceof ProfileVisitorActivity;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService
    public final boolean LIZJ(User user) {
        if (user != null && Math.max(user.getMaxFansCount(), user.getFollowerCount()) >= 5000) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.profilevisitor.IProfileVisitorService
    public final boolean LIZLLL(Bundle bundle) {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        boolean z = false;
        if (validTopActivity == null) {
            return false;
        }
        try {
            Intent intent = new Intent(validTopActivity, (Class<?>) ProfileVisitorActivity.class);
            intent.putExtras(bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(validTopActivity, intent);
            z = true;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.pro26.pro213", "trjutprovis6ac", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("ProfileVisitorServiceImpl", "tryJumpToProfileVisitorActivity crash");
            return z;
        }
    }
}
