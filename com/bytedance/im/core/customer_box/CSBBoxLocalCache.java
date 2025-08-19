package com.bytedance.im.core.customer_box;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBBox;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBBoxLocalCache extends MultiInstanceBaseObject {
    public final BusinessBoxType a;
    public volatile CSBBox b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBBoxLocalCache(IMSdkContext context, BusinessBoxType boxType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        this.a = boxType;
    }
}
