package com.ss.android.ugc.aweme.longvideoplus.feed.utils.mob;

import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class BaseInfoEvent extends CommonMetricsEvent<BaseInfoEvent> {
    public String LJJJJZ;
    public String LJJJJZI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInfoEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
