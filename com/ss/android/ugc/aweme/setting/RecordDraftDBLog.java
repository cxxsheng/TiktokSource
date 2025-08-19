package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("record_draft_db_log")
/* loaded from: classes.dex */
public final class RecordDraftDBLog {
    public static final RecordDraftDBLog INSTANCE = new RecordDraftDBLog();

    @Group(isDefault = true, value = "record log by default")
    public static final boolean ENABLED = true;

    public final boolean getENABLED() {
        return ENABLED;
    }

    public final boolean isEnabled() {
        return SettingsManager.getInstance().getBooleanValue("record_draft_db_log", true);
    }
}
