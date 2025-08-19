package com.ss.android.ugc.aweme.setting.model.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("contains_key_with_lruEntries")
/* loaded from: classes.dex */
public interface ABContainsKeyWithLruEntries {

    @Group("对照组")
    public static final boolean DISABLED = false;

    @Group(isDefault = true, value = "是否使用LruEntries来判断是否ContainsKey")
    public static final boolean ENABLED = true;
}
