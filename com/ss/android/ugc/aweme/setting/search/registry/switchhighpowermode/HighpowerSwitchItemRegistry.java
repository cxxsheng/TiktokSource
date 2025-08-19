package com.ss.android.ugc.aweme.setting.search.registry.switchhighpowermode;

import X.AbstractC759702rA;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HighpowerSwitchItemRegistry extends AbstractC759702rA {
    public static volatile HighpowerSwitchItemRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static HighpowerSwitchItemRegistry LJI() {
        if (LJFF == null) {
            synchronized (HighpowerSwitchItemRegistry.class) {
                if (LJFF == null) {
                    LJFF = new HighpowerSwitchItemRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC759702rA, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public HighpowerSwitchItemRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117cd4);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "highpower_switch_item";
        this.LIZLLL = title;
        this.LJ = "highpower_switch";
    }
}
