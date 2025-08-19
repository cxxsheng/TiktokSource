package com.ss.android.ugc.aweme.downgradeimpl;

import com.ss.android.ugc.aweme.goldbooster_api.ILuckyCatCommonService;

/* loaded from: classes12.dex */
public final class DowngradeLuckyCatCommonServiceImpl implements ILuckyCatCommonService {
    public static volatile DowngradeLuckyCatCommonServiceImpl LIZ;

    public static DowngradeLuckyCatCommonServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DowngradeLuckyCatCommonServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeLuckyCatCommonServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
