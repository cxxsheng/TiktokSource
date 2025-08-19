package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("life_video_desc_edit_not_mask_poi")
/* loaded from: classes11.dex */
public final class PublishPoiMaskOptExperiment {

    @Group(isDefault = true, value = "线上样式")
    public static final int DEFAULT = 0;

    @Group("蒙层不盖住Poi")
    public static final int ENABLE = 1;
    public static final PublishPoiMaskOptExperiment INSTANCE = new PublishPoiMaskOptExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(358));

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final boolean isHit() {
        if (getValue() == 1) {
            return true;
        }
        return false;
    }
}
