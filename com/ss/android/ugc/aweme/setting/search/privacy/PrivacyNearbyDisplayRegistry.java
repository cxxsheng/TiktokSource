package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrivacyNearbyDisplayRegistry extends AbstractC760202rF {
    public static volatile PrivacyNearbyDisplayRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivacyNearbyDisplayRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyNearbyDisplayRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyNearbyDisplayRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public PrivacyNearbyDisplayRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e2b);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "nearby_display";
        this.LIZLLL = title;
    }
}
