package com.bytedance.im.core.customer_box.manager;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GettingWaiter extends MultiInstanceBaseObject {
    public final CopyOnWriteArraySet<String> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GettingWaiter(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new CopyOnWriteArraySet<>();
    }
}
