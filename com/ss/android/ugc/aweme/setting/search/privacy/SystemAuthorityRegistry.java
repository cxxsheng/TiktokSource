package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760602rJ;
import X.C03BS;
import X.C805902yc;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SystemAuthorityRegistry extends AbstractC760602rJ {
    public static volatile SystemAuthorityRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static SystemAuthorityRegistry LJI() {
        if (LJFF == null) {
            synchronized (SystemAuthorityRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SystemAuthorityRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return !C805902yc.LIZ();
    }

    public SystemAuthorityRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e2e);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "system_authority";
        this.LIZLLL = title;
        this.LJ = "aweme://privacy/setting?sub_page=system_authority";
    }
}
