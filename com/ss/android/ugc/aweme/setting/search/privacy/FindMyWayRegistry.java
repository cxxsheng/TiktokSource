package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FindMyWayRegistry extends AbstractC760702rK {
    public static volatile FindMyWayRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static FindMyWayRegistry LJI() {
        if (LJFF == null) {
            synchronized (FindMyWayRegistry.class) {
                if (LJFF == null) {
                    LJFF = new FindMyWayRegistry();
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

    public FindMyWayRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e12);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "find_my_way";
        this.LIZLLL = title;
        this.LJ = "//setting/find_me";
    }
}
