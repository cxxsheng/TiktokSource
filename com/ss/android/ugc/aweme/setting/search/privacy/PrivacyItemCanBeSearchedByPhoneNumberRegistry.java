package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760502rI;
import X.C0W1L;
import X.C805902yc;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.privacy.findmyway.phonenumber.CanBeSearchedByPhoneNumberUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrivacyItemCanBeSearchedByPhoneNumberRegistry extends AbstractC760502rI {
    public static volatile PrivacyItemCanBeSearchedByPhoneNumberRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivacyItemCanBeSearchedByPhoneNumberRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyItemCanBeSearchedByPhoneNumberRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyItemCanBeSearchedByPhoneNumberRegistry();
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

    public PrivacyItemCanBeSearchedByPhoneNumberRegistry() {
        String str;
        if (C805902yc.LIZ()) {
            str = "can_be_searched_by_phone_number";
        } else {
            str = "privacy_item_can_be_searched_by_phone_number";
        }
        String title = C0W1L.LIZIZ;
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = str;
        this.LIZLLL = title;
    }

    @Override // X.AbstractC760502rI, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        boolean zLIZ = CanBeSearchedByPhoneNumberUtils.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("can search: ");
        sb.append(zLIZ);
        CanBeSearchedByPhoneNumberUtils.LIZIZ(StringBuilderCache.release(sb));
        return zLIZ;
    }
}
