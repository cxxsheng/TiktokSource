package com.ss.android.ugc.aweme.block;

import X.C03XO;
import X.C1268590j0Y;
import X.C1I1P;
import X.C1I1U;
import X.C2372431HnC;
import X.C2380631I1a;
import X.InterfaceC1268560j0V;
import Y.ARunnableS160S0200000_27;
import android.os.SystemClock;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.block.service.IBlockCheckService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;

/* loaded from: classes49.dex */
public class BlockCheckServiceImpl implements IBlockCheckService {
    public static volatile BlockCheckServiceImpl LIZ;

    public static BlockCheckServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (BlockCheckServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new BlockCheckServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IBlockCheckService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBlockCheckService.class, false);
        if (serviceFromMap != null) {
            return (IBlockCheckService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.block.service.IBlockCheckService
    public final void LIZIZ() {
        C1I1U c1i1uLIZJ = C1I1U.LIZJ();
        if (c1i1uLIZJ.LIZJ == 1) {
            final C2380631I1a c2380631I1a = c1i1uLIZJ.LIZ;
            c2380631I1a.getClass();
            C1268590j0Y.LIZ().LIZJ(new Runnable() { // from class: X.1I1e
                public CallbackRunnable _d_p;
                public final /* synthetic */ int a = 2;

                @Override // java.lang.Runnable
                public final void run() {
                    C2380681I1f c2380681I1fPeekFirst;
                    if (!c2380631I1a.LIZ || (c2380681I1fPeekFirst = c2380631I1a.LJFF.peekFirst()) == null) {
                        return;
                    }
                    int iLIZLLL = c2380681I1fPeekFirst.LIZLLL();
                    int i = this.a;
                    if (iLIZLLL == i) {
                        c2380631I1a.LIZ(false, null, null);
                    } else {
                        c2380631I1a.LIZIZ(i);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.block.service.IBlockCheckService
    public final void LIZLLL(boolean z) {
        C1I1U.LIZJ().LIZ.LJI = z;
    }

    @Override // com.ss.android.ugc.aweme.block.service.IBlockCheckService
    public final void LIZJ(final int i) {
        C1I1U c1i1uLIZJ = C1I1U.LIZJ();
        if (c1i1uLIZJ.LIZJ == 1) {
            final C2372431HnC c2372431HnC = c1i1uLIZJ.LIZIZ;
            c2372431HnC.getClass();
            C1268590j0Y.LIZ().LIZJ(new Runnable() { // from class: X.1HnD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1I1X c1i1x = (C1I1X) ((HashMap) c2372431HnC.LIZIZ).remove(Integer.valueOf(i));
                    if (c1i1x != null) {
                        c1i1x.LIZ(false);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.block.service.IBlockCheckService
    public final void LJ(InterfaceC1268560j0V interfaceC1268560j0V) {
        C1I1U c1i1uLIZJ = C1I1U.LIZJ();
        c1i1uLIZJ.LIZIZ();
        if (c1i1uLIZJ.LIZJ == 1) {
            C2380631I1a c2380631I1a = c1i1uLIZJ.LIZ;
            c2380631I1a.getClass();
            C1268590j0Y.LIZ().LIZJ(new ARunnableS160S0200000_27(c2380631I1a, interfaceC1268560j0V, 26));
        }
    }

    @Override // com.ss.android.ugc.aweme.block.service.IBlockCheckService
    public final void LJFF(final C1I1P c1i1p) {
        C1I1U c1i1uLIZJ = C1I1U.LIZJ();
        c1i1uLIZJ.getClass();
        int i = c1i1p.LIZ;
        if (i >= 0 && i <= 3) {
            c1i1uLIZJ.LIZIZ();
            if (c1i1uLIZJ.LIZJ == 1) {
                c1i1uLIZJ.LIZ();
                final C2380631I1a c2380631I1a = c1i1uLIZJ.LIZ;
                c2380631I1a.getClass();
                C1268590j0Y.LIZ().LIZJ(new Runnable() { // from class: X.1I1d
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!c2380631I1a.LIZ) {
                            c2380631I1a.LIZ(true, null, c1i1p);
                            c2380631I1a.LIZJ = new C2330331G3o();
                            c2380631I1a.LIZ = true;
                            return;
                        }
                        C2380681I1f c2380681I1fPeekFirst = c2380631I1a.LJFF.peekFirst();
                        if (c2380681I1fPeekFirst == null) {
                            c2380631I1a.LIZ(true, null, c1i1p);
                            return;
                        }
                        int iLIZLLL = c2380681I1fPeekFirst.LIZLLL();
                        int i2 = c1i1p.LIZ;
                        if (iLIZLLL == i2) {
                            return;
                        }
                        c2380631I1a.LIZ(true, c2380631I1a.LIZIZ(i2), c1i1p);
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.block.service.IBlockCheckService
    public final int LIZ(final String str, final long j, final C03XO c03xo) {
        C1I1U c1i1uLIZJ = C1I1U.LIZJ();
        c1i1uLIZJ.LIZIZ();
        if (c1i1uLIZJ.LIZJ != 1) {
            return -1;
        }
        c1i1uLIZJ.LIZ();
        final C2372431HnC c2372431HnC = c1i1uLIZJ.LIZIZ;
        final int iIncrementAndGet = c2372431HnC.LIZ.incrementAndGet();
        C1268590j0Y.LIZ().LIZJ(new Runnable() { // from class: X.1I1Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i = iIncrementAndGet;
                String str2 = str;
                long j2 = j;
                C03XO c03xo2 = c03xo;
                C1I1X c1i1x = C1I1X.LJIILIIL;
                if (c1i1x != null) {
                    C1I1X.LJIILIIL = c1i1x.LIZ;
                    c1i1x.LIZ = null;
                    C1I1X.LJIIL--;
                    C13BW c13bw = c1i1x.LJII;
                    c13bw.LIZ = 0;
                    c13bw.LIZIZ = 0;
                    c13bw.LIZJ = 0.0f;
                    c13bw.LIZLLL = 0.0f;
                    c13bw.LJ = 0L;
                    c13bw.LJFF = 0L;
                } else {
                    c1i1x = new C1I1X();
                }
                c1i1x.LIZIZ = i;
                c1i1x.LIZJ = str2;
                c1i1x.LIZLLL = j2;
                c1i1x.LJ = c03xo2;
                ((HashMap) c2372431HnC.LIZIZ).put(Integer.valueOf(iIncrementAndGet), c1i1x);
                c1i1x.LJFF = true;
                c1i1x.LJI = SystemClock.elapsedRealtime();
            }
        });
        return iIncrementAndGet;
    }
}
