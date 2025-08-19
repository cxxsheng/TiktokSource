package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("mob_check_settings")
/* loaded from: classes.dex */
public interface MobCheckSettings {

    @Group(isDefault = true, value = "开启")
    public static final int OPEN = 1;

    /* renamed from: com.ss.android.ugc.aweme.setting.MobCheckSettings$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean isOpen() {
            if (SettingsManager.getInstance().getIntValue("mob_check_settings", 1) == 1) {
                return true;
            }
            return false;
        }
    }
}
