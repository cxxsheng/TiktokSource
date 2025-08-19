package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BO;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchElderModeRegistry extends C03BO {
    public static volatile SwitchElderModeRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchElderModeRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchElderModeRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchElderModeRegistry();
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

    public SwitchElderModeRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117c68);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_elder_mode";
        this.LIZLLL = title;
    }
}
