package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC762502rc;
import X.C03BS;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes12.dex */
public final class DynamicCoverRegistry extends AbstractC762502rc {
    public static volatile DynamicCoverRegistry LIZLLL;
    public final String LIZJ = "dynamic_cover";

    public static DynamicCoverRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (DynamicCoverRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new DynamicCoverRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return C03BS.LIZ(R.string.__res_0x7f1126fb);
    }
}
