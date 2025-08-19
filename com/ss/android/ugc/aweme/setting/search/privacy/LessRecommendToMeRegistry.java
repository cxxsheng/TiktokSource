package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.C03BS;
import X.C805902yc;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.exp.CloseRecommendPageSettings;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LessRecommendToMeRegistry extends AbstractC760702rK {
    public static volatile LessRecommendToMeRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static LessRecommendToMeRegistry LJI() {
        if (LJ == null) {
            synchronized (LessRecommendToMeRegistry.class) {
                if (LJ == null) {
                    LJ = new LessRecommendToMeRegistry();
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
        if (!C805902yc.LIZ() && PrivacySettingManager.INSTANCE.isHideDecreaseForSetting()) {
            return false;
        }
        return true;
    }

    public LessRecommendToMeRegistry() {
        String title;
        if (C805902yc.LIZ()) {
            title = CloseRecommendPageSettings.LIZIZ();
        } else {
            title = C03BS.LIZ(R.string.__res_0x7f117e38);
        }
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "less_recommend_to_me";
        this.LIZLLL = title;
    }
}
