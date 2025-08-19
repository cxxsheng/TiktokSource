package com.bytedance.im.core.customer_box.manager;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxTempVersionManager extends MultiInstanceBaseObject {
    public final ConcurrentHashMap<BusinessBoxType, TempVersionRangeManager.TempVersionRange> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxTempVersionManager(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentHashMap<>();
    }

    public final TempVersionRangeManager.TempVersionRange g3(BusinessBoxType boxType) {
        TempVersionRangeManager.TempVersionRange tempVersionRangePutIfAbsent;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        ConcurrentHashMap<BusinessBoxType, TempVersionRangeManager.TempVersionRange> concurrentHashMap = this.a;
        TempVersionRangeManager.TempVersionRange tempVersionRange = concurrentHashMap.get(boxType);
        if (tempVersionRange == null && (tempVersionRangePutIfAbsent = concurrentHashMap.putIfAbsent(boxType, (tempVersionRange = new TempVersionRangeManager.TempVersionRange(this.imSdkContext)))) != null) {
            tempVersionRange = tempVersionRangePutIfAbsent;
        }
        return tempVersionRange;
    }
}
