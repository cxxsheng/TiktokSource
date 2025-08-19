package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrivacyPolicyRegistry extends C03BL {
    public static volatile PrivacyPolicyRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivacyPolicyRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyPolicyRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyPolicyRegistry();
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

    public PrivacyPolicyRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117c5f);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "privacy_policy";
        this.LIZLLL = title;
    }
}
