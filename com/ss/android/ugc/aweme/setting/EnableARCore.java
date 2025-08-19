package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("enable_arcore")
/* loaded from: classes.dex */
public final class EnableARCore {
    public static final EnableARCore INSTANCE = new EnableARCore();

    @Group(isDefault = true, value = "false 不开启")
    public static final boolean OPTIOIN_FALSE = false;

    public static /* synthetic */ void getOPTIOIN_TRUE$annotations() {
    }

    @JvmStatic
    public static final boolean getValue() {
        return SettingsManager.getInstance().getBooleanValue("enable_arcore", false);
    }
}
