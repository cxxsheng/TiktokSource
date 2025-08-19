package com.ss.android.ugc.aweme.bigcard.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("familiar_feed_mate_card_text_settings")
/* loaded from: classes33.dex */
public final class FamiliarFeedMateCardTextSettings {
    public static final FamiliarFeedMateCardTextSettings INSTANCE = new FamiliarFeedMateCardTextSettings();

    @Group
    public static final FamiliarFeedRecBtnConfig DEFAULT = new FamiliarFeedRecBtnConfig("关注", "回关", "加朋友", "忽略", "暂不添加", "上滑继续查看更多内容");

    public final FamiliarFeedRecBtnConfig getDEFAULT() {
        return DEFAULT;
    }

    public final FamiliarFeedRecBtnConfig get() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            FamiliarFeedRecBtnConfig familiarFeedRecBtnConfig = DEFAULT;
            FamiliarFeedRecBtnConfig familiarFeedRecBtnConfig2 = (FamiliarFeedRecBtnConfig) settingsManager.getValueSafely("familiar_feed_mate_card_text_settings", FamiliarFeedRecBtnConfig.class, familiarFeedRecBtnConfig);
            if (familiarFeedRecBtnConfig2 != null) {
                return familiarFeedRecBtnConfig2;
            }
            return familiarFeedRecBtnConfig;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.big.exp1.FamiliarFeedMateCardTextSettings", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
