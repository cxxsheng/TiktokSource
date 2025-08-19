package com.ss.android.ugc.aweme.im.utils;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* loaded from: classes29.dex */
public final class SessionListServiceImpl implements ISessionListService {
    public static volatile SessionListServiceImpl LIZ;

    public static SessionListServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SessionListServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SessionListServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.utils.ISessionListService
    public final void LIZ() {
        PlatformAbility.LIZIZ.getHunter().LJIIIIZZ().LIZJ();
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "onFirstFrameOk", null);
    }
}
