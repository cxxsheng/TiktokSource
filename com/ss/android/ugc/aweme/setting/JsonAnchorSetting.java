package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("json_anchor_setting")
/* loaded from: classes.dex */
public interface JsonAnchorSetting {

    @Group
    public static final int VALUE = 0;

    /* renamed from: com.ss.android.ugc.aweme.setting.JsonAnchorSetting$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int getValue() {
            return SettingsManager.getInstance().getIntValue("json_anchor_setting", 0);
        }
    }
}
