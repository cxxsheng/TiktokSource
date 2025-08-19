package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808820VhN;
import X.C808840VhP;

/* loaded from: classes13.dex */
public final class AccountSafetyStatusRegistry extends AbstractC776102to {
    public static volatile AccountSafetyStatusRegistry LIZLLL;
    public final String LIZJ = "account_safety_status";

    public static AccountSafetyStatusRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (AccountSafetyStatusRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AccountSafetyStatusRegistry();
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
        return C808840VhP.LIZ("account_safety_status");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        C808820VhN.LIZ.getClass();
        if (C808820VhN.LJIIIIZZ() && C808840VhP.LIZIZ(this.LIZJ) != SateAccountItemVisibleType.GONE_BY_SETTINGS) {
            return true;
        }
        return false;
    }
}
