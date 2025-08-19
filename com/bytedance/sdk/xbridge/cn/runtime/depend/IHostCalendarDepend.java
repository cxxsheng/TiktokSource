package com.bytedance.sdk.xbridge.cn.runtime.depend;

import X.C21311918Lq;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;

/* loaded from: classes40.dex */
public interface IHostCalendarDepend {
    void deleteEvent(IBDXBridgeContext iBDXBridgeContext, String str, IHostCalendarEventCallback iHostCalendarEventCallback);

    void insertOrUpdate(IBDXBridgeContext iBDXBridgeContext, C21311918Lq c21311918Lq, IHostCalendarEventCallback iHostCalendarEventCallback);

    C21311918Lq readEvent(IBDXBridgeContext iBDXBridgeContext, String str);
}
