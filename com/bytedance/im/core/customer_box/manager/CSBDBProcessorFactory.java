package com.bytedance.im.core.customer_box.manager;

import com.bytedance.im.core.customer_box.db.CSBoxDbProcessor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBDBProcessorFactory extends MultiInstanceBaseObject {
    public static final Companion b = new Companion();
    public final ConcurrentHashMap<BusinessBoxType, CSBoxDbProcessor> a;

    public static final class Companion {
        public static CSBDBProcessorFactory LIZ(IMSdkContext imSdkContext) {
            Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
            return (CSBDBProcessorFactory) imSdkContext.LJIILJJIL(CSBDBProcessorFactory.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBDBProcessorFactory(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentHashMap<>();
    }

    public final CSBoxDbProcessor g3(BusinessBoxType boxType) {
        CSBoxDbProcessor cSBoxDbProcessorPutIfAbsent;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        ConcurrentHashMap<BusinessBoxType, CSBoxDbProcessor> concurrentHashMap = this.a;
        CSBoxDbProcessor cSBoxDbProcessor = concurrentHashMap.get(boxType);
        if (cSBoxDbProcessor == null && (cSBoxDbProcessorPutIfAbsent = concurrentHashMap.putIfAbsent(boxType, (cSBoxDbProcessor = new CSBoxDbProcessor(this.imSdkContext, boxType)))) != null) {
            cSBoxDbProcessor = cSBoxDbProcessorPutIfAbsent;
        }
        return cSBoxDbProcessor;
    }
}
