package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760802rL;
import X.C781802uj;
import X.C805902yc;
import com.ss.android.ugc.aweme.privacy.exp.CloseRecommendPageSettings;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CloseRecommendToOthersRegistry extends AbstractC760802rL {
    public static volatile CloseRecommendToOthersRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static CloseRecommendToOthersRegistry LJI() {
        if (LJ == null) {
            synchronized (CloseRecommendToOthersRegistry.class) {
                if (LJ == null) {
                    LJ = new CloseRecommendToOthersRegistry();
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

    @Override // X.AbstractC760802rL, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!C805902yc.LIZ() && PrivacySettingManager.INSTANCE.isRecUserNewSetting()) {
            return true;
        }
        return false;
    }

    public CloseRecommendToOthersRegistry() {
        String title = CloseRecommendPageSettings.LIZ(((C781802uj) CloseRecommendPageSettings.LIZIZ.getValue()).LJ(), "把我推荐给可能认识的人");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "privacy_item_close_recommend_to_others";
        this.LIZLLL = title;
    }
}
