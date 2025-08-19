package com.bytedance.im.core.customer_box.manager;

import X.C20442514s8;
import X.InterfaceC20413314nQ;
import com.bytedance.im.core.customer_box.CSBBoxManager;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BoxManagerFactory extends MultiInstanceBaseObject {
    public final ConcurrentHashMap<BusinessBoxType, CSBBoxManager> a;

    public final void reset() {
        InterfaceC20413314nQ cSBBoxBridge;
        if (getBridge().getCSBBoxBridge() != null && IMCSBBoxExp.isEnable() && (cSBBoxBridge = getBridge().getCSBBoxBridge()) != null) {
            CSBBoxManager cSBBoxManagerG3 = g3(((C20442514s8) cSBBoxBridge).LIZJ()[0]);
            ((CSBoxCacheManager) cSBBoxManagerG3.f.getValue()).h3(cSBBoxManagerG3.a);
            cSBBoxManagerG3.b.b = null;
            cSBBoxManagerG3.c.clear();
            cSBBoxManagerG3.j.b = null;
            cSBBoxManagerG3.e = false;
            cSBBoxManagerG3.d = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BoxManagerFactory(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentHashMap<>();
    }

    public final CSBBoxManager g3(BusinessBoxType boxType) {
        CSBBoxManager cSBBoxManagerPutIfAbsent;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        ConcurrentHashMap<BusinessBoxType, CSBBoxManager> concurrentHashMap = this.a;
        CSBBoxManager cSBBoxManager = concurrentHashMap.get(boxType);
        if (cSBBoxManager == null && (cSBBoxManagerPutIfAbsent = concurrentHashMap.putIfAbsent(boxType, (cSBBoxManager = new CSBBoxManager(this.imSdkContext, boxType)))) != null) {
            cSBBoxManager = cSBBoxManagerPutIfAbsent;
        }
        return cSBBoxManager;
    }
}
