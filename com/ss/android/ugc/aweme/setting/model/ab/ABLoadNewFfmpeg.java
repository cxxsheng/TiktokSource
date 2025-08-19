package com.ss.android.ugc.aweme.setting.model.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("load_new_ffmpeg")
/* loaded from: classes.dex */
public interface ABLoadNewFfmpeg {

    @Group(isDefault = true, value = "不加载新的ffmpeg")
    public static final boolean DISABLED = false;

    @Group("加载新的ffmpeg")
    public static final boolean ENABLED = true;
}
