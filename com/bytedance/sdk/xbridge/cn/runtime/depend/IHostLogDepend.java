package com.bytedance.sdk.xbridge.cn.runtime.depend;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.model.XReportADLogParams;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface IHostLogDepend {

    public static final class DefaultImpls {
        public static Unit reportJSBError(IHostLogDepend iHostLogDepend, IBDXBridgeContext iBDXBridgeContext, Map<String, ? extends Object> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return null;
        }

        public static Unit reportJSBFetchError(IHostLogDepend iHostLogDepend, IBDXBridgeContext iBDXBridgeContext, Map<String, ? extends Object> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return null;
        }
    }

    void handleReportADLog(IBDXBridgeContext iBDXBridgeContext, String str, XReportADLogParams xReportADLogParams, IReportADLogResultCallback iReportADLogResultCallback);

    void onEventV3Map(String str, Map<String, String> map);

    void putCommonParams(Map<String, String> map, boolean z);

    Unit reportJSBError(IBDXBridgeContext iBDXBridgeContext, Map<String, ? extends Object> map);

    Unit reportJSBFetchError(IBDXBridgeContext iBDXBridgeContext, Map<String, ? extends Object> map);
}
