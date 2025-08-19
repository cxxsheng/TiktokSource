package com.bytedance.timon.network.impl.exemption;

import com.bytedance.timon.network.api.IWebViewModuleFilterService;

/* loaded from: classes12.dex */
public final class WebViewModuleFilterServiceImpl implements IWebViewModuleFilterService {
    public static volatile WebViewModuleFilterServiceImpl LIZ;

    public static WebViewModuleFilterServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (WebViewModuleFilterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new WebViewModuleFilterServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
