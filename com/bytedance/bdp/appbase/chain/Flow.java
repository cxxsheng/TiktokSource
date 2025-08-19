package com.bytedance.bdp.appbase.chain;

import X.AbstractC478120IiF;
import X.C1HBJ;
import X.C1HBL;
import X.C478140IiH;
import android.util.SparseArray;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class Flow {
    public final int LIZ;
    public Integer LIZIZ;
    public final int LIZJ;
    public Object LIZLLL;
    public C1HBJ LJ;
    public final SparseArray<ArrayList<Chain<?>>> LJFF;
    public final ArrayList<Integer> LJI;
    public final SparseArray<Flow> LJII;
    public Integer LJIIIIZZ;
    public LinkChain<?, ?> LJIIIZ;
    public boolean LJIIJ;
    public HashMap<String, Object> LJIIJJI;
    public BdpTask.Builder LJIIL;
    public AbstractC478120IiF LJIILIIL;
    public long LJIILJJIL;
    public String LJIILL;
    public final HashMap<Integer, C1HBL> LJIILLIIL;
    public BdpTask.Builder LJIIZILJ;
    public PuppetValue<?> LJIJ;
    public BdpTask.Builder LJIJI;
    public BdpTask LJIJJ;
    public boolean LJIJJLI;
    public int LJIL;
    public final HashSet<Object> LJJ;

    public final <R> R canceled() throws CancelEvent {
        throw new CancelEvent("Canceled");
    }

    public final <R> PuppetValue<R> suspendChain() {
        return new PuppetValue<>(this, true);
    }

    public final HashMap<String, Object> LIZLLL() {
        HashMap<String, Object> map = this.LJIIJJI;
        if (map == null) {
            synchronized (this) {
                if (this.LJIIJJI == null) {
                    this.LJIIJJI = new HashMap<>();
                }
                map = this.LJIIJJI;
                Intrinsics.checkNotNull(map);
            }
        }
        return map;
    }

    public final Map<String, Object> getAll() {
        HashMap map;
        HashMap<String, Object> map2 = this.LJIIJJI;
        if (map2 != null) {
            synchronized (map2) {
                map = new HashMap(map2);
            }
            return map;
        }
        return null;
    }

    public final void LIZJ() {
        synchronized (this.LJII) {
            int size = this.LJII.size();
            for (int i = 0; i < size; i++) {
                this.LJII.valueAt(i).cancel();
            }
            this.LJII.clear();
        }
    }

    public Flow() {
        int i;
        Chain.Companion.getClass();
        AtomicInteger atomicInteger = Chain.LJIIJJI;
        this.LIZ = atomicInteger.incrementAndGet();
        this.LIZJ = atomicInteger.incrementAndGet();
        this.LJFF = new SparseArray<>();
        this.LJI = new ArrayList<>();
        this.LJII = new SparseArray<>();
        this.LJIILIIL = C478140IiH.LIZ;
        this.LJIILLIIL = new HashMap<>();
        if (BdpTrace.ENABLE) {
            i = 2;
        } else {
            i = 0;
        }
        this.LJIL = i;
        this.LJJ = new HashSet<>();
    }

    public final void cancel() {
        ArrayList arrayList;
        if (this.LJIIJ) {
            return;
        }
        synchronized (this.LJI) {
            if (this.LJIIJ) {
                return;
            }
            this.LJIIJ = true;
            if (true ^ this.LJI.isEmpty()) {
                arrayList = new ArrayList(this.LJI);
            } else {
                arrayList = null;
            }
            this.LJI.clear();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    BdpPool.cancelTask(((Number) it.next()).intValue());
                }
            }
            LIZJ();
            PuppetValue<?> puppetValue = this.LJIJ;
            if (puppetValue != null) {
                puppetValue.LIZ();
            }
        }
    }

    public final void setStartTraceLines(int i) {
        this.LJIL = Math.min(6, Math.max(0, i));
    }

    public final <R> PuppetValue<R> suspendChain(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        PuppetValue<R> puppetValue = new PuppetValue<>(this, true);
        puppetValue.LJIIJJI = name;
        return puppetValue;
    }

    public final void LIZ(Flow data) {
        Intrinsics.checkNotNullParameter(data, "data");
        synchronized (this.LJII) {
            if (this.LJIIJ) {
                data.cancel();
            } else {
                this.LJII.put(data.LIZJ, data);
            }
        }
    }

    public final Object LJ(String key) {
        Object objRemove;
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Object> map = this.LJIIJJI;
        if (map != null) {
            synchronized (map) {
                objRemove = map.remove(key);
            }
            return objRemove;
        }
        return null;
    }

    public final void LJFF(Flow data) {
        Intrinsics.checkNotNullParameter(data, "data");
        synchronized (this.LJII) {
            this.LJII.delete(data.LIZJ);
        }
    }

    public final void LJI(int i) {
        synchronized (this.LJI) {
            this.LJI.remove(Integer.valueOf(i));
        }
    }

    public final <V> V get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Object> map = this.LJIIJJI;
        V v = null;
        if (map != null) {
            synchronized (map) {
                Object obj = map.get(key);
                if (obj != null) {
                    v = (V) obj;
                }
            }
        }
        return v;
    }

    public final void putAll(Map<String, ? extends Object> m2) {
        Intrinsics.checkNotNullParameter(m2, "m");
        HashMap<String, Object> mapLIZLLL = LIZLLL();
        synchronized (mapLIZLLL) {
            mapLIZLLL.putAll(m2);
        }
    }

    public final <R> void LIZIZ(Chain<R> i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(i, "i");
        Integer num = this.LJIIIIZZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.LIZJ;
        }
        ArrayList<Chain<?>> arrayList = this.LJFF.get(iIntValue);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LJFF.put(iIntValue, arrayList);
        }
        arrayList.add(i);
    }

    public final void appendTrace(String trace) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (BdpTrace.ENABLE) {
            BdpTask bdpTaskCurThreadTask = BdpPool.curThreadTask();
            if (bdpTaskCurThreadTask == null) {
                strValueOf = ThreadMethodProxy.currentThread().getName();
                if (strValueOf == null) {
                    strValueOf = "";
                }
            } else {
                strValueOf = String.valueOf(bdpTaskCurThreadTask.taskType);
            }
            BdpTrace.appendTrace(trace, strValueOf);
        }
    }

    public final <V> void put(String key, V v) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Object> mapLIZLLL = LIZLLL();
        synchronized (mapLIZLLL) {
            mapLIZLLL.put(key, v);
        }
    }
}
