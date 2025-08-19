package com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.config;

import X.C1098510eaE;
import X.C19LL;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("main_feed_bottom_btn_freq_control")
/* loaded from: classes40.dex */
public final class MainFeedBottomBtnFreqControl {
    public static final MainFeedBottomBtnFreqControl INSTANCE = new MainFeedBottomBtnFreqControl();

    @Group
    public static final C19LL DEFAULT = new C19LL(new C1098510eaE(6, 2), new C1098510eaE(6, 2), new C1098510eaE(6, 2));

    public final C19LL getDEFAULT() {
        return DEFAULT;
    }
}
