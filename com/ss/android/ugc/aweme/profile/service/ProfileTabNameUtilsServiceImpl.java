package com.ss.android.ugc.aweme.profile.service;

import X.C19292310Sw;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ProfileTabNameUtilsServiceImpl implements IProfileTabNameUtilsService {
    public static volatile ProfileTabNameUtilsServiceImpl LIZ;

    public static ProfileTabNameUtilsServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ProfileTabNameUtilsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ProfileTabNameUtilsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IProfileTabNameUtilsService
    public final String LIZ(int i) {
        String strLIZIZ = C19292310Sw.LIZIZ(i);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getTabNameUtils(...)");
        return strLIZIZ;
    }
}
