package com.ss.android.ugc.aweme.discover.hitrank;

/* loaded from: classes12.dex */
public final class HitRankServiceImpl implements IHitRankService {
    public static volatile HitRankServiceImpl LIZIZ;

    public static HitRankServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (HitRankServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HitRankServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.hitrank.IHitRankService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.hitrank.IHitRankService
    public final void LIZIZ() {
    }
}
