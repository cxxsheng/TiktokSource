package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;
import X.C808940VhZ;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes13.dex */
public final class RemoveAccountRegistry extends AbstractC776102to {
    public static volatile RemoveAccountRegistry LIZLLL;
    public final String LIZJ = "remove_account";

    public static RemoveAccountRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (RemoveAccountRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new RemoveAccountRegistry();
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
        return C808840VhP.LIZ("remove_account");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!C808940VhZ.LIZ()) {
            return !AccountProxyService.userService().isLarkEnterpriseEmployee();
        }
        if (C808840VhP.LIZIZ("remove_account") == SateAccountItemVisibleType.VISIBLE_BY_SETTING) {
            return true;
        }
        return false;
    }
}
