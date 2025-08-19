package com.ss.android.ugc.aweme.feed.screenshot_panel.register;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "截屏面板场景")
/* loaded from: classes28.dex */
public final class ScreenshotPanelPopViewTrigger implements Trigger {
    public static final ScreenshotPanelPopViewTrigger LIZ = new ScreenshotPanelPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
