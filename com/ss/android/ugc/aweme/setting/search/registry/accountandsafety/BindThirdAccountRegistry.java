package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;
import X.C808940VhZ;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes13.dex */
public final class BindThirdAccountRegistry extends AbstractC776102to {
    public static volatile BindThirdAccountRegistry LIZLLL;
    public final String LIZJ = "bind_third_account";

    public static BindThirdAccountRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (BindThirdAccountRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new BindThirdAccountRegistry();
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
        return C808840VhP.LIZ("bind_third_account");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!C808940VhZ.LIZ()) {
            return !AccountProxyService.userService().isLarkEnterpriseEmployee();
        }
        if (C808840VhP.LIZIZ("bind_third_account") == SateAccountItemVisibleType.VISIBLE_BY_SETTING) {
            return true;
        }
        return false;
    }
}
