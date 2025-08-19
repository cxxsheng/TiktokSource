package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("music_cover_skip_aweme_check")
/* loaded from: classes.dex */
public final class MusicCoverOptSkipAwemeCheck {
    public static final MusicCoverOptSkipAwemeCheck INSTANCE = new MusicCoverOptSkipAwemeCheck();

    @Group(isDefault = true, value = "不跳过")
    public static final boolean NOT_SKIP = true;

    @Group("跳过")
    public static final boolean SKIP = false;

    @JvmStatic
    public static final boolean canSkip() {
        return ABManager.getInstance().getBooleanValue(true, "music_cover_skip_aweme_check", 31744, true);
    }
}
