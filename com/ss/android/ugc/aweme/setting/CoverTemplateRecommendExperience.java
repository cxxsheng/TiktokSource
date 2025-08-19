package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("recommend_cover_template_opt")
/* loaded from: classes11.dex */
public final class CoverTemplateRecommendExperience {

    @Group(isDefault = true, value = "线上")
    public static final int DEFAULT = 0;
    public static final CoverTemplateRecommendExperience INSTANCE = new CoverTemplateRecommendExperience();

    public final boolean enable() {
        if (ABManager.getInstance().getIntValue(true, "recommend_cover_template_opt", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
