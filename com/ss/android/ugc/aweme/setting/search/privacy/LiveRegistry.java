package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import X.C805902yc;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveRegistry extends AbstractC760202rF {
    public static volatile LiveRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static LiveRegistry LJI() {
        if (LJFF == null) {
            synchronized (LiveRegistry.class) {
                if (LJFF == null) {
                    LJFF = new LiveRegistry();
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
        return ABManager.getInstance().getBooleanValue(true, "live_linkmic_weak_distribution_enabled", 31744, true);
    }

    public LiveRegistry() {
        int i;
        if (C805902yc.LIZ()) {
            i = R.string.__res_0x7f116c55;
        } else {
            i = R.string.__res_0x7f117d42;
        }
        String title = C03BS.LIZ(i);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "live";
        this.LIZLLL = title;
        this.LJ = "aweme://privacy/setting?sub_page=live";
    }
}
