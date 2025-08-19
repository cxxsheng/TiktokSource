package com.ss.android.ugc.aweme.ug.guide.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey(clientExperiment = true, exposure = true, value = "swipe_up_guide_display_exp_202403_douyin")
/* loaded from: classes44.dex */
public final class SwipeUpGuideDisplayExp202403Douyin implements ISwipeUpGuideDisplayExp202403 {
    public static volatile SwipeUpGuideDisplayExp202403Douyin LIZ;

    public static SwipeUpGuideDisplayExp202403Douyin LIZ() {
        if (LIZ == null) {
            synchronized (SwipeUpGuideDisplayExp202403Douyin.class) {
                if (LIZ == null) {
                    LIZ = new SwipeUpGuideDisplayExp202403Douyin();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ug.guide.exp.ISwipeUpGuideDisplayExp202403
    public final boolean canShow() {
        if (ABManager.getInstance().getIntValue(true, "swipe_up_guide_display_exp_202403_douyin", ClientExpManager.swipe_up_guide_display_exp_202403_douyin()) == 0) {
            return true;
        }
        return false;
    }
}
