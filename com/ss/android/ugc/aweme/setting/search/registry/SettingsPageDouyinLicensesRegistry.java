package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SettingsPageDouyinLicensesRegistry extends C03BL {
    public static volatile SettingsPageDouyinLicensesRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SettingsPageDouyinLicensesRegistry LJI() {
        if (LJ == null) {
            synchronized (SettingsPageDouyinLicensesRegistry.class) {
                if (LJ == null) {
                    LJ = new SettingsPageDouyinLicensesRegistry();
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

    public SettingsPageDouyinLicensesRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117c5e);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "settings_page_douyin_licenses";
        this.LIZLLL = title;
    }
}
