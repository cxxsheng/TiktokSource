package com.bytedance.android.xr.impl.sdk;

import com.bytedance.android.xr.business.ab.XrEnableToneRingExp;
import com.bytedance.android.xrsdk.api.ab.IXrtcAbService;

/* loaded from: classes12.dex */
public final class XrtcAbServiceImpl implements IXrtcAbService {
    public static volatile XrtcAbServiceImpl LIZ;

    public static XrtcAbServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (XrtcAbServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrtcAbServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xrsdk.api.ab.IXrtcAbService
    public final boolean LIZ() {
        return XrEnableToneRingExp.LIZ();
    }
}
