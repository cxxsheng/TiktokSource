package com.ss.android.ugc.aweme.account.business.login.authorize.platforms;

import X.C0VHK;
import X.C0VHU;
import X.C793650Uy0;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* loaded from: classes13.dex */
public final class ReportTokenResponseUtil {

    public enum TokenResponseStatus {
        SUCCESS,
        FAILURE,
        CANCEL
    }

    public static void LIZ(TokenResponseStatus tokenResponseStatus, String str, String str2) {
        int i;
        int i2 = C0VHU.LIZ[tokenResponseStatus.ordinal()];
        if (i2 != 2) {
            if (i2 != 3) {
                i = 1;
            } else {
                i = 2;
            }
        } else {
            i = 0;
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_method", C0VHK.LIZ);
        c793650Uy0.LJFF("enter_from", C0VHK.LIZIZ);
        c793650Uy0.LJFF("platform", str2);
        c793650Uy0.LIZ(i, "status");
        c793650Uy0.LJFF("fail_info", str);
        c793650Uy0.LIZ(1, "_perf_monitor");
        if (i == 2) {
            try {
                if (TextUtils.equals(str2, "facebook")) {
                    Keva repo = Keva.getRepo("fb_login_failure");
                    String string = repo.getString("fb_login_failure", "");
                    if (!TextUtils.isEmpty(string)) {
                        c793650Uy0.LIZLLL("info", string);
                        repo.clear();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log4.aut7.pla124.rep80", "rtokres1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_response", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.login.authorize.platforms.ReportTokenResponseUtil", "com.ss.android.ugc.aweme.account.business.login.authorize.platforms.ReportTokenResponseUtil", "reportTokenResponse", "(Lcom/ss/android/ugc/aweme/account/business/login/authorize/platforms/ReportTokenResponseUtil$TokenResponseStatus;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
