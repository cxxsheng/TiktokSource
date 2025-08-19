package com.bytedance.im.core.internal;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NetworkDetector extends MultiInstanceBaseObject {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkDetector(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
