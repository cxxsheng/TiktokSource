package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;
import X.C8286035l;

/* loaded from: classes13.dex */
public final class SwitchAccountRegistry extends AbstractC776102to {
    public static volatile SwitchAccountRegistry LIZLLL;
    public final String LIZJ = "switch_account";

    public static SwitchAccountRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (SwitchAccountRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new SwitchAccountRegistry();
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
        return C808840VhP.LIZ("switch_account");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (C8286035l.LIZ() && C808840VhP.LIZIZ(this.LIZJ) != SateAccountItemVisibleType.GONE_BY_SETTINGS) {
            return true;
        }
        return false;
    }
}
