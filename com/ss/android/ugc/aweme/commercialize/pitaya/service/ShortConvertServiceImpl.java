package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.pitaya.IAdShortConvertService;

/* loaded from: classes12.dex */
public final class ShortConvertServiceImpl implements IAdShortConvertService {
    public static volatile ShortConvertServiceImpl LIZJ;
    public boolean LIZ;
    public boolean LIZIZ;

    public static ShortConvertServiceImpl LJFF() {
        if (LIZJ == null) {
            synchronized (ShortConvertServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new ShortConvertServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pitaya.IAdShortConvertService
    public final boolean LIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pitaya.IAdShortConvertService
    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public static IAdShortConvertService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdShortConvertService.class, false);
        if (serviceFromMap != null) {
            return (IAdShortConvertService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pitaya.IAdShortConvertService
    public final void LIZIZ(boolean z) {
        this.LIZIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pitaya.IAdShortConvertService
    public final void LIZLLL(boolean z) {
        this.LIZ = z;
    }
}
