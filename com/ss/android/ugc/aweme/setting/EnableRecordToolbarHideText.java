package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("tools_record_toolbar_can_hide_text")
/* loaded from: classes9.dex */
public final class EnableRecordToolbarHideText {
    public static final EnableRecordToolbarHideText INSTANCE = new EnableRecordToolbarHideText();

    @Group(isDefault = true, value = "隐藏")
    public static final boolean support = true;

    public final boolean getSupport() {
        return support;
    }

    public final boolean supportHide() {
        return SettingsManager.getInstance().getBooleanValue("tools_record_toolbar_can_hide_text", true);
    }
}
