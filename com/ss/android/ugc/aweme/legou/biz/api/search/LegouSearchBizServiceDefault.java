package com.ss.android.ugc.aweme.legou.biz.api.search;

/* loaded from: classes12.dex */
public final class LegouSearchBizServiceDefault implements ILegouSearchBizService {
    public static volatile LegouSearchBizServiceDefault LIZIZ;

    public static LegouSearchBizServiceDefault LJ() {
        if (LIZIZ == null) {
            synchronized (LegouSearchBizServiceDefault.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LegouSearchBizServiceDefault();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.search.ILegouSearchBizService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.search.ILegouSearchBizService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.search.ILegouSearchBizService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.search.ILegouSearchBizService
    public final void LIZLLL() {
    }
}
