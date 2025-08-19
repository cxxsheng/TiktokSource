package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import X.C0W1N;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EntertainmentRegistry extends AbstractC760202rF {
    public static volatile EntertainmentRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static EntertainmentRegistry LJI() {
        if (LJFF == null) {
            synchronized (EntertainmentRegistry.class) {
                if (LJFF == null) {
                    LJFF = new EntertainmentRegistry();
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
        if (C0W1N.LIZIZ.LIZ(0, "entertainment_tab") == 0) {
            return false;
        }
        return true;
    }

    public EntertainmentRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d41);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "entertainment";
        this.LIZLLL = title;
        this.LJ = "aweme://privacy/setting?sub_page=entertainment";
    }
}
