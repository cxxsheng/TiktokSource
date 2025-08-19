package com.ss.android.ugc.aweme.innerpush.manager;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushGlobalSettings;

/* loaded from: classes.dex */
public final class CommonStatusChecker {
    public static final CommonStatusChecker INSTANCE = new CommonStatusChecker();

    public final int checkCommonCondition() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return -2;
        }
        if (!AccountProxyService.userService().isLogin()) {
            return -3;
        }
        if (!InnerPushGlobalSettings.INSTANCE.isGlobalOpen()) {
            return -1;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return -4;
        }
        return 0;
    }
}
