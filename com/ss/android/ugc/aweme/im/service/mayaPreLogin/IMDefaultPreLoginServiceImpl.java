package com.ss.android.ugc.aweme.im.service.mayaPreLogin;

import android.app.Activity;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class IMDefaultPreLoginServiceImpl implements IIMMayaPreLoginService {
    public static volatile IMDefaultPreLoginServiceImpl LIZ;

    public static IMDefaultPreLoginServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (IMDefaultPreLoginServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IMDefaultPreLoginServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.mayaPreLogin.IIMMayaPreLoginService
    public final void LIZ() {
    }

    public static IIMMayaPreLoginService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMMayaPreLoginService.class, false);
        if (serviceFromMap != null) {
            return (IIMMayaPreLoginService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.mayaPreLogin.IIMMayaPreLoginService
    public final void LIZIZ(Activity ac) {
        Intrinsics.checkNotNullParameter(ac, "ac");
    }
}
