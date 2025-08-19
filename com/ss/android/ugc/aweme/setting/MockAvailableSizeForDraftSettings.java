package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("mock_available_size_for_draft")
/* loaded from: classes2.dex */
public final class MockAvailableSizeForDraftSettings {
    public static final MockAvailableSizeForDraftSettings INSTANCE = new MockAvailableSizeForDraftSettings();

    @Group
    public static final long VALUE = Long.MAX_VALUE;

    @JvmStatic
    public static final long getValue() {
        return Long.MAX_VALUE;
    }

    public final long getVALUE() {
        return VALUE;
    }
}
