package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BO;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchLargeModeRegistry extends C03BO {
    public static volatile SwitchLargeModeRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchLargeModeRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchLargeModeRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchLargeModeRegistry();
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

    public SwitchLargeModeRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d3b);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_large_mode";
        this.LIZLLL = title;
    }
}
