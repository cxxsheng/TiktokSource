package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BO;
import X.C03BS;
import X.C816430Vte;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.degrade.experiment.HPModeEntranceCtrlAB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchHighpowerModeRegistry extends C03BO {
    public static volatile SwitchHighpowerModeRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static SwitchHighpowerModeRegistry LJI() {
        if (LJFF == null) {
            synchronized (SwitchHighpowerModeRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SwitchHighpowerModeRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.C03BM, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        boolean z = C816430Vte.LIZ;
        return ((Boolean) HPModeEntranceCtrlAB.LIZ.getValue()).booleanValue();
    }

    public SwitchHighpowerModeRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117cd4);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_highpower_mode";
        this.LIZLLL = title;
        this.LJ = "//highpower";
    }
}
