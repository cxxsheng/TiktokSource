package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("music_cover_opt_switch")
/* loaded from: classes.dex */
public final class MusicCoverOptSwitch {
    public static final MusicCoverOptSwitch INSTANCE = new MusicCoverOptSwitch();

    @Group(isDefault = true, value = "关闭")
    public static final boolean OFF = false;

    @Group("开启")
    public static final boolean ON = true;

    @JvmStatic
    public static final boolean isOpen() {
        return ABManager.getInstance().getBooleanValue(true, "music_cover_opt_switch", 31744, false);
    }
}
