package com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.config;

import X.C1760700voH;
import X.C19LK;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("main_feed_bottom_btn_exit_control")
/* loaded from: classes40.dex */
public final class MainFeedBottomBtnExitControl {
    public static final MainFeedBottomBtnExitControl INSTANCE = new MainFeedBottomBtnExitControl();

    @Group
    public static final C19LK DEFAULT = new C19LK(new C1760700voH(5, 5, 5), new C1760700voH(5, 5, 5), new C1760700voH(5, 5, 5));

    public final C19LK getDEFAULT() {
        return DEFAULT;
    }
}
