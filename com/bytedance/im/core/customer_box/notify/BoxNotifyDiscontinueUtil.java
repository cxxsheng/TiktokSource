package com.bytedance.im.core.customer_box.notify;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxNotifyDiscontinueUtil extends BoxBaseNotifyUtils {
    public final ConcurrentHashMap<BusinessBoxType, Integer> b;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.customer_box.notify.BoxBaseNotifyUtils
    public final void h3(BusinessBoxType boxType, NewCSBMessageNotify notify) {
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(notify, "notify");
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxNotifyDiscontinueUtil(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ConcurrentHashMap<>();
    }
}
