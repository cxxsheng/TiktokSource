package com.bytedance.android.window.shop.home.tab.event;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowLowPriceRecommendEvent extends BaseMetricsEvent2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowLowPriceRecommendEvent(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
