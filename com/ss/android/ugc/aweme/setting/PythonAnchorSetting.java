package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("python_anchor_setting")
/* loaded from: classes.dex */
public interface PythonAnchorSetting {

    @Group
    public static final int VALUE = 0;

    /* renamed from: com.ss.android.ugc.aweme.setting.PythonAnchorSetting$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int getValue() {
            return SettingsManager.getInstance().getIntValue("python_anchor_setting", 0);
        }
    }
}
