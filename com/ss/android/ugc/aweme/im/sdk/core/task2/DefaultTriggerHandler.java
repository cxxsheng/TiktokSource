package com.ss.android.ugc.aweme.im.sdk.core.task2;

import X.AbstractC20457614uZ;
import X.C11HF;
import X.C1828430xZW;
import X.C20457814ub;
import X.C20458114ue;
import X.InterfaceC20457214uV;
import android.util.SparseArray;
import com.aweme.im.platform.host.basic.performance.log.IMTaskLog;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.im.core.exp.StrategyConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS15S0100200_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;

/* loaded from: classes37.dex */
public final class DefaultTriggerHandler implements InterfaceC20457214uV {
    public static final DefaultTriggerHandler LIZ = new DefaultTriggerHandler();
    public static final SparseArray<List<AbstractC20457614uZ>> LIZIZ = new SparseArray<>();
    public static final Object LIZJ = new Object();
    public static volatile boolean LIZLLL;

    @Override // X.InterfaceC20457214uV
    public final void LIZ(int i) {
        if (IMTaskLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("default trigger handler: ");
            sb.append(C1828430xZW.LIZ(i));
            IMTaskLog.LIZ(StringBuilderCache.release(sb));
        }
        if (i != 2) {
            if (i != 8 && i != 16 && i != 32 && i != 64 && i != 128 && i != 256) {
                return;
            }
            LIZJ(i);
            return;
        }
        if (LIZLLL) {
            return;
        }
        synchronized (LIZJ) {
            if (!LIZLLL) {
                try {
                    IMTaskHelper.LIZIZ(null, 3);
                    Iterator it = ((ArrayList) C20458114ue.LIZ(4)).iterator();
                    while (it.hasNext()) {
                        PlatformAbility.LIZIZ.getLego().LIZIZ(C20457814ub.LIZ(((Number) it.next()).intValue()));
                    }
                    LIZLLL = true;
                } catch (Throwable th) {
                    LIZLLL = true;
                    throw th;
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(int i) {
        StrategyConfig strategyConfigLJ;
        int iLIZJ;
        StrategyConfig strategyConfigLJ2;
        int iLIZ;
        StrategyConfig strategyConfigLJ3;
        int iLIZIZ;
        if (IMTaskLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle(): ");
            sb.append(C1828430xZW.LIZ(i));
            IMTaskLog.LIZ(StringBuilderCache.release(sb));
        }
        SparseArray<List<AbstractC20457614uZ>> sparseArray = LIZIZ;
        if (sparseArray.get(i) == null) {
            synchronized (sparseArray) {
                if (sparseArray.get(i) == null) {
                    List<Integer> listLIZ = C20458114ue.LIZ(i);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((ArrayList) listLIZ).iterator();
                    while (it.hasNext()) {
                        arrayList.add(C20457814ub.LIZ(((Number) it.next()).intValue()));
                    }
                    LIZIZ.put(i, arrayList);
                }
            }
        }
        List<AbstractC20457614uZ> list = LIZIZ.get(i);
        if (list != null) {
            for (final AbstractC20457614uZ abstractC20457614uZ : list) {
                if (8 == i) {
                    int iLIZ2 = abstractC20457614uZ.LIZ();
                    if ((iLIZ2 != 41 && iLIZ2 != 42 && iLIZ2 != 1001) || (strategyConfigLJ = IMServiceInitOptAB.LJ()) == null || (iLIZJ = strategyConfigLJ.LIZJ() & 3) <= 0 || (strategyConfigLJ2 = IMServiceInitOptAB.LJ()) == null || (iLIZ = strategyConfigLJ2.LIZ()) <= 0) {
                        IMTaskHelper.LIZLLL().submit(new Runnable() { // from class: X.14uX
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                abstractC20457614uZ.run();
                            }
                        });
                    } else {
                        long j = (iLIZ % 1000) * 100;
                        if (1 == iLIZJ) {
                            if (IMTaskLog.LIZ) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append('[');
                                sb2.append(C1828430xZW.LIZ(i));
                                sb2.append("]: ");
                                sb2.append(C11HF.LIZ(abstractC20457614uZ.LIZ()));
                                sb2.append(" delay ");
                                sb2.append(j);
                                IMTaskLog.LIZ(StringBuilderCache.release(sb2));
                            }
                            IMTaskHelper.LIZ(j, new ALambdaS872S0100000_41(abstractC20457614uZ, 178));
                        } else if (42 == abstractC20457614uZ.LIZ()) {
                            LIZIZ(abstractC20457614uZ, j, ((iLIZ / 1000) % 1000) * 100, ((iLIZ / 1000000) % 1000) * 100);
                        }
                    }
                } else if (128 != i || 42 != abstractC20457614uZ.LIZ() || (strategyConfigLJ3 = IMServiceInitOptAB.LJ()) == null || (iLIZIZ = strategyConfigLJ3.LIZIZ()) <= 0) {
                    IMTaskHelper.LIZLLL().submit(new Runnable() { // from class: X.14uX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC20457614uZ.run();
                        }
                    });
                } else {
                    LIZIZ(abstractC20457614uZ, 0L, (iLIZIZ % 1000) * 100, ((iLIZIZ / 1000) % 1000) * 100);
                }
            }
        }
        if (i != 16 && i != 32 && i != 64 && i != 256) {
            return;
        }
        PlatformAbility.LIZIZ.getPerfOpt().LJJJJLI();
    }

    @JvmStatic
    public static final void LIZIZ(AbstractC20457614uZ abstractC20457614uZ, long j, long j2, long j3) {
        if (IMTaskLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("executePreloadTaskWithUnreadCheckFirst(): fullDelay=");
            sb.append(j);
            sb.append(", shortDelay=");
            sb.append(j2);
            sb.append(", longDelay=");
            sb.append(j3);
            IMTaskLog.LIZ(StringBuilderCache.release(sb));
        }
        IMTaskHelper.LIZ(j, new ALambdaS15S0100200_41(j2, j3, abstractC20457614uZ, 1));
    }
}
