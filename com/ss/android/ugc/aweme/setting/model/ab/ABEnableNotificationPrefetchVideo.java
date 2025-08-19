package com.ss.android.ugc.aweme.setting.model.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("enable_notification_prefetch_video")
/* loaded from: classes.dex */
public interface ABEnableNotificationPrefetchVideo {

    @Group(isDefault = true, value = "不需要预加载")
    public static final int VALUE_0 = 0;

    @Group("需要预加载")
    public static final int VALUE_1 = 1;
}
