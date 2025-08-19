package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ab_anchor_setting")
/* loaded from: classes.dex */
public interface ABAnchorSetting {

    @Group
    public static final int VALUE = 0;

    /* renamed from: com.ss.android.ugc.aweme.setting.ABAnchorSetting$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int getValue() {
            return SettingsManager.getInstance().getIntValue("ab_anchor_setting", 0);
        }
    }
}
