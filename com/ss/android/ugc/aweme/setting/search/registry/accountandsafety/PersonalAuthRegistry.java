package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes13.dex */
public final class PersonalAuthRegistry extends AbstractC776102to {
    public static volatile PersonalAuthRegistry LIZLLL;
    public final String LIZJ = "personal_auth";

    public static PersonalAuthRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (PersonalAuthRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PersonalAuthRegistry();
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
        return C808840VhP.LIZ("personal_auth");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if ((!AccountProxyService.userService().isLarkEnterpriseEmployee()) && C808840VhP.LIZIZ(this.LIZJ) != SateAccountItemVisibleType.GONE_BY_SETTINGS) {
            return true;
        }
        return false;
    }
}
