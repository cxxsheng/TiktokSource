package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CollectRegistry extends AbstractC760202rF {
    public static volatile CollectRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static CollectRegistry LJI() {
        if (LJFF == null) {
            synchronized (CollectRegistry.class) {
                if (LJFF == null) {
                    LJFF = new CollectRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return true;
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

    public CollectRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b93);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "collect";
        this.LIZLLL = title;
        this.LJ = "aweme://privacy/setting?sub_page=collect";
    }
}
