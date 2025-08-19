package com.ss.android.ugc.aweme.notice;

import com.ss.android.ugc.aweme.LivePushPreGetService;
import com.ss.android.ugc.aweme.notice.api.LiveInnerPushManager;

/* loaded from: classes12.dex */
public final class LivePushPreGetServiceImpl implements LivePushPreGetService {
    public static volatile LivePushPreGetServiceImpl LIZ;

    public static LivePushPreGetServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LivePushPreGetServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LivePushPreGetServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.LivePushPreGetService
    public final void LIZ() {
        LiveInnerPushManager.LIZ.getClass();
        LiveInnerPushManager.LIZ();
    }
}
