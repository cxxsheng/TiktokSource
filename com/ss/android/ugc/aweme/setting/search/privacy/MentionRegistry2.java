package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import X.C2397761Imx;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.model.MentionToMeControl;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MentionRegistry2 extends AbstractC760202rF {
    public static volatile MentionRegistry2 LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static MentionRegistry2 LJI() {
        if (LJFF == null) {
            synchronized (MentionRegistry2.class) {
                if (LJFF == null) {
                    LJFF = new MentionRegistry2();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public MentionRegistry2() {
        String title = C03BS.LIZ(R.string.__res_0x7f117e25);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "mention_permission";
        this.LIZLLL = title;
        this.LJ = "aweme://privacy/setting?sub_page=mention_permission";
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        MentionToMeControl mentionToMeControlLLLLLLIL;
        PushSettings pushSettingsCache = C2397761Imx.LIZIZ.getPushSettingsCache();
        if (pushSettingsCache == null || (mentionToMeControlLLLLLLIL = pushSettingsCache.LLLLLLIL()) == null || !mentionToMeControlLLLLLLIL.LIZIZ()) {
            return false;
        }
        return true;
    }
}
