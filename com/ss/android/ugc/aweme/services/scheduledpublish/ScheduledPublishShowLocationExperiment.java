package com.ss.android.ugc.aweme.services.scheduledpublish;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("scheduled_publish_item_show_location")
/* loaded from: classes11.dex */
public final class ScheduledPublishShowLocationExperiment {

    @Group(isDefault = true, value = "线上")
    public static final int DEFAULT = 0;

    @Group("有定时功能")
    public static final int GROUP_1 = 1;

    @Group("有定时功能，且万粉在发布一级页面")
    public static final int GROUP_2 = 2;
    public static final ScheduledPublishShowLocationExperiment INSTANCE = new ScheduledPublishShowLocationExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(341));

    public final boolean enableShow() {
        if (getValue() == 1 || getValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean enableShowPublishPage() {
        if (getValue() == 2) {
            return true;
        }
        return false;
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
