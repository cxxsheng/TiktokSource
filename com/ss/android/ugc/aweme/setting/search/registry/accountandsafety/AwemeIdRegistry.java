package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;

/* loaded from: classes13.dex */
public final class AwemeIdRegistry extends AbstractC776102to {
    public static volatile AwemeIdRegistry LIZLLL;
    public final String LIZJ = "aweme_id";

    public static AwemeIdRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (AwemeIdRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AwemeIdRegistry();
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
        return C808840VhP.LIZ("aweme_id");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (C808840VhP.LIZIZ(this.LIZJ) != SateAccountItemVisibleType.GONE_BY_SETTINGS) {
            return true;
        }
        return false;
    }
}
