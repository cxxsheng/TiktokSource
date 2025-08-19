package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("publish_video_cover_editor_interaction_refactor")
/* loaded from: classes11.dex */
public final class CoverFusionExperiment {

    @Group(isDefault = true, value = "线上")
    public static final int DEFAULT = 0;

    @Group("封面融合")
    public static final int ENABLE = 1;
    public static final CoverFusionExperiment INSTANCE = new CoverFusionExperiment();
    public static boolean isVideoType;

    public final boolean coverEditEnable() {
        if (enable() && isVideoType) {
            return true;
        }
        return false;
    }

    public final boolean enable() {
        if (ABManager.getInstance().getIntValue(true, "publish_video_cover_editor_interaction_refactor", 31744, 0) > 0) {
            return true;
        }
        return false;
    }

    public final void setIsVideoType(boolean z) {
        isVideoType = z;
    }
}
