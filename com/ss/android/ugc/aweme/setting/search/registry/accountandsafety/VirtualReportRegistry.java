package com.ss.android.ugc.aweme.setting.search.registry.accountandsafety;

import X.AbstractC776102to;
import X.C808840VhP;

/* loaded from: classes13.dex */
public final class VirtualReportRegistry extends AbstractC776102to {
    public static volatile VirtualReportRegistry LIZLLL;
    public final String LIZJ = "virtual_report";

    public static VirtualReportRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (VirtualReportRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new VirtualReportRegistry();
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
        return C808840VhP.LIZ("virtual_report");
    }

    @Override // X.AbstractC776102to, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (C808840VhP.LIZIZ(this.LIZJ) != SateAccountItemVisibleType.GONE_BY_SETTINGS) {
            return true;
        }
        return false;
    }
}
