package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;

/* loaded from: classes13.dex */
public final class RetrieveAccountRegistry extends AbstractC776102to {
    public static volatile RetrieveAccountRegistry LIZLLL;
    public final String LIZJ = "retrieve_account";

    public static RetrieveAccountRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (RetrieveAccountRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new RetrieveAccountRegistry();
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
        return C808840VhP.LIZ("retrieve_account");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (C808840VhP.LIZIZ("retrieve_account") == SateAccountItemVisibleType.VISIBLE_BY_SETTING) {
            return true;
        }
        return false;
    }
}
