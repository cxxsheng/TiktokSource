package com.bytedance.bdp.appbase.chain;

import X.AbstractC478120IiF;
import X.C1HBJ;
import X.C1HBK;
import X.C1HBL;
import X.C1HBM;
import X.C1HBN;
import X.C478100IiD;
import X.C478130IiG;
import X.C478140IiH;
import Y.ACallableS74S0300000_51;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class LinkChain<T, R> extends TaskBuilder {
    public final Function2<Flow, T, R> LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public LinkChain<?, ?> LIZLLL;
    public String LJ;
    public C478100IiD LJFF;
    public Object LJI;
    public BdpTask.Builder LJII;
    public long LJIIIIZZ;
    public AbstractC478120IiF LJIIIZ;

    public LinkChain<?, ?> LJIIIZ() {
        return this.LIZLLL;
    }

    public final Flow start() {
        return start(null);
    }

    public final BdpTask.Builder LJIIIIZZ() {
        BdpTask.Builder builder = this.LJII;
        if (builder == null) {
            BdpTask.Builder builder2 = new BdpTask.Builder();
            this.LJII = builder2;
            return builder2;
        }
        return builder;
    }

    public final void LJIIJ(AbstractC478120IiF abstractC478120IiF) {
        Intrinsics.checkNotNullParameter(abstractC478120IiF, "<set-?>");
        this.LJIIIZ = abstractC478120IiF;
    }

    public boolean LJ(Flow data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LJ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LinkChain(Function2<? super Flow, ? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ = block;
        Chain.Companion.getClass();
        int iIncrementAndGet = Chain.LJIIJJI.incrementAndGet();
        this.LIZIZ = iIncrementAndGet;
        this.LIZJ = iIncrementAndGet;
        this.LJIIIZ = C478140IiH.LIZ;
    }

    @Override // com.bytedance.bdp.appbase.chain.TaskBuilder
    public final void LIZIZ(Flow data) throws CancelEvent {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(data, "data");
        LinkChain linkChainLJFF = this;
        while (linkChainLJFF != null) {
            LinkChain<?, ?> linkChain = linkChainLJFF.LIZLLL;
            if (linkChain != null) {
                numValueOf = Integer.valueOf(linkChain.LIZIZ);
            } else {
                numValueOf = null;
            }
            data.LJIIIIZZ = numValueOf;
            linkChainLJFF = linkChainLJFF.LJFF(data);
        }
    }

    public final Flow start(Function1<? super Flow, Unit> function1) {
        Flow flow = new Flow();
        BdpPool.directRun("", new ACallableS74S0300000_51(function1, flow, this, 0));
        return flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJII(com.bytedance.bdp.appbase.chain.Flow r4) {
        /*
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r3 = r4.LJIILL
            if (r3 == 0) goto L46
            java.lang.Integer r0 = r4.LIZIZ
            java.lang.String r2 = "FL."
            if (r0 == 0) goto L28
            int r0 = r0.intValue()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r1.append(r0)
            r0 = 62
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L2a
        L28:
            java.lang.String r0 = ""
        L2a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            r1.append(r2)
            int r0 = r4.LIZ
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L46:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.chain.LinkChain.LJII(com.bytedance.bdp.appbase.chain.Flow):java.lang.String");
    }

    public LinkChain<?, ?> LJFF(final Flow data) throws CancelEvent {
        Object objInvoke;
        Throwable th;
        Throwable th2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (LJ(data)) {
            return LJI(data);
        }
        try {
            if (data.LJIIJ) {
                C1HBJ c1hbj = data.LJ;
                if (c1hbj == null || (th2 = c1hbj.LIZ) == null || !(th2 instanceof CancelEvent)) {
                    throw new CancelEvent("Canceled");
                }
                throw th2;
            }
            String strLJII = LJII(data);
            if (strLJII != null) {
                objInvoke = BdpPool.directRun(strLJII, new Callable() { // from class: X.0IiO
                    /* JADX WARN: Type inference failed for: r0v2, types: [R, java.lang.Object] */
                    @Override // java.util.concurrent.Callable
                    public final R call() {
                        Function2<Flow, T, R> function2 = this.LIZ;
                        Flow flow = data;
                        return function2.invoke(flow, flow.LIZLLL);
                    }
                });
            } else {
                objInvoke = this.LIZ.invoke(data, data.LIZLLL);
            }
            data.LIZLLL = objInvoke;
            if (data.LJIIJ) {
                C1HBJ c1hbj2 = data.LJ;
                if (c1hbj2 == null || (th = c1hbj2.LIZ) == null || !(th instanceof CancelEvent)) {
                    throw new CancelEvent("Canceled");
                }
                throw th;
            }
            return LJI(data);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.bd.app.cha5.lin30", "dota", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZLLL(th3, data);
        }
    }

    public final LinkChain<?, ?> LJI(Flow data) {
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        Chain<?> chainLJIIIZ = LJIIIZ();
        if (chainLJIIIZ != null) {
            i = chainLJIIIZ.LIZIZ;
        } else {
            i = data.LIZJ;
        }
        ArrayList<Chain<?>> arrayList = data.LJFF.get(i);
        if (arrayList != null && arrayList.size() > 0) {
            if (!arrayList.isEmpty()) {
                ListIterator<Chain<?>> listIterator = arrayList.listIterator(arrayList.size());
                while (listIterator.hasPrevious()) {
                    Chain<?> chainPrevious = listIterator.previous();
                    chainPrevious.LIZLLL = chainLJIIIZ;
                    chainLJIIIZ = chainPrevious;
                }
            }
            data.LJFF.remove(i);
            chainLJIIIZ = arrayList.get(0);
        }
        return LIZJ(data, chainLJIIIZ);
    }

    public final LinkChain<?, ?> LIZLLL(Throwable t2, Flow data) {
        Throwable th;
        String traceString;
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(data, "data");
        C1HBJ c1hbj = data.LJ;
        if (c1hbj != null) {
            th = c1hbj.LIZ;
        } else {
            th = null;
        }
        if (!Intrinsics.areEqual(th, t2)) {
            if ((t2 instanceof NotThrowException) || (traceString = BdpTrace.getTraceString()) == null) {
                traceString = "";
            }
            data.LJ = new C1HBJ(t2, traceString);
        }
        if (t2 instanceof CancelEvent) {
            data.cancel();
            return LJI(data);
        }
        if (t2 instanceof SuspendEvent) {
            data.LJ = null;
            PuppetValue<?> puppetValue = ((SuspendEvent) t2).getPuppetValue();
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.bdp.appbase.chain.LinkChain<kotlin.Any?, *>");
            puppetValue.getClass();
            Intrinsics.checkNotNullParameter(this, "c");
            synchronized (puppetValue.LJI) {
                C1HBJ c1hbj2 = puppetValue.LJII;
                if (c1hbj2 != null) {
                    Flow flow = puppetValue.LIZ;
                    flow.LJIJI = null;
                    flow.LJ = c1hbj2;
                } else {
                    C1HBN<?> c1hbn = puppetValue.LIZLLL;
                    if (c1hbn != null) {
                        Flow flow2 = puppetValue.LIZ;
                        flow2.LJIJI = null;
                        flow2.LIZLLL = c1hbn.LIZ;
                    } else {
                        puppetValue.LIZJ(this);
                        data.LJIIZILJ = null;
                        return null;
                    }
                }
                return LJI(data);
            }
        }
        return LJI(data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LinkChain<?, ?> LIZJ(Flow data, LinkChain<?, ?> linkChain) throws Throwable {
        String str;
        BdpTask.Builder builder;
        PuppetValue<Object> puppetValue;
        Intrinsics.checkNotNullParameter(data, "data");
        if (linkChain == null) {
            if (!data.LJIJJLI) {
                data.LJIJJLI = true;
                Iterator<Object> it = data.LJJ.iterator();
                while (it.hasNext()) {
                    PuppetValue puppetValueLIZ = C1HBK.LIZ(data.LIZ, it.next());
                    if (puppetValueLIZ != 0) {
                        puppetValueLIZ.resume(puppetValueLIZ.LIZ.LIZLLL);
                    }
                }
            }
            C1HBJ c1hbj = data.LJ;
            if (c1hbj != null) {
                Throwable th = c1hbj.LIZ;
                if (!(th instanceof NotThrowException)) {
                    throw th;
                }
            }
            return null;
        }
        data.LJIIIZ = linkChain;
        C478100IiD c478100IiD = this.LJFF;
        if (c478100IiD != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.bdp.appbase.chain.LinkChain<kotlin.Any?, *>");
            if (!data.LJJ.contains(c478100IiD.LIZ)) {
                ALambdaS523S0200000_51 aLambdaS523S0200000_51 = new ALambdaS523S0200000_51(c478100IiD, (C478100IiD) this, (LinkChain<Object, ?>) 16);
                Object lock = c478100IiD.LIZ;
                int i = c478100IiD.LIZIZ;
                Intrinsics.checkNotNullParameter(lock, "lock");
                HashMap<Object, C1HBM> map = C1HBK.LIZ;
                synchronized (map) {
                    C1HBM c1hbm = map.get(lock);
                    if (c1hbm == null) {
                        c1hbm = new C1HBM(i);
                        map.put(lock, c1hbm);
                    }
                    if (!c1hbm.LIZIZ.contains(Integer.valueOf(data.LIZ))) {
                        if (c1hbm.LIZIZ.size() < c1hbm.LIZ) {
                            c1hbm.LIZIZ.addLast(Integer.valueOf(data.LIZ));
                            puppetValue = null;
                        } else {
                            puppetValue = (PuppetValue) aLambdaS523S0200000_51.invoke(data);
                            c1hbm.LIZJ.addLast(puppetValue);
                        }
                        if (puppetValue != null) {
                            return null;
                        }
                    }
                }
                data.LJJ.add(c478100IiD.LIZ);
            }
        }
        Object obj = this.LJI;
        if (obj != null) {
            data.LJJ.remove(obj);
            PuppetValue puppetValueLIZ2 = C1HBK.LIZ(data.LIZ, obj);
            if (puppetValueLIZ2 != 0) {
                puppetValueLIZ2.resume(puppetValueLIZ2.LIZ.LIZLLL);
            }
        }
        data.LJIILL = this.LJ;
        data.LJIIL = this.LJII;
        AbstractC478120IiF abstractC478120IiF = this.LJIIIZ;
        Intrinsics.checkNotNullParameter(abstractC478120IiF, "<set-?>");
        data.LJIILIIL = abstractC478120IiF;
        data.LJIILJJIL = this.LJIIIIZZ;
        BdpTask.Builder builder2 = this.LJII;
        if (builder2 != null) {
            data.LJIILLIIL.put(Integer.valueOf(this.LIZJ), new C1HBL(data.LJIILIIL, builder2));
        }
        if (data.LJIIL == null && (builder = data.LJIJI) != null) {
            data.LJIIL = builder;
        }
        BdpTask.Builder builder3 = data.LJIIL;
        if (builder3 == null) {
            C1HBL c1hbl = data.LJIILLIIL.get(Integer.valueOf(linkChain.LIZJ));
            if (c1hbl != null && (true ^ Intrinsics.areEqual(c1hbl.LIZIZ, data.LJIIZILJ))) {
                builder3 = c1hbl.LIZIZ;
                BdpTask.Builder builderNewBuilder = builder3.build().newBuilder();
                builderNewBuilder.delayedMillis(0L);
                builderNewBuilder.stageListener(null);
                builderNewBuilder.trace("CN_POP");
                data.LJIIL = builderNewBuilder;
                data.LJIILJJIL = 0L;
                AbstractC478120IiF abstractC478120IiF2 = c1hbl.LIZ;
                Intrinsics.checkNotNullParameter(abstractC478120IiF2, "<set-?>");
                data.LJIILIIL = abstractC478120IiF2;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            if (Intrinsics.areEqual(builder3, data.LJIJI)) {
                str = "CN_RESUME ";
            } else {
                str = "CN_NEXT ";
            }
            sb.append(str);
            String strLJII = LJII(data);
            if (strLJII == null) {
                strLJII = "";
            }
            sb.append(strLJII);
            builder3.trace(StringBuilderCache.release(sb));
        }
        if (data.LJIJI != null) {
            C478130IiG c478130IiG = C478130IiG.LIZ;
            Intrinsics.checkNotNullParameter(c478130IiG, "<set-?>");
            data.LJIILIIL = c478130IiG;
            data.LJIJI = null;
        }
        BdpTask bdpTaskLIZ = linkChain.LIZ(data);
        if (bdpTaskLIZ != null) {
            data.LJIIZILJ = builder3;
            BdpPool.execute(bdpTaskLIZ);
            return null;
        }
        return linkChain;
    }
}
