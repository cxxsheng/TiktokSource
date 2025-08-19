package com.bytedance.bdp.appbase.chain;

import X.C1HBJ;
import X.C2334011GHs;
import X.C473350IaY;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS125S0400000_51;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class FlatChain<T, R> extends LinkChain<List<? extends T>, List<? extends R>> {
    public final Function2<Flow, T, R> LJIIJ;
    public final boolean LJIIJJI;
    public final String LJIIL;
    public Chain<R> LJIILIIL;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.bdp.appbase.chain.LinkChain
    public final LinkChain<?, ?> LJFF(Flow data) {
        BdpTask.Builder builder;
        Intrinsics.checkNotNullParameter(data, "data");
        if (LJ(data)) {
            return LJI(data);
        }
        Object obj = data.LIZLLL;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<T of com.bytedance.bdp.appbase.chain.FlatChain>");
        List list = (List) obj;
        Object[] objArr = new Object[list.size()];
        if (list.isEmpty()) {
            data.LIZLLL = ArraysKt___ArraysKt.toList(objArr);
            return LJI(data);
        }
        data.LIZIZ(Chain.Companion.create().catchJava(Throwable.class, new C473350IaY((FlatChain$doTask$1) new Function2<Flow, Throwable, Object>() { // from class: com.bytedance.bdp.appbase.chain.FlatChain$doTask$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Flow flow, Throwable th) throws Throwable {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                throw it;
            }
        })));
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicInteger atomicInteger = new AtomicInteger(list.size());
        Map<String, Object> all = data.getAll();
        int i = 0;
        for (T t2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (atomicBoolean.get()) {
                return null;
            }
            C2334011GHs c2334011GHs = new C2334011GHs(objArr, atomicInteger, data, atomicBoolean, t2, i);
            Chain<R> map = this.LJIILIIL;
            if (map == null) {
                Chain<Object> chainCreate = Chain.Companion.create();
                if (this.LJIIJJI && (builder = data.LJIIZILJ) != null) {
                    BdpTask.Builder builderNewBuilder = builder.build().newBuilder();
                    builderNewBuilder.delayedMillis(0L);
                    builderNewBuilder.stageListener(null);
                    builderNewBuilder.trace("FlatChain Post Task");
                    chainCreate.postOnTask(builderNewBuilder);
                }
                map = chainCreate.map(new ALambdaS987S0100000_51(this, (FlatChain<Object, Object>) 29)).catchJava(Throwable.class, new C473350IaY(new ALambdaS987S0100000_51(this, (FlatChain<Object, Object>) 30))).map(new ALambdaS987S0100000_51(this, (FlatChain<Object, Object>) 31));
                this.LJIILIIL = map;
            }
            map.start(new ALambdaS125S0400000_51(data, (Flow) this, c2334011GHs, (Map) all, (Map<String, ? extends Object>) 1));
            i = i2;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlatChain(Function2<? super Flow, ? super T, ? extends R> flatBlock, boolean z) {
        super(AFLambdaS424S0000000_11.get$arr$(96));
        Intrinsics.checkNotNullParameter(flatBlock, "flatBlock");
        this.LJIIJ = flatBlock;
        this.LJIIJJI = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append("_#f-info#_");
        this.LJIIL = StringBuilderCache.release(sb);
    }

    public final void LJIIJJI(C2334011GHs<T> c2334011GHs, C1HBJ c1hbj) {
        synchronized (c2334011GHs.LIZJ) {
            if (c2334011GHs.LIZLLL.get()) {
                return;
            }
            c2334011GHs.LIZLLL.set(true);
            Flow flow = c2334011GHs.LIZJ;
            flow.LIZLLL = c1hbj;
            flow.LJ = c1hbj;
            if (!flow.LJIIJ) {
                flow.LIZJ();
            }
            LinkChain<?, ?> linkChainLJI = LJI(c2334011GHs.LIZJ);
            if (linkChainLJI != null) {
                LinkChain<?, ?> linkChainLIZJ = LIZJ(c2334011GHs.LIZJ, linkChainLJI);
                if (linkChainLIZJ != null) {
                    linkChainLIZJ.LIZIZ(c2334011GHs.LIZJ);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("error!", c1hbj.LIZ);
        }
    }
}
