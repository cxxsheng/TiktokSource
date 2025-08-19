package com.ss.android.ugc.aweme.setting.model.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("is_replace_aweme_manager_with_lrucache")
/* loaded from: classes.dex */
public interface ABIsReplaceAwemeManagerWithLrucache {

    @Group("对照组")
    public static final boolean DISABLED = false;

    @Group(isDefault = true, value = "是否替换AwemeManager的缓存机制")
    public static final boolean ENABLED = true;
}
