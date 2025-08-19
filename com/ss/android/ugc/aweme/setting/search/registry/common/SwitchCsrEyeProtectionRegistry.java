package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C01KM;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchCsrEyeProtectionRegistry extends AbstractC761502rS {
    public static volatile SwitchCsrEyeProtectionRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchCsrEyeProtectionRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchCsrEyeProtectionRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchCsrEyeProtectionRegistry();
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
        return C01KM.LIZ();
    }

    public SwitchCsrEyeProtectionRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117be2);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_csr_eye_protection";
        this.LIZLLL = title;
    }
}
