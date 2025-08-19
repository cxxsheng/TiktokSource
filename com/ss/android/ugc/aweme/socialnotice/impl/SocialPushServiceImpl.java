package com.ss.android.ugc.aweme.socialnotice.impl;

import X.C2245801CoR;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.socialnotice.service.ISocialPushService;

/* loaded from: classes44.dex */
public final class SocialPushServiceImpl implements ISocialPushService {
    public static volatile SocialPushServiceImpl LIZ;

    public static SocialPushServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (SocialPushServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SocialPushServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.service.ISocialPushService
    public final IMCBaseInnerPushHandler LIZ() {
        return C2245801CoR.LIZ;
    }
}
