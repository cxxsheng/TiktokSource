package com.ss.android.ugc.aweme.young.volume;

import X.C2250011CvE;
import com.ss.android.ugc.aweme.young.api.volume.IGlobalVolumeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class GlobalVolumeServiceImpl implements IGlobalVolumeService {
    public static volatile GlobalVolumeServiceImpl LIZ;

    public static GlobalVolumeServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (GlobalVolumeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GlobalVolumeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.young.api.volume.IGlobalVolumeService
    public final void LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C2250011CvE.LIZ(false, eventType, 11, Boolean.TRUE);
    }
}
