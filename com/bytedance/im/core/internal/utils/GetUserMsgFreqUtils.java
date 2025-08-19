package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetUserMsgFreqUtils extends MultiInstanceBaseObject {
    public volatile long a;
    public volatile boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserMsgFreqUtils(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }
}
