package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC761102rO;
import X.C03BS;
import X.C8285035k;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrivacyMentionTabManageRegistry extends AbstractC761102rO {
    public static volatile PrivacyMentionTabManageRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static PrivacyMentionTabManageRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyMentionTabManageRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyMentionTabManageRegistry();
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

    @Override // X.AbstractC761102rO, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return C8285035k.LIZ();
    }

    public PrivacyMentionTabManageRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117ea4);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "privacy_mention_tab_manage";
        this.LIZLLL = title;
    }
}
