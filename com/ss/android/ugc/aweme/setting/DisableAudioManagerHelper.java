package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("disable_audio_manager_helper")
/* loaded from: classes.dex */
public final class DisableAudioManagerHelper {

    @Group(isDefault = true, value = "关闭")
    public static final boolean CLOSE = false;

    @Group("开启")
    public static final boolean OPEN = true;
    public static final DisableAudioManagerHelper INSTANCE = new DisableAudioManagerHelper();
    public static final boolean value = ABManager.getInstance().getBooleanValue(true, "disable_audio_manager_helper", 31744, false);

    @JvmStatic
    public static final boolean isOpen() {
        if (true == value) {
            return true;
        }
        return false;
    }
}
