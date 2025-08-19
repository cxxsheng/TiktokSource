package com.ss.android.ugc.aweme.memory;

import X.C1262950irS;
import X.C1263200irr;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public final class NativeMemoryCollectServiceImpl implements INativeMemoryCollectService {
    public static volatile NativeMemoryCollectServiceImpl LIZ;

    public static NativeMemoryCollectServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (NativeMemoryCollectServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NativeMemoryCollectServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.memory.INativeMemoryCollectService
    public final void LIZIZ() {
        C1263200irr.LJII.getClass();
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0irc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1263200irr c1263200irr = C1263200irr.LJII;
                c1263200irr.LJ(true);
                c1263200irr.LIZJ();
                c1263200irr.LJIIL();
                c1263200irr.LIZ(true);
            }
        }));
    }

    @Override // com.ss.android.ugc.aweme.memory.INativeMemoryCollectService
    public final void LIZ() {
        C1263200irr c1263200irr = C1263200irr.LJII;
        c1263200irr.getClass();
        C1262950irS c1262950irS = new C1262950irS();
        c1262950irS.LJI = 4096;
        c1263200irr.LJIILIIL(c1262950irS);
        c1263200irr.LJIILJJIL();
    }
}
