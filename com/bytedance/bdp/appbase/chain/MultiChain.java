package com.bytedance.bdp.appbase.chain;

import X.AbstractC2388711IWc;
import X.C1HBJ;
import X.C2334021GHt;
import X.C473350IaY;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MultiChain<T, R extends AbstractC2388711IWc> extends LinkChain<T, R> {
    public final Chain<?>[] LJIIJ;
    public final boolean LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public Chain<Object> LJIILJJIL;

    @Override // com.bytedance.bdp.appbase.chain.LinkChain
    public final LinkChain<?, ?> LJFF(final Flow data) {
        BdpTask.Builder builder;
        Intrinsics.checkNotNullParameter(data, "data");
        if (LJ(data)) {
            return LJI(data);
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicInteger atomicInteger = new AtomicInteger(this.LJIIJ.length);
        final Object[] objArr = new Object[this.LJIIJ.length];
        data.LIZIZ(Chain.Companion.create().catchJava(Throwable.class, new C473350IaY((MultiChain$doTask$1) new Function2<Flow, Throwable, Object>() { // from class: com.bytedance.bdp.appbase.chain.MultiChain$doTask$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Flow flow, Throwable th) throws Throwable {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                throw it;
            }
        })));
        final Map<String, Object> all = data.getAll();
        Chain<?>[] chainArr = this.LJIIJ;
        int length = chainArr.length;
        final int i = 0;
        int i2 = 0;
        while (i2 < length) {
            Chain<?> chain = chainArr[i2];
            int i3 = i + 1;
            if (atomicBoolean.get()) {
                return null;
            }
            Chain<Object> chainCreate = Chain.Companion.create();
            if (this.LJIIJJI && (builder = data.LJIIZILJ) != null) {
                BdpTask.Builder builderNewBuilder = builder.build().newBuilder();
                builderNewBuilder.delayedMillis(0L);
                builderNewBuilder.stageListener(null);
                builderNewBuilder.trace("MultiChain Post Task");
                chainCreate.postOnTask(builderNewBuilder);
            }
            chainCreate.join(new ALambdaS972S0100000_35(chain, (Chain<?>) 21)).map(new ALambdaS987S0100000_51(this, 32)).catchJava(Throwable.class, new C473350IaY(new ALambdaS987S0100000_51(this, 33))).join(new ALambdaS987S0100000_51(this, 34)).start(new Function1<Flow, Unit>() { // from class: com.bytedance.bdp.appbase.chain.MultiChain$doTask$2$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Flow flow) {
                    Flow child = flow;
                    Intrinsics.checkNotNullParameter(child, "child");
                    C2334021GHt c2334021GHt = new C2334021GHt(objArr, atomicInteger, data, atomicBoolean, i);
                    child.LIZIZ = Integer.valueOf(data.LIZ);
                    child.setStartTraceLines(0);
                    data.LIZ(child);
                    child.put(this.LJIIL, c2334021GHt);
                    Map<String, ? extends Object> map = all;
                    if (map != null) {
                        child.putAll(map);
                    }
                    return Unit.INSTANCE;
                }
            });
            i2++;
            i = i3;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiChain(Chain<?>[] list, boolean z) {
        super(AFLambdaS464S0000000_50.get$arr$(0));
        Intrinsics.checkNotNullParameter(list, "list");
        this.LJIIJ = list;
        this.LJIIJJI = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append("_#m-info#_");
        this.LJIIL = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZIZ);
        sb2.append("_#m-result#_");
        this.LJIILIIL = StringBuilderCache.release(sb2);
    }

    public final void LJIIJJI(C2334021GHt c2334021GHt, C1HBJ c1hbj) {
        synchronized (c2334021GHt.LIZJ) {
            if (c2334021GHt.LIZLLL.get()) {
                return;
            }
            c2334021GHt.LIZLLL.set(true);
            Flow flow = c2334021GHt.LIZJ;
            flow.LIZLLL = c1hbj;
            flow.LJ = c1hbj;
            if (!flow.LJIIJ) {
                flow.LIZJ();
            }
            LinkChain<?, ?> linkChainLJI = LJI(c2334021GHt.LIZJ);
            if (linkChainLJI != null) {
                LinkChain<?, ?> linkChainLIZJ = LIZJ(c2334021GHt.LIZJ, linkChainLJI);
                if (linkChainLIZJ != null) {
                    linkChainLIZJ.LIZIZ(c2334021GHt.LIZJ);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("error!", c1hbj.LIZ);
        }
    }
}
