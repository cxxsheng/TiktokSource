package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760502rI;
import X.C1IB2;
import X.C805902yc;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrivacyItemCanBeSearchedByShareRegistry extends AbstractC760502rI {
    public static volatile PrivacyItemCanBeSearchedByShareRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivacyItemCanBeSearchedByShareRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyItemCanBeSearchedByShareRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyItemCanBeSearchedByShareRegistry();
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

    public PrivacyItemCanBeSearchedByShareRegistry() {
        String str;
        if (C805902yc.LIZ()) {
            str = "can_be_searched_by_share";
        } else {
            str = "privacy_item_can_be_searched_by_share";
        }
        String title = C1IB2.LIZ;
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = str;
        this.LIZLLL = title;
    }
}
