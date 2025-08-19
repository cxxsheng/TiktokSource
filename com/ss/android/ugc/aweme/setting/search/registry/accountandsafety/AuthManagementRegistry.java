package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes13.dex */
public final class AuthManagementRegistry extends AbstractC776102to {
    public static volatile AuthManagementRegistry LIZLLL;
    public final String LIZJ = "auth_management";

    public static AuthManagementRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (AuthManagementRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AuthManagementRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return C808840VhP.LIZ("auth_management");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(!AccountProxyService.userService().isLarkEnterpriseEmployee());
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() && C808840VhP.LIZIZ(this.LIZJ) != SateAccountItemVisibleType.GONE_BY_SETTINGS) {
            return true;
        }
        return false;
    }
}
