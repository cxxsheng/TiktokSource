package com.ss.android.ugc.aweme.ug.guide.exp;

import X.C2386451INk;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey(clientExperiment = true, exposure = true, value = "swipe_up_guide_display_exp_202403_dylite")
/* loaded from: classes49.dex */
public final class SwipeUpGuideDisplayExp202403Dylite implements ISwipeUpGuideDisplayExp202403 {
    public static final C2386451INk Companion = new Object() { // from class: X.1INk
    };

    @Group(isDefault = true, percent = 0.5f, value = "对照组，线上策略", vid = "9930580")
    public static final int DEFAULT = 0;

    @Group(percent = 0.5f, value = "上下滑引导不展示", vid = "9930581")
    public static final int HIDE = 1;

    @Override // com.ss.android.ugc.aweme.ug.guide.exp.ISwipeUpGuideDisplayExp202403
    public boolean canShow() {
        if (ABManager.getInstance().getIntValue(true, "swipe_up_guide_display_exp_202403_dylite", ClientExpManager.swipe_up_guide_display_exp_202403_dylite()) == 0) {
            return true;
        }
        return false;
    }
}
