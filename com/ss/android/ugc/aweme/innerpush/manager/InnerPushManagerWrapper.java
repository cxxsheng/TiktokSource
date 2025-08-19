package com.ss.android.ugc.aweme.innerpush.manager;

import X.C1381840lxD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.tools.MainPagePopViewHelper;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import com.ss.android.ugc.aweme.service.RelationService;

/* loaded from: classes44.dex */
public final class InnerPushManagerWrapper {
    public static final InnerPushManagerWrapper INSTANCE = new InnerPushManagerWrapper();

    private final boolean isTwiceVerifyDialogShowing() {
        return PageUtil.INSTANCE.isTwiceVerifyShowing();
    }

    private final boolean isOtherDialogShowing() {
        if (!isReplyDialogShowing() && !isTwiceVerifyDialogShowing()) {
            return false;
        }
        return true;
    }

    private final boolean isReplyDialogShowing() {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInnerPushService().LJIJI();
    }

    private final boolean isAntiAddictionShowing() {
        try {
            if (!ComplianceServiceProvider.antiAddictionService().LJJJJZI()) {
                if (!ComplianceServiceProvider.antiAddictionService().LJJJJL()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.man.InnerPushManagerWrapper", "isantadd1sho5", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    private final boolean isGlobalDialogShowing(InnerPushRequest innerPushRequest) {
        if (innerPushRequest == null || !innerPushRequest.isEvadeGlobalDialog()) {
            return false;
        }
        return MainPagePopViewHelper.INSTANCE.isDialogShowingInMainPage();
    }

    private final boolean isOldPushShowing(InnerPushRequest innerPushRequest) {
        if (innerPushRequest == null || !innerPushRequest.isAdaptOldPush()) {
            return false;
        }
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInnerPushService().LJJIJIIJIL();
    }

    public final boolean isAnyMutexViewShowing(InnerPushRequest innerPushRequest) {
        if (!isOldPushShowing(innerPushRequest) && !isGlobalDialogShowing(innerPushRequest) && !isOtherDialogShowing() && !isAntiAddictionShowing() && !PageUtil.INSTANCE.isDYPayPage()) {
            RelationService.INSTANCE.f2fService().f2fService();
            if (!C1381840lxD.LIZ.LIZLLL(AppMonitor.INSTANCE.getCurrentActivity())) {
                return false;
            }
            return true;
        }
        return true;
    }
}
