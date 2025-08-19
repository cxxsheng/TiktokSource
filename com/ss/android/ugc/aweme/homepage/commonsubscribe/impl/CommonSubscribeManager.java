package com.ss.android.ugc.aweme.homepage.commonsubscribe.impl;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeExperiment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommonSubscribeManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes54.dex */
    public static final class ServiceEnableReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ServiceEnableReason[] $VALUES;
        public static final ServiceEnableReason ENABLE;
        public static final ServiceEnableReason GUEST_MODE;
        public static final ServiceEnableReason MISS_EXP;
        public static final ServiceEnableReason NOT_LOGIN;
        public static final ServiceEnableReason TEEN_MODE;
        public final String msg;
        public final int value;

        public static EnumEntries<ServiceEnableReason> getEntries() {
            return $ENTRIES;
        }

        public final String getMsg() {
            return this.msg;
        }

        public final int getValue() {
            return this.value;
        }

        public static ServiceEnableReason[] values() {
            return (ServiceEnableReason[]) $VALUES.clone();
        }

        static {
            ServiceEnableReason serviceEnableReason = new ServiceEnableReason("ENABLE", 0, 0, "");
            ENABLE = serviceEnableReason;
            ServiceEnableReason serviceEnableReason2 = new ServiceEnableReason("MISS_EXP", 1, 1, "没有命中通用订阅实验");
            MISS_EXP = serviceEnableReason2;
            ServiceEnableReason serviceEnableReason3 = new ServiceEnableReason("TEEN_MODE", 2, 2, "处于未成年人模式");
            TEEN_MODE = serviceEnableReason3;
            ServiceEnableReason serviceEnableReason4 = new ServiceEnableReason("GUEST_MODE", 3, 3, "处于基本模式");
            GUEST_MODE = serviceEnableReason4;
            ServiceEnableReason serviceEnableReason5 = new ServiceEnableReason("NOT_LOGIN", 4, 4, "处于未登录态");
            NOT_LOGIN = serviceEnableReason5;
            ServiceEnableReason[] serviceEnableReasonArr = {serviceEnableReason, serviceEnableReason2, serviceEnableReason3, serviceEnableReason4, serviceEnableReason5};
            $VALUES = serviceEnableReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(serviceEnableReasonArr);
        }

        public static ServiceEnableReason valueOf(String str) {
            return (ServiceEnableReason) Enum.valueOf(ServiceEnableReason.class, str);
        }

        public ServiceEnableReason(String str, int i, int i2, String str2) {
            this.value = i2;
            this.msg = str2;
        }
    }

    public static ServiceEnableReason LIZIZ(boolean z) {
        if (((Boolean) CommonSubscribeExperiment.LIZ.getValue()).booleanValue()) {
            if (TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
                return ServiceEnableReason.TEEN_MODE;
            }
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                return ServiceEnableReason.GUEST_MODE;
            }
            if (z && !AccountProxyService.userService().isLogin()) {
                return ServiceEnableReason.NOT_LOGIN;
            }
            return ServiceEnableReason.ENABLE;
        }
        return ServiceEnableReason.MISS_EXP;
    }

    public static void LIZ(Context context, final Runnable action) {
        Activity topActivity;
        Intrinsics.checkNotNullParameter(action, "action");
        if (AccountProxyService.userService().isLogin()) {
            action.run();
            return;
        }
        if ((!(context instanceof Activity) || (topActivity = (Activity) context) == null) && (topActivity = ActivityStack.getTopActivity()) == null) {
            return;
        }
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        loginParamBuilder.setActivity(topActivity);
        loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VSV
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj) {
                if (i2 == 1) {
                    action.run();
                }
            }
        });
        iLoginServiceLoginService.LIZJ(loginParamBuilder.build());
    }
}
