package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("cover_tools_recommend_cover_opt")
/* loaded from: classes.dex */
public final class CoverToolsExperienceRecommendOpt {

    @Group(isDefault = true, value = "线上")
    public static final boolean DEFAULT = false;
    public static final CoverToolsExperienceRecommendOpt INSTANCE = new CoverToolsExperienceRecommendOpt();

    public final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "cover_tools_recommend_cover_opt", 31744, false);
    }
}
