package com.ss.android.ugc.aweme.net.partner;

import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.net.AwemeDeviceInterceptorHostConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class DeviceHandler implements InterfaceC1291470jbS {
    public static final DeviceHandler LIZ = new DeviceHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Map<String, String> requestHeader;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        AwemeDeviceInterceptorHostConfig awemeDeviceInterceptorHostConfig = AwemeDeviceInterceptorHostConfig.LIZ;
        String str = request.LIZIZ.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str, "getHost(...)");
        if (awemeDeviceInterceptorHostConfig.LIZ(str) || (requestHeader = DeviceRegisterManager.getRequestHeader()) == null) {
            return;
        }
        for (Map.Entry<String, String> entry : requestHeader.entrySet()) {
            String key = entry.getKey();
            if (key != null && !StringsKt__StringsKt.isBlank(key)) {
                String value = entry.getValue();
                if (value == null) {
                    return;
                } else {
                    request.LIZJ.LIZ(key, value);
                }
            }
        }
    }
}
