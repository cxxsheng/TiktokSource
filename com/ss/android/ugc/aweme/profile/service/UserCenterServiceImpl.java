package com.ss.android.ugc.aweme.profile.service;

import X.C0XPH;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserCenterServiceImpl implements IUserCenterService {
    public static volatile UserCenterServiceImpl LIZ;

    public static UserCenterServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (UserCenterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UserCenterServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IUserCenterService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IUserCenterService
    public final void LIZJ() {
        C0XPH.LIZ = "scheme";
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IUserCenterService
    public final void LIZIZ(boolean z) {
        C0XPH.LIZLLL = z;
    }

    @Override // com.ss.android.ugc.aweme.profile.service.IUserCenterService
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C0XPH.LIZIZ = enterFrom;
        enterFrom.getClass();
    }
}
