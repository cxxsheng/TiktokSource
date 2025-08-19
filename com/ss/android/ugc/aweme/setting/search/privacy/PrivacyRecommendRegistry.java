package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import X.C2253641D2p;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrivacyRecommendRegistry extends AbstractC760202rF {
    public static volatile PrivacyRecommendRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivacyRecommendRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyRecommendRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyRecommendRegistry();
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

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C2253641D2p.LIZIZ.LJJLIIIJL();
    }

    public PrivacyRecommendRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e34);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "recommend";
        this.LIZLLL = title;
    }
}
