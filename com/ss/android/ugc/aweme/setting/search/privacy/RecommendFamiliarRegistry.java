package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760702rK;
import X.C781802uj;
import X.C805902yc;
import com.ss.android.ugc.aweme.privacy.exp.CloseRecommendPageSettings;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecommendFamiliarRegistry extends AbstractC760702rK {
    public static volatile RecommendFamiliarRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static RecommendFamiliarRegistry LJI() {
        if (LJFF == null) {
            synchronized (RecommendFamiliarRegistry.class) {
                if (LJFF == null) {
                    LJFF = new RecommendFamiliarRegistry();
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
        if (!C805902yc.LIZ() && PrivacySettingManager.INSTANCE.isRecUserNewSetting()) {
            return true;
        }
        return false;
    }

    public RecommendFamiliarRegistry() {
        String title = CloseRecommendPageSettings.LIZ(((C781802uj) CloseRecommendPageSettings.LIZIZ.getValue()).LIZJ(), "推荐可能认识的人");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "recommend_familiar";
        this.LIZLLL = title;
        this.LJ = "//recommend/familiar/setting";
    }
}
