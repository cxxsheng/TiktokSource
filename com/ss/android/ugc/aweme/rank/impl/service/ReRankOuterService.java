package com.ss.android.ugc.aweme.rank.impl.service;

import com.ss.android.ugc.aweme.rank.api.service.IReRankOuterService;

/* loaded from: classes12.dex */
public final class ReRankOuterService implements IReRankOuterService {
    public static volatile ReRankOuterService LIZ;

    public static ReRankOuterService LIZJ() {
        if (LIZ == null) {
            synchronized (ReRankOuterService.class) {
                if (LIZ == null) {
                    LIZ = new ReRankOuterService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.service.IReRankOuterService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.rank.api.service.IReRankOuterService
    public final void LIZIZ() {
    }
}
