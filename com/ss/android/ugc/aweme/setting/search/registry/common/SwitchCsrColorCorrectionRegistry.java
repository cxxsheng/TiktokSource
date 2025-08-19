package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC762602rd;
import X.C01KL;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchCsrColorCorrectionRegistry extends AbstractC762602rd {
    public static volatile SwitchCsrColorCorrectionRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchCsrColorCorrectionRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchCsrColorCorrectionRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchCsrColorCorrectionRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C01KL.LIZ();
    }

    public SwitchCsrColorCorrectionRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117bd7);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_csr_color_correction";
        this.LIZLLL = title;
    }
}
