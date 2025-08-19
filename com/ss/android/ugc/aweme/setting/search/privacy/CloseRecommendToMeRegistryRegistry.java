package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760802rL;
import X.C805902yc;
import com.ss.android.ugc.aweme.privacy.exp.CloseRecommendPageSettings;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CloseRecommendToMeRegistryRegistry extends AbstractC760802rL {
    public static volatile CloseRecommendToMeRegistryRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static CloseRecommendToMeRegistryRegistry LJI() {
        if (LJ == null) {
            synchronized (CloseRecommendToMeRegistryRegistry.class) {
                if (LJ == null) {
                    LJ = new CloseRecommendToMeRegistryRegistry();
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

    public CloseRecommendToMeRegistryRegistry() {
        String title = CloseRecommendPageSettings.LIZIZ();
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "privacy_item_close_recommend_to_me";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC760802rL, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!C805902yc.LIZ() && PrivacySettingManager.INSTANCE.isRecUserNewSetting()) {
            return true;
        }
        return false;
    }
}
