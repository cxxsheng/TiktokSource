package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BN;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ab.PaySettingsEntranceExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PaySettingsRegistry extends C03BN {
    public static volatile PaySettingsRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PaySettingsRegistry LJI() {
        if (LJ == null) {
            synchronized (PaySettingsRegistry.class) {
                if (LJ == null) {
                    LJ = new PaySettingsRegistry();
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

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return ((Boolean) PaySettingsEntranceExperiment.LIZ.getValue()).booleanValue();
    }

    public PaySettingsRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117db8);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "pay_settings";
        this.LIZLLL = title;
    }
}
