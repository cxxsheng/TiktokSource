package com.bytedance.im.core.utils.aggregation;

import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CustomizeAggregation extends BaseAggregation {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomizeAggregation(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
