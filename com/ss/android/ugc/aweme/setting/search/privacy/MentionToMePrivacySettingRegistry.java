package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC761102rO;
import X.C03BS;
import X.C2397761Imx;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.model.MentionToMeControl;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MentionToMePrivacySettingRegistry extends AbstractC761102rO {
    public static volatile MentionToMePrivacySettingRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static MentionToMePrivacySettingRegistry LJI() {
        if (LJ == null) {
            synchronized (MentionToMePrivacySettingRegistry.class) {
                if (LJ == null) {
                    LJ = new MentionToMePrivacySettingRegistry();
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

    public MentionToMePrivacySettingRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117f72);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "mention_to_me_control";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC761102rO, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        MentionToMeControl mentionToMeControlLLLLLLIL;
        PushSettings pushSettingsCache = C2397761Imx.LIZIZ.getPushSettingsCache();
        if (pushSettingsCache != null && (mentionToMeControlLLLLLLIL = pushSettingsCache.LLLLLLIL()) != null) {
            return mentionToMeControlLLLLLLIL.LIZIZ();
        }
        return false;
    }
}
