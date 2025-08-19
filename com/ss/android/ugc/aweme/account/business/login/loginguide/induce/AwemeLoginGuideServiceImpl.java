package com.ss.android.ugc.aweme.account.business.login.loginguide.induce;

import X.C0V9Q;
import X.C0VU0;
import X.C0VW1;
import X.C0VWE;
import X.C0VWM;
import X.C0VWO;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.ForceLoginStyle;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.LoginGuidingStrategyData;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.loginguide.utils.AfterLogoutResetUtils;
import com.ss.android.ugc.aweme.account.loginguide.utils.LoginGuideKevaModelManager;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import com.ss.android.ugc.aweme.account.service.AwemeLoginGuideService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AwemeLoginGuideServiceImpl implements AwemeLoginGuideService {
    public static volatile AwemeLoginGuideServiceImpl LIZIZ;
    public final String LIZ = "AwemeLoginGuideService";

    public static AwemeLoginGuideServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (AwemeLoginGuideServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AwemeLoginGuideServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeLoginGuideService
    public final void LIZJ() {
        AfterLogoutResetUtils.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeLoginGuideService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeLoginGuideService
    public final C0VWE LIZIZ() {
        return LoginGuideKevaModelManager.LIZ("common_login", "feed_btn");
    }

    public static AwemeLoginGuideService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AwemeLoginGuideService.class, false);
        if (serviceFromMap != null) {
            return (AwemeLoginGuideService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeLoginGuideService
    public final Boolean LIZ(Activity activity, C0VU0 loginGuideParams) {
        String strOptString;
        String strOptString2;
        boolean z;
        String strOptString3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(loginGuideParams, "loginGuideParams");
        if (!LoginGuidingStrategyData.LIZJ) {
            return null;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            AccountLog.LIZJ("AccountPopviewUtils", "guest mode, jump login");
        } else if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            AccountLog.LIZJ("AccountPopviewUtils", "teen mode, jump login");
        } else if (AccountProxyService.userService().isLogin()) {
            AccountLog.LIZJ("AccountPopviewUtils", "isLogin is true, jump login");
        } else {
            C0VWO c0vwo = new C0VWO("common_login", "like", "like", loginGuideParams.LIZJ, false, 48);
            AwemeAccountStrategyService.LIZ.getClass();
            C0VWM c0vwmLIZJ = C0VW1.LIZ().LIZJ(c0vwo);
            JSONObject jSONObject = c0vwmLIZJ.LIZJ;
            String str = "";
            if (jSONObject == null || (strOptString = jSONObject.optString("shape")) == null) {
                strOptString = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set async result: ");
            sb.append(c0vwmLIZJ);
            AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb));
            ForceLoginStyle.Companion.getClass();
            if (C0V9Q.LIZ(strOptString) == ForceLoginStyle.NO_FORCE_GUIDE) {
                AccountLog.LIZJ(this.LIZ, "style is empty, jump login");
                return Boolean.FALSE;
            }
            if (c0vwmLIZJ.LIZ) {
                C0VW1.LIZ().LJ(c0vwo);
                JSONObject jSONObject2 = c0vwmLIZJ.LIZJ;
                if (jSONObject2 == null || (strOptString2 = jSONObject2.optString("shape")) == null) {
                    strOptString2 = "";
                }
                JSONObject jSONObject3 = c0vwmLIZJ.LIZJ;
                if (jSONObject3 != null && (strOptString3 = jSONObject3.optString(MiPushMessage.KEY_TITLE)) != null) {
                    str = strOptString3;
                }
                IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult = new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VU1
                    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                    public final void onResult(int i, int i2, Object obj) {
                        String str2 = this.a.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("login result: ");
                        sb2.append(i);
                        sb2.append(", ");
                        sb2.append(i2);
                        AccountLog.LIZJ(str2, StringBuilderCache.release(sb2));
                    }
                };
                if (C0V9Q.LIZ(strOptString2) == ForceLoginStyle.HALF_NORMAL) {
                    z = true;
                } else {
                    z = false;
                }
                ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                loginParamBuilder.setActivity(activity);
                loginParamBuilder.setEnterFrom(loginGuideParams.LIZIZ);
                loginParamBuilder.setEnterMethod(loginGuideParams.LIZJ);
                Bundle bundle = new Bundle();
                bundle.putBoolean("is_login_guide", true);
                bundle.putString("login_guide_scene", loginGuideParams.LIZ);
                bundle.putBoolean("is_from_force_login", true);
                bundle.putString("force_login_shape", strOptString2);
                bundle.putString("loginDesc", str);
                loginParamBuilder.LIZLLL = bundle;
                loginParamBuilder.LJI = z;
                loginParamBuilder.LJFF = false;
                loginParamBuilder.setOnLoginAndLogoutResult(onLoginAndLogoutResult);
                iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
            }
            return Boolean.valueOf(c0vwmLIZJ.LIZ);
        }
        return Boolean.FALSE;
    }
}
