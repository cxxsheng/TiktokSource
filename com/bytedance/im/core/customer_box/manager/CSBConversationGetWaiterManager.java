package com.bytedance.im.core.customer_box.manager;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBConversationGetWaiterManager extends MultiInstanceBaseObject {
    public final ConcurrentHashMap<BusinessBoxType, GettingWaiter> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBConversationGetWaiterManager(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentHashMap<>();
    }
}
