package com.bytedance.im.core.customer_box.manager;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxVersionRangerFactory extends MultiInstanceBaseObject {
    public final ConcurrentHashMap<BusinessBoxType, BoxVersionRangeManager> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxVersionRangerFactory(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentHashMap<>();
    }

    public final BoxVersionRangeManager g3(BusinessBoxType boxType) {
        BoxVersionRangeManager boxVersionRangeManagerPutIfAbsent;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        ConcurrentHashMap<BusinessBoxType, BoxVersionRangeManager> concurrentHashMap = this.a;
        BoxVersionRangeManager boxVersionRangeManager = concurrentHashMap.get(boxType);
        if (boxVersionRangeManager == null && (boxVersionRangeManagerPutIfAbsent = concurrentHashMap.putIfAbsent(boxType, (boxVersionRangeManager = new BoxVersionRangeManager(this.imSdkContext, boxType)))) != null) {
            boxVersionRangeManager = boxVersionRangeManagerPutIfAbsent;
        }
        return boxVersionRangeManager;
    }
}
