package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("publish_video_title_opt")
/* loaded from: classes11.dex */
public final class PublishVideoTitleExperiment {

    @Group(isDefault = true, value = "线上样式")
    public static final int DEFAULT = 0;

    @Group("标题/正文拆分，都为选填")
    public static final int GROUP_1 = 1;

    @Group("标题/正文拆分，都为选填。但是只有视频大于1min才有入口")
    public static final int GROUP_2 = 2;
    public static final PublishVideoTitleExperiment INSTANCE = new PublishVideoTitleExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(359));

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final boolean isEnterAlwaysShow() {
        if (getValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isEnterShowOnlyDurationMore1Min() {
        if (getValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isOpen() {
        if (getValue() != 0) {
            return true;
        }
        return false;
    }
}
