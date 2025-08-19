package com.bytedance.ies.xbridge.event.bridge;

import X.AbstractC523970Ka0;
import X.C523960KZz;
import X.C523980Ka1;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class XPublishEventMethod extends AbstractC523970Ka0 {
    @Override // X.AbstractC523970Ka0
    public final void LIZ(C523960KZz params, C523980Ka1 callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String str = params.LIZ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventName");
            str = null;
        }
        EventCenter.enqueueEvent(new Event(str, params.LIZIZ, params.LIZJ));
        callback.LIZ(new XDefaultResultModel(), "");
    }
}
