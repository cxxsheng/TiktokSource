package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("customer_anchor_setting")
/* loaded from: classes.dex */
public interface CustomerAnchorSetting {

    @Group
    public static final int VALUE = 0;

    /* renamed from: com.ss.android.ugc.aweme.setting.CustomerAnchorSetting$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int getValue() {
            return SettingsManager.getInstance().getIntValue("customer_anchor_setting", 0);
        }
    }
}
