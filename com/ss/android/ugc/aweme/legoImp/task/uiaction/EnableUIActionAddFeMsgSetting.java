package com.ss.android.ugc.aweme.legoImp.task.uiaction;

import X.C385001Uv;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_ui_action_add_fe_msg")
/* loaded from: classes.dex */
public final class EnableUIActionAddFeMsgSetting {
    public static final boolean enable;

    static {
        new EnableUIActionAddFeMsgSetting();
        enable = C385001Uv.LJ("ab_repo_cold_boot").LIZ("enable_ui_action_add_fe_msg", "com/ss/android/ugc/aweme/legoImp/task/uiaction/EnableUIActionAddFeMsgSetting", "ExpGroup2", false);
    }
}
