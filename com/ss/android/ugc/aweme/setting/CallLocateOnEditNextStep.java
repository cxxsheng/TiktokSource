package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("call_locate_on_edit_next_step")
/* loaded from: classes.dex */
public final class CallLocateOnEditNextStep {

    @Group("")
    public static final boolean DEFAULT = false;
    public static final CallLocateOnEditNextStep INSTANCE = new CallLocateOnEditNextStep();

    @JvmStatic
    public static final boolean isEnable() {
        return SettingsManager.getInstance().getBooleanValue("call_locate_on_edit_next_step", false);
    }
}
