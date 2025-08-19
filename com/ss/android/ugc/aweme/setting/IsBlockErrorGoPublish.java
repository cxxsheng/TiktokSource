package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("is_block_error_go_publish")
/* loaded from: classes.dex */
public final class IsBlockErrorGoPublish {

    @Group
    public static final boolean ENABLE = false;
    public static final IsBlockErrorGoPublish INSTANCE = new IsBlockErrorGoPublish();

    public final boolean getENABLE() {
        return ENABLE;
    }
}
