package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760502rI;
import X.C03BS;
import X.C805902yc;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrivacyItemAppearInOthersListRegistry extends AbstractC760502rI {
    public static volatile PrivacyItemAppearInOthersListRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivacyItemAppearInOthersListRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyItemAppearInOthersListRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyItemAppearInOthersListRegistry();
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

    public PrivacyItemAppearInOthersListRegistry() {
        String str;
        if (C805902yc.LIZ()) {
            str = "appear_in_others_list";
        } else {
            str = "privacy_item_appear_in_others_list";
        }
        String title = C03BS.LIZ(R.string.__res_0x7f117dfd);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = str;
        this.LIZLLL = title;
    }
}
