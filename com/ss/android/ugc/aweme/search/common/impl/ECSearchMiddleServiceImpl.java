package com.ss.android.ugc.aweme.search.common.impl;

import X.C1168430gP0;
import X.C1168450gP2;
import X.C1168470gP4;
import Y.ACallableS55S0101000_26;
import bolts.Task;
import com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchMiddleBusinessService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECSearchMiddleServiceImpl implements IECSearchMiddleBusinessService {
    public static volatile ECSearchMiddleServiceImpl LIZIZ;

    public static ECSearchMiddleServiceImpl LJ() {
        if (LIZIZ == null) {
            synchronized (ECSearchMiddleServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSearchMiddleServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchMiddleBusinessService
    public final void LIZ() {
        C1168470gP4 c1168470gP4 = C1168450gP2.LIZ;
        C1168430gP0 c1168430gP0 = C1168450gP2.LIZIZ;
        if (c1168430gP0 != null) {
            c1168430gP0.LIZJ = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchMiddleBusinessService
    public final void LIZIZ() {
        C1168470gP4 c1168470gP4 = C1168450gP2.LIZ;
        C1168430gP0 c1168430gP0 = C1168450gP2.LIZIZ;
        if (c1168430gP0 != null) {
            c1168430gP0.LIZIZ = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchMiddleBusinessService
    public final void LIZJ() {
        C1168470gP4 c1168470gP4 = C1168450gP2.LIZ;
        C1168430gP0 c1168430gP0 = C1168450gP2.LIZIZ;
        if (c1168430gP0 != null) {
            c1168430gP0.LIZLLL = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchMiddleBusinessService
    public final void LIZLLL() {
        C1168470gP4 c1168470gP4 = C1168450gP2.LIZ;
        C1168430gP0 c1168430gP0 = C1168450gP2.LIZIZ;
        if (c1168430gP0 != null) {
            c1168430gP0.LIZ = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.business.commodity.IECSearchMiddleBusinessService
    public final void end() {
        C1168470gP4 c1168470gP4 = C1168450gP2.LIZ;
        C1168470gP4 c1168470gP42 = C1168450gP2.LIZ;
        if (c1168470gP42 != null) {
            Intrinsics.checkNotNull(c1168470gP42);
            if (c1168470gP42.LIZ != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1168470gP4 c1168470gP43 = C1168450gP2.LIZ;
                Intrinsics.checkNotNull(c1168470gP43);
                Task.callInBackground(new ACallableS55S0101000_26((int) (jCurrentTimeMillis - c1168470gP43.LIZ), C1168450gP2.LIZIZ, 1));
                C1168450gP2.LIZ = null;
                C1168450gP2.LIZIZ = null;
            }
        }
    }
}
