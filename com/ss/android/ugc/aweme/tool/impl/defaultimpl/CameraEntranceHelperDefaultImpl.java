package com.ss.android.ugc.aweme.tool.impl.defaultimpl;

import com.ss.android.ugc.aweme.tool.ICameraEntranceHelper;

/* loaded from: classes12.dex */
public final class CameraEntranceHelperDefaultImpl implements ICameraEntranceHelper {
    public static volatile CameraEntranceHelperDefaultImpl LIZ;

    public static CameraEntranceHelperDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (CameraEntranceHelperDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new CameraEntranceHelperDefaultImpl();
                }
            }
        }
        return LIZ;
    }
}
