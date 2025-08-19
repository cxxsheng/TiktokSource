package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760502rI;
import X.C03BS;
import X.C805902yc;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrivacyItemRecommendMeToFamiliarRegistry extends AbstractC760502rI {
    public static volatile PrivacyItemRecommendMeToFamiliarRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivacyItemRecommendMeToFamiliarRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyItemRecommendMeToFamiliarRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyItemRecommendMeToFamiliarRegistry();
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

    public PrivacyItemRecommendMeToFamiliarRegistry() {
        String str;
        if (C805902yc.LIZ()) {
            str = "recommend_me_to_familiar";
        } else {
            str = "privacy_item_recommend_me_to_familiar";
        }
        String title = C03BS.LIZ(R.string.__res_0x7f117e37);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = str;
        this.LIZLLL = title;
    }

    @Override // X.AbstractC760502rI, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (!C805902yc.LIZ() && PrivacySettingManager.INSTANCE.isRecUserNewSetting()) {
            return false;
        }
        return true;
    }
}
