package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("publish_local_recommend_cover_opt")
/* loaded from: classes10.dex */
public final class RecommendCoverLocalExperiment {

    @Group(isDefault = true, value = "服务端算法")
    public static final int DEFAULT = 0;
    public static final RecommendCoverLocalExperiment INSTANCE = new RecommendCoverLocalExperiment();

    @Group("本地算法")
    public static final int OPEN = 1;

    @JvmStatic
    public static final int getValue() {
        return ABManager.getInstance().getIntValue(true, "publish_local_recommend_cover_opt", 31744, 0);
    }

    public final boolean isOpen() {
        if (getValue() == 1) {
            return true;
        }
        return false;
    }
}
