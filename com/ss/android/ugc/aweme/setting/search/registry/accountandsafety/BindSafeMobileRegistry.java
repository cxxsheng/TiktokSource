package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808820VhN;
import X.C808840VhP;

/* loaded from: classes13.dex */
public final class BindSafeMobileRegistry extends AbstractC776102to {
    public static volatile BindSafeMobileRegistry LIZLLL;
    public final String LIZJ = "bind_safe_mobile";

    public static BindSafeMobileRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (BindSafeMobileRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new BindSafeMobileRegistry();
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
        return C808840VhP.LIZ("bind_safe_mobile");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        C808820VhN.LIZ.getClass();
        return C808820VhN.LJIIJ();
    }
}
