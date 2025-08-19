package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("music_cover_opt_jump_to")
/* loaded from: classes.dex */
public final class MusicCoverOptJumpTo {

    @Group(isDefault = true, value = "对照组，进音详")
    public static final int DETAIL = 0;
    public static final MusicCoverOptJumpTo INSTANCE = new MusicCoverOptJumpTo();

    @Group("实验组，进拍摄")
    public static final int RECORD = 1;

    @JvmStatic
    public static final int get() {
        return ABManager.getInstance().getIntValue(true, "music_cover_opt_jump_to", 31744, 0);
    }
}
