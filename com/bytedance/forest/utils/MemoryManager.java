package com.bytedance.forest.utils;

import X.AbstractC1530570pp6;
import X.C1529630pna;
import X.C1530940pph;
import X.C1530950ppi;
import X.C1530990ppm;
import X.InterfaceC1530650ppE;
import X.InterfaceC1557390qWM;
import com.bytedance.forest.utils.MemoryManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.IESGurdKit;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS556S0200000_31;

/* loaded from: classes26.dex */
public final class MemoryManager implements InterfaceC1530650ppE {
    public static final HashMap<String, CopyOnWriteArrayList<C1530950ppi>> LIZLLL = new HashMap<>();
    public final ResourcePool LIZ;
    public final ResourcePool LIZIZ;
    public final PoolType LIZJ = PoolType.Manger;

    @Override // X.InterfaceC1530650ppE
    public final PoolType getType() {
        return this.LIZJ;
    }

    static {
        InterfaceC1557390qWM interfaceC1557390qWM = new InterfaceC1557390qWM() { // from class: X.0ppk
            @Override // X.InterfaceC1557390qWM
            public final void LIZ() {
            }

            @Override // X.InterfaceC1557390qWM
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1557390qWM
            public final void LIZIZ(C1530980ppl c1530980ppl) {
                CopyOnWriteArrayList<C1530950ppi> copyOnWriteArrayListRemove;
                String str = c1530980ppl.LIZ;
                String str2 = c1530980ppl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('/');
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                HashMap<String, CopyOnWriteArrayList<C1530950ppi>> map = MemoryManager.LIZLLL;
                synchronized (map) {
                    copyOnWriteArrayListRemove = map.remove(strRelease);
                }
                if (copyOnWriteArrayListRemove != null) {
                    Iterator<C1530950ppi> it = copyOnWriteArrayListRemove.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ(c1530980ppl);
                    }
                }
            }
        };
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) IESGurdKit.LIZ;
        if (concurrentHashMap.get("forest-monitor") != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observer with ");
            sb.append("forest-monitor");
            sb.append(" already exist");
            GeckoLogger.LJFF(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("add observer: ");
        sb2.append("forest-monitor");
        GeckoLogger.LIZ(StringBuilderCache.release(sb2));
        concurrentHashMap.put("forest-monitor", interfaceC1557390qWM);
    }

    @Override // X.InterfaceC1530650ppE
    public final void LIZ(C1530940pph c1530940pph) {
        if (c1530940pph.d.LJIILLIIL.isPreload()) {
            this.LIZIZ.LIZ(c1530940pph);
        } else {
            this.LIZ.LIZ(c1530940pph);
        }
    }

    public final C1530940pph LIZLLL(C1529630pna c1529630pna) {
        if (c1529630pna != null) {
            C1530940pph c1530940pphLIZIZ = this.LIZIZ.LIZIZ(c1529630pna);
            if (c1530940pphLIZIZ == null) {
                return this.LIZ.LIZIZ(c1529630pna);
            }
            return c1530940pphLIZIZ;
        }
        return null;
    }

    public MemoryManager(int i, int i2) {
        this.LIZ = new ResourcePool(i, PoolType.Normal);
        this.LIZIZ = new ResourcePool(i2, PoolType.Preload);
    }

    public final C1530940pph LIZIZ(C1529630pna c1529630pna, boolean z) {
        C1530940pph c1530940pphLIZIZ;
        AbstractC1530570pp6 abstractC1530570pp6;
        if (c1529630pna == null) {
            return null;
        }
        if (z && (c1530940pphLIZIZ = this.LIZIZ.LIZIZ(c1529630pna)) != null && (abstractC1530570pp6 = c1530940pphLIZIZ.a) != null && abstractC1530570pp6.isCacheProvided$forest_release()) {
            MainThreadExecutor mainThreadExecutor = ThreadUtils.LIZ;
            ThreadUtils.LIZIZ(new ALambdaS556S0200000_31(this, c1530940pphLIZIZ, 19));
            return c1530940pphLIZIZ;
        }
        return get(c1529630pna);
    }

    public final boolean LIZJ(C1529630pna c1529630pna, PoolType poolType) {
        if (c1529630pna == null) {
            return false;
        }
        int i = C1530990ppm.LIZ[poolType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (get(c1529630pna) == null && get(c1529630pna) == null) {
                        return false;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (get(c1529630pna) == null) {
                return false;
            }
        } else if (get(c1529630pna) == null) {
            return false;
        }
        return true;
    }
}
