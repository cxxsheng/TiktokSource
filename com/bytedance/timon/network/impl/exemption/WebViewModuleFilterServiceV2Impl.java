package com.bytedance.timon.network.impl.exemption;

import X.C974260bLp;
import X.InterfaceC1242780iKv;
import com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class WebViewModuleFilterServiceV2Impl implements IWebViewModuleFilterServiceV2 {
    public static volatile WebViewModuleFilterServiceV2Impl LIZ;

    public static WebViewModuleFilterServiceV2Impl LIZJ() {
        if (LIZ == null) {
            synchronized (WebViewModuleFilterServiceV2Impl.class) {
                if (LIZ == null) {
                    LIZ = new WebViewModuleFilterServiceV2Impl();
                }
            }
        }
        return LIZ;
    }

    public static IWebViewModuleFilterServiceV2 LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IWebViewModuleFilterServiceV2.class, false);
        if (serviceFromMap != null) {
            return (IWebViewModuleFilterServiceV2) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2
    public final boolean LIZ(InterfaceC1242780iKv<?> interfaceC1242780iKv, String str) {
        if (Intrinsics.areEqual(interfaceC1242780iKv.source(), "WebView") && !C974260bLp.LIZIZ.contains(str)) {
            return true;
        }
        return false;
    }
}
