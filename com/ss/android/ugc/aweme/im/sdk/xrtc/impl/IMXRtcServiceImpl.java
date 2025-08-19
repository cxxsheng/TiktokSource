package com.ss.android.ugc.aweme.im.sdk.xrtc.impl;

import X.C1745330vPU;
import com.ss.android.ugc.aweme.im.service.IIMXRtcService;

/* loaded from: classes29.dex */
public final class IMXRtcServiceImpl implements IIMXRtcService {
    public static volatile IMXRtcServiceImpl LIZ;

    public static IMXRtcServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (IMXRtcServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMXRtcServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMXRtcService
    public final long LIZ() {
        return C1745330vPU.LIZ().LIZ();
    }
}
