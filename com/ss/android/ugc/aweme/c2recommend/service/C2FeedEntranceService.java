package com.ss.android.ugc.aweme.c2recommend.service;

import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntranceByPinchExp;
import com.ss.android.ugc.aweme.feed.api.IC2FeedEntranceService;

/* loaded from: classes12.dex */
public final class C2FeedEntranceService implements IC2FeedEntranceService {
    public static volatile C2FeedEntranceService LIZ;

    public static C2FeedEntranceService LIZIZ() {
        if (LIZ == null) {
            synchronized (C2FeedEntranceService.class) {
                if (LIZ == null) {
                    LIZ = new C2FeedEntranceService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IC2FeedEntranceService
    public final boolean LIZ() {
        C2EntranceByPinchExp.LIZ.getClass();
        return C2EntranceByPinchExp.LIZLLL;
    }
}
