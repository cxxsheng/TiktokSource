package com.ss.android.ugc.aweme.setting.model.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("star_atlas_cooperation_entry_open")
/* loaded from: classes.dex */
public interface ABStarAtlasCooperationEntryOpen {

    @Group(isDefault = true, value = "关闭个人主页星图链接")
    public static final boolean DISABLED = false;

    @Group("显示个人主页星图链接")
    public static final boolean ENABLED = true;
}
