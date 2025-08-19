package com.bytedance.android.ug.legacy.coldbootlanding;

import com.bytedance.android.ug.legacy.api.coldbootlanding.IUgColdBootLandingService;

/* loaded from: classes12.dex */
public final class UgColdBootLandingServiceImpl implements IUgColdBootLandingService {
    public static volatile UgColdBootLandingServiceImpl LIZ;

    public static UgColdBootLandingServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (UgColdBootLandingServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UgColdBootLandingServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
