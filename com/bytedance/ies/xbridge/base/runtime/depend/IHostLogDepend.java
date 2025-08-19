package com.bytedance.ies.xbridge.base.runtime.depend;

import X.C1550110qKc;
import X.InterfaceC1499280p0d;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.Map;
import kotlin.Unit;

/* loaded from: classes26.dex */
public interface IHostLogDepend {
    InterfaceC1499280p0d getLogService();

    void handleReportADLog(XContextProviderFactory xContextProviderFactory, String str, C1550110qKc c1550110qKc, IReportADLogResultCallback iReportADLogResultCallback, XBridgePlatformType xBridgePlatformType);

    void onEventV3Map(String str, Map<String, String> map);

    void putCommonParams(Map<String, String> map, boolean z);

    Unit reportJSBError(XContextProviderFactory xContextProviderFactory, Map<String, ? extends Object> map);

    Unit reportJSBFetchError(XContextProviderFactory xContextProviderFactory, Map<String, ? extends Object> map);
}
