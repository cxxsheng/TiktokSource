package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("mock_effect_platform_on_draft_restore")
/* loaded from: classes.dex */
public final class MockEffectPlatformOnDraftRestore {
    public static final MockEffectPlatformOnDraftRestore INSTANCE = new MockEffectPlatformOnDraftRestore();

    @Group
    public static final boolean VALUE = false;

    @JvmStatic
    public static final boolean enable() {
        return false;
    }

    public final boolean getVALUE() {
        return VALUE;
    }
}
