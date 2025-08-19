package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("music_cover_opt_freq_switch")
/* loaded from: classes.dex */
public final class MusicCoverOptFreqSwitch {
    public static final MusicCoverOptFreqSwitch INSTANCE = new MusicCoverOptFreqSwitch();

    @Group(isDefault = true, value = "关闭")
    public static final boolean OFF = false;

    @Group("打开")
    public static final boolean ON = true;

    @JvmStatic
    public static final boolean isOpen() {
        return ABManager.getInstance().getBooleanValue(true, "music_cover_opt_freq_switch", 31744, false);
    }
}
