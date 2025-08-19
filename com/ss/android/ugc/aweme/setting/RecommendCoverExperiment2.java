package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("publish_recommend_cover_opt")
/* loaded from: classes11.dex */
public final class RecommendCoverExperiment2 {

    @Group(isDefault = true, value = "线上样式")
    public static final int DEFAULT = 0;

    @Group("多个推荐封面, 裁剪位置信息，默认定位推荐帧")
    public static final int GROUP_2 = 2;
    public static final RecommendCoverExperiment2 INSTANCE = new RecommendCoverExperiment2();

    @JvmStatic
    public static final int getValue() {
        return ABManager.getInstance().getIntValue(true, "publish_recommend_cover_opt", 31744, 0);
    }

    public final boolean isOpen() {
        if (getValue() == 2) {
            return true;
        }
        return false;
    }
}
