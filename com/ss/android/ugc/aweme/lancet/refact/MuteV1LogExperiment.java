package com.ss.android.ugc.aweme.lancet.refact;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("mute_v1_log")
/* loaded from: classes.dex */
public interface MuteV1LogExperiment {

    @Group("过滤")
    public static final boolean MUTE = true;

    @Group(isDefault = true, value = "正常")
    public static final boolean REPORT = false;
}
