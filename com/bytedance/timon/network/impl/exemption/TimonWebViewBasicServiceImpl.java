package com.bytedance.timon.network.impl.exemption;

import com.bytedance.timon.network.api.ITimonWebViewBasicService;

/* loaded from: classes12.dex */
public final class TimonWebViewBasicServiceImpl implements ITimonWebViewBasicService {
    public static volatile TimonWebViewBasicServiceImpl LIZ;

    public static TimonWebViewBasicServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TimonWebViewBasicServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TimonWebViewBasicServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
