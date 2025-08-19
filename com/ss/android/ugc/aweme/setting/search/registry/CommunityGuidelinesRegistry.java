package com.ss.android.ugc.aweme.setting.search.registry;

import X.C03BL;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommunityGuidelinesRegistry extends C03BL {
    public static volatile CommunityGuidelinesRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static CommunityGuidelinesRegistry LJI() {
        if (LJ == null) {
            synchronized (CommunityGuidelinesRegistry.class) {
                if (LJ == null) {
                    LJ = new CommunityGuidelinesRegistry();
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

    public CommunityGuidelinesRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117c60);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "community_guidelines";
        this.LIZLLL = title;
    }
}
