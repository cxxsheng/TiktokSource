package com.bytedance.sdk.xbridge.cn.runtime.depend;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDepend;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface IHostLogDependV2 extends IHostLogDepend {
    void onEventV3Map(String str, Map<String, String> map, IBDXBridgeContext iBDXBridgeContext);

    public static final class DefaultImpls {
        public static Unit reportJSBError(IHostLogDependV2 iHostLogDependV2, IBDXBridgeContext iBDXBridgeContext, Map<String, ? extends Object> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return IHostLogDepend.DefaultImpls.reportJSBError(iHostLogDependV2, iBDXBridgeContext, params);
        }

        public static Unit reportJSBFetchError(IHostLogDependV2 iHostLogDependV2, IBDXBridgeContext iBDXBridgeContext, Map<String, ? extends Object> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return IHostLogDepend.DefaultImpls.reportJSBFetchError(iHostLogDependV2, iBDXBridgeContext, params);
        }
    }
}
