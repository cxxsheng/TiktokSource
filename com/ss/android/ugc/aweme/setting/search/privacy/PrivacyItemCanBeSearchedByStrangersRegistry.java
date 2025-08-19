package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760502rI;
import X.C03BS;
import X.C205139158s;
import X.C805902yc;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes12.dex */
public final class PrivacyItemCanBeSearchedByStrangersRegistry extends AbstractC760502rI {
    public static volatile PrivacyItemCanBeSearchedByStrangersRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivacyItemCanBeSearchedByStrangersRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyItemCanBeSearchedByStrangersRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyItemCanBeSearchedByStrangersRegistry();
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

    @Override // X.AbstractC760502rI, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C205139158s.LIZIZ.LJJII();
    }

    public PrivacyItemCanBeSearchedByStrangersRegistry() {
        String str;
        if (C805902yc.LIZ()) {
            str = "can_be_searched_by_strangers";
        } else {
            str = "privacy_item_can_be_searched_by_strangers";
        }
        this.LIZJ = str;
        String stringValue = SettingsManager.getInstance().getStringValue("can_be_searched_by_not_follow_title", "");
        this.LIZLLL = (stringValue == null || stringValue.length() == 0) ? C03BS.LIZ(R.string.__res_0x7f117e06) : stringValue;
    }
}
