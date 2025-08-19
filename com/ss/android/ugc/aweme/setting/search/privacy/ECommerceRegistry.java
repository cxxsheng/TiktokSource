package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760602rJ;
import X.C03BS;
import X.C805902yc;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECommerceRegistry extends AbstractC760602rJ {
    public static volatile ECommerceRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static ECommerceRegistry LJI() {
        if (LJFF == null) {
            synchronized (ECommerceRegistry.class) {
                if (LJFF == null) {
                    LJFF = new ECommerceRegistry();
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
        return C805902yc.LIZ();
    }

    public ECommerceRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f116c4e);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "e_commerce";
        this.LIZLLL = title;
        this.LJ = "aweme://privacy/setting?sub_page=e_commerce";
    }
}
