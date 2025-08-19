package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;
import X.C808940VhZ;

/* loaded from: classes13.dex */
public final class BindMobileRegistry extends AbstractC776102to {
    public static volatile BindMobileRegistry LIZLLL;
    public final String LIZJ = "bind_mobile";

    public static BindMobileRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (BindMobileRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new BindMobileRegistry();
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
        return C808840VhP.LIZ("bind_mobile");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!C808940VhZ.LIZ() || C808840VhP.LIZIZ("bind_mobile") == SateAccountItemVisibleType.VISIBLE_BY_SETTING) {
            return true;
        }
        return false;
    }
}
