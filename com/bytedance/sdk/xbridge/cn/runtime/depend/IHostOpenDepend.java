package com.bytedance.sdk.xbridge.cn.runtime.depend;

import X.InterfaceC1499590p18;
import X.InterfaceC1499600p19;
import X.InterfaceC1499610p1A;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;

/* loaded from: classes26.dex */
public interface IHostOpenDepend {

    public interface IScanResultCallback {
        void onFailure(String str);

        void onSuccess(String str);
    }

    @Deprecated(message = "No need to inject, Container provide a default implementation", replaceWith = @ReplaceWith(expression = "IHostGeckoDepend", imports = {}))
    Unit getGeckoInfo(String str, String str2, InterfaceC1499600p19 interfaceC1499600p19);

    @Deprecated(message = "No need to inject, Container provide a default implementation", replaceWith = @ReplaceWith(expression = "IHostGeckoDepend", imports = {}))
    void registerGeckoUpdateListener(IBDXBridgeContext iBDXBridgeContext, InterfaceC1499590p18 interfaceC1499590p18);

    void scanCode(IBDXBridgeContext iBDXBridgeContext, boolean z, Boolean bool, IScanResultCallback iScanResultCallback);

    @Deprecated(message = "No need to inject, Container provide a default implementation", replaceWith = @ReplaceWith(expression = "IHostGeckoDepend", imports = {}))
    void unRegisterGeckoUpdateListener(IBDXBridgeContext iBDXBridgeContext);

    @Deprecated(message = "No need to inject, Container provide a default implementation", replaceWith = @ReplaceWith(expression = "IHostGeckoDepend", imports = {}))
    Unit updateGecko(String str, String str2, InterfaceC1499610p1A interfaceC1499610p1A, boolean z);
}
