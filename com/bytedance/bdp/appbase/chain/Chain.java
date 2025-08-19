package com.bytedance.bdp.appbase.chain;

import X.C473350IaY;
import X.C478100IiD;
import X.C478110IiE;
import X.C478130IiG;
import X.C478140IiH;
import X.C478150IiI;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS586S0200000_10;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS94S0100100_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class Chain<R> extends LinkChain<Object, R> {
    public static final Companion Companion = new Companion();
    public static final AtomicInteger LJIIJJI = new AtomicInteger(0);
    public final ArrayList<LinkChain<?, ?>> LJIIJ;

    @JvmStatic
    public static final Chain<Object> create() {
        return Companion.create();
    }

    @JvmStatic
    public static final <N> Chain<N> simple(N n) {
        return Companion.simple(n);
    }

    public final MultiOptional<R> asMulti() {
        return new MultiOptional<>(this);
    }

    public final Chain<R> postOnCPU() {
        postOnCPU(0L);
        return this;
    }

    public final Chain<R> postOnIO() {
        postOnIO(0L);
        return this;
    }

    public final Chain<R> runOnAsync() {
        runOnAsync(null);
        return this;
    }

    public final R getOrThrow() {
        return LJIIL(0L, TimeUnit.MILLISECONDS);
    }

    public Chain() {
        super(AFLambdaS424S0000000_11.get$arr$(90));
        this.LJIIJ = new ArrayList<>();
    }

    public final LinkChain<?, ?> LJIIJJI() {
        LinkChain<?, ?> linkChain;
        ArrayList<LinkChain<?, ?>> arrayList = this.LJIIJ;
        if ((!arrayList.isEmpty()) && (linkChain = arrayList.get(CollectionsKt__CollectionsKt.getLastIndex(arrayList))) != null) {
            return linkChain;
        }
        throw new IllegalStateException("can not option empty chain!");
    }

    public final R getOrNull() {
        try {
            return getOrThrow();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.cha5.Chain", "gornu", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final Chain<R> postOnMain() {
        LJIIJJI().LJIIJ(C478130IiG.LIZ);
        LJIIJJI().LJIIIIZZ = 0L;
        LJIIJJI().LJIIIIZZ().onMain();
        return this;
    }

    public final Chain<R> postOnOWN() {
        LJIIJJI().LJIIJ(C478130IiG.LIZ);
        LJIIJJI().LJIIIIZZ = 0L;
        LJIIJJI().LJIIIIZZ().onOWN();
        return this;
    }

    public final Chain<R> runOnCPU() {
        LJIIJJI().LJIIJ(C478140IiH.LIZ);
        LJIIJJI().LJIIIIZZ = 0L;
        LJIIJJI().LJIIIIZZ().onCPU();
        return this;
    }

    public final Chain<R> runOnIO() {
        LJIIJJI().LJIIJ(C478140IiH.LIZ);
        LJIIJJI().LJIIIIZZ = 0L;
        LJIIJJI().LJIIIIZZ().onIO();
        return this;
    }

    public final Chain<R> runOnLogic() {
        LJIIJJI().LJIIJ(C478140IiH.LIZ);
        LJIIJJI().LJIIIIZZ().onLogic();
        return this;
    }

    public final Chain<R> runOnMain() {
        LJIIJJI().LJIIJ(C478140IiH.LIZ);
        LJIIJJI().LJIIIIZZ().onMain();
        return this;
    }

    public final Chain<R> runOnOWN() {
        LJIIJJI().LJIIJ(C478140IiH.LIZ);
        LJIIJJI().LJIIIIZZ = 0L;
        LJIIJJI().LJIIIIZZ().onOWN();
        return this;
    }

    public static final class Companion {
        @JvmStatic
        public final Chain<Object> create() {
            return new Chain().map(AFLambdaS424S0000000_11.get$arr$(91));
        }

        @JvmStatic
        public final <N> Chain<N> create(Function1<? super Flow, ? extends N> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            return new Chain().map(new ALambdaS948S0100000_11((Function1) block, 194));
        }

        @JvmStatic
        public final <N> Chain<N> simple(N n) {
            return new Chain().map(new ALambdaS948S0100000_11(n, 195));
        }
    }

    @Override // com.bytedance.bdp.appbase.chain.LinkChain
    public final LinkChain<?, ?> LJIIIZ() {
        int i = this.LIZJ;
        LinkChain<?, ?> linkChain = this.LIZLLL;
        ArrayList<LinkChain<?, ?>> arrayList = this.LJIIJ;
        if (arrayList.size() > 0) {
            if (!arrayList.isEmpty()) {
                ListIterator<LinkChain<?, ?>> listIterator = arrayList.listIterator(arrayList.size());
                while (listIterator.hasPrevious()) {
                    LinkChain<?, ?> linkChainPrevious = listIterator.previous();
                    linkChainPrevious.LIZLLL = linkChain;
                    linkChainPrevious.LIZJ = i;
                    linkChain = linkChainPrevious;
                }
            }
            linkChain = arrayList.get(0);
        }
        return linkChain;
    }

    @Override // com.bytedance.bdp.appbase.chain.LinkChain
    public final LinkChain<?, ?> LJFF(Flow data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return LJI(data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <N> ListOptional<N> asList(Function2<? super Flow, ? super R, ? extends List<? extends N>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new ListOptional<>(map(block));
    }

    public final <N> Chain<N> certain(Function3<? super Flow, ? super R, ? super Throwable, ? extends N> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return LJIILIIL(new CertainChain(block));
    }

    public final Chain<R> lock(Object lock) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        lock(lock, 1);
        return this;
    }

    public final <N> Chain<N> map(Function2<? super Flow, ? super R, ? extends N> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return LJIILIIL(new LinkChain<>(block));
    }

    public final Chain<R> trace(String trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (BdpTrace.ENABLE) {
            LJIIJJI().LJ = trace;
        }
        return this;
    }

    public final <N> Chain<N> waitIfAbsent(AbsentValue<N> absentValue) {
        Intrinsics.checkNotNullParameter(absentValue, "absentValue");
        return waitIfAbsent(absentValue, 0L);
    }

    public final <N> Chain<N> LJIILIIL(LinkChain<? super R, N> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Chain<N> chain = new Chain<>();
        chain.LJIIJ.addAll(this.LJIIJ);
        chain.LJIIJ.add(c);
        return chain;
    }

    public final <N> ListOptional<N> asList(ICnCall<R, List<N>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return asList(new ALambdaS948S0100000_11((ICnCall) block, 196));
    }

    public final Chain<R> catchCancel(ICnCall<CancelEvent, R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return catchCancel(new ALambdaS948S0100000_11((ICnCall) block, 198));
    }

    public final <N> Chain<N> certain(ICertainCall<R, N> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return certain(new ALambdaS998S0100000_11(block, 11));
    }

    public final <N> Chain<N> join(Function2<? super Flow, ? super R, Chain<N>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return map(new ALambdaS948S0100000_11((Function2) block, 201)).map(AFLambdaS424S0000000_11.get$arr$(93));
    }

    public final <N> Chain<N> map(ICnCall<R, N> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return map(new ALambdaS948S0100000_11((ICnCall) block, 203));
    }

    public final <N extends R> Chain<N> nullJoin(Function2<? super Flow, ? super R, Chain<N>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return map(new ALambdaS948S0100000_11((Function2) block, 205)).map(AFLambdaS424S0000000_11.get$arr$(95));
    }

    public final Chain<R> onLifecycle(LifecycleOwner lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        LJIIJJI().LJIIIIZZ().lifecycle(lifecycle);
        return this;
    }

    public final Chain<R> onLifecycleOnlyDestroy(LifecycleOwner lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        LJIIJJI().LJIIIIZZ().lifecycleOnlyDestroy(lifecycle);
        return this;
    }

    public final Chain<R> postOnCPU(long j) {
        LJIIJJI().LJIIJ(C478130IiG.LIZ);
        LJIIJJI().LJIIIIZZ = j;
        LJIIJJI().LJIIIIZZ().onCPU();
        return this;
    }

    public final Chain<R> postOnIO(long j) {
        LJIIJJI().LJIIJ(C478130IiG.LIZ);
        LJIIJJI().LJIIIIZZ = j;
        LJIIJJI().LJIIIIZZ().onIO();
        return this;
    }

    public final Chain<R> postOnLogic(long j) {
        LJIIJJI().LJIIJ(C478130IiG.LIZ);
        LJIIJJI().LJIIIIZZ = j;
        LJIIJJI().LJIIIIZZ().onLogic();
        return this;
    }

    public final Chain<R> runOnAsync(BdpTask.Builder builder) {
        if (builder == null) {
            runOnCPU();
        } else {
            runOnTask(builder);
        }
        LJIIJJI().LJIIJ(C478150IiI.LIZ);
        return this;
    }

    public final Chain<R> unlock(Object lock) {
        Object obj;
        Intrinsics.checkNotNullParameter(lock, "lock");
        LinkChain<?, ?> linkChainLJIIJJI = LJIIJJI();
        C478100IiD c478100IiD = linkChainLJIIJJI.LJFF;
        if (c478100IiD != null) {
            obj = c478100IiD.LIZ;
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, lock)) {
            linkChainLJIIJJI.LJFF = null;
            return this;
        }
        linkChainLJIIJJI.LJI = lock;
        return this;
    }

    public final Chain<R> catchCancel(Function2<? super Flow, ? super CancelEvent, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return catchJava(CancelEvent.class, new C473350IaY(new ALambdaS948S0100000_11((Function2) block, 197)));
    }

    public final <N> Chain<N> join(IJoinCall<R, N> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return join(new ALambdaS948S0100000_11((IJoinCall) block, 202));
    }

    public final Chain<R> postOnTask(BdpTask.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        LJIIJJI().LJIIJ(C478130IiG.LIZ);
        LJIIJJI().LJIIIIZZ = builder.build().delayMillis;
        LJIIJJI().LJII = builder;
        return this;
    }

    public final Chain<R> runOnTask(BdpTask.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        LJIIJJI().LJIIJ(C478140IiH.LIZ);
        LJIIJJI().LJIIIIZZ = builder.build().delayMillis;
        LJIIJJI().LJII = builder;
        return this;
    }

    public final <M extends Throwable> Chain<R> catchJava(Class<M> cls, ICnCall<M, R> block) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(block, "block");
        return (Chain<R>) LJIILIIL(new CatchChain(cls, new ALambdaS948S0100000_11((ICnCall) block, 199)));
    }

    public final <N, C> Chain<N> foldJoin(C c, Function3<? super Flow, ? super R, ? super Accumulate<C>, Chain<N>> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return map(new ALambdaS587S0200000_11(c, block, (Function3<? super Flow, ? super R, ? super Accumulate<Function3<? super Flow, ? super R, ? super Accumulate<C>, Chain<N>>>, Chain<N>>) 85)).map(AFLambdaS424S0000000_11.get$arr$(92));
    }

    public final <N> Chain<N> mapIfAbsent(AbsentValue<N> absentValue, Function2<? super Flow, ? super R, ? extends N> block) {
        Intrinsics.checkNotNullParameter(absentValue, "absentValue");
        Intrinsics.checkNotNullParameter(block, "block");
        return joinIfAbsent(absentValue, new ALambdaS948S0100000_11((Function2) block, 204));
    }

    public final <N> Chain<N> waitIfAbsent(AbsentValue<N> absentValue, long j) {
        Intrinsics.checkNotNullParameter(absentValue, "absentValue");
        return map(new ALambdaS94S0100100_11(absentValue, j, 4));
    }

    public final R getOrNull(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        try {
            return LJIIL(j, unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.cha5.Chain", "gornu", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final <N> Chain<N> joinIfAbsent(AbsentValue<N> absentValue, Function2<? super Flow, ? super R, Chain<N>> block) {
        Intrinsics.checkNotNullParameter(absentValue, "absentValue");
        Intrinsics.checkNotNullParameter(block, "block");
        return map(new ALambdaS587S0200000_11(absentValue, block, 87)).map(AFLambdaS424S0000000_11.get$arr$(94));
    }

    public final Chain<R> lock(Object lock, int i) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        LinkChain<?, ?> linkChainLJIIJJI = LJIIJJI();
        if (Intrinsics.areEqual(linkChainLJIIJJI.LJI, lock)) {
            linkChainLJIIJJI.LJI = null;
        }
        linkChainLJIIJJI.LJFF = new C478100IiD(lock, Math.max(1, i));
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.InterruptedException, java.lang.Throwable] */
    public final R LJIIL(long j, TimeUnit unit) throws Throwable {
        Intrinsics.checkNotNullParameter(unit, "unit");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        map(new ALambdaS587S0200000_11(objectRef, (Ref.ObjectRef<String>) countDownLatch, (CountDownLatch) 86)).catchJava(Throwable.class, new C473350IaY(new ALambdaS586S0200000_10(objectRef2, (Ref.ObjectRef<Throwable>) countDownLatch, (CountDownLatch) 0))).start(AFLambdaS364S0000000_11.get$arr$(14));
        try {
            if (j <= 0) {
                countDownLatch.await();
            } else {
                countDownLatch.await(j, unit);
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.cha5.Chain", "getOrThrow", "java/lang/InterruptedException", ProfileManager.VERSION);
            objectRef2.element = e;
        }
        C478110IiE c478110IiE = (C478110IiE) objectRef.element;
        if (c478110IiE != null) {
            return (R) c478110IiE.LIZ;
        }
        Throwable th = (Throwable) objectRef2.element;
        if (th != null) {
            throw th;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chain wait(");
        sb.append(j);
        sb.append("ms)");
        throw new TimeoutException(StringBuilderCache.release(sb));
    }
}
