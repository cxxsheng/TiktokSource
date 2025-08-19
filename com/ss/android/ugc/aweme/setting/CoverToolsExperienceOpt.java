package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("cover_tools_edit_cover_opt")
/* loaded from: classes11.dex */
public final class CoverToolsExperienceOpt {

    @Group(isDefault = true, value = "线上")
    public static final boolean DEFAULT = false;
    public static final CoverToolsExperienceOpt INSTANCE = new CoverToolsExperienceOpt();

    public final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "cover_tools_edit_cover_opt", 31744, false);
    }
}
