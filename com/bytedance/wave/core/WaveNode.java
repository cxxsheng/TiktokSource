package com.bytedance.wave.core;

import X.AbstractC2381391I3y;
import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T5O;
import X.C1I40;
import X.C1I41;
import X.C1I43;
import X.C1I44;
import X.C1I47;
import X.C2381281I3n;
import X.C2381321I3r;
import X.C2381351I3u;
import X.C2381401I3z;
import X.InterfaceC753430TaE;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.ALambdaS132S1200000_52;
import kotlin.jvm.internal.ALambdaS274S0300000_52;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS71S0210000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class WaveNode {
    public static final /* synthetic */ int LJII = 0;
    public final C2381281I3n LIZ;
    public AbstractC2381391I3y LIZIZ;
    public volatile AbstractC753930Tb2 LIZJ;
    public volatile boolean LIZLLL;
    public final C2381351I3u LJ;
    public final Object LJFF;
    public final Function0<AbstractC753930Tb2> LJI;

    public final C1I47 LIZJ() {
        T t2 = this.LJ.LIZJ.LIZ;
        if (t2 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("invoker");
        }
        return (C1I47) t2;
    }

    public final void LJ() {
        Set<WaveNode> set = this.LIZ.LIZ;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<WaveNode> it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next().LIZJ() instanceof C1I44)) {
                    return;
                }
            }
        }
        this.LJ.start();
    }

    public final class CancelCallback implements InterfaceC753430TaE {
        public CancelCallback() {
        }

        @Override // X.InterfaceC753430TaE
        public final void LIZ(Object obj) {
            WaveNode.this.LIZ.LIZ(new ALambdaS524S0200000_52(this, obj, 10));
        }
    }

    public final class StartNodeCallback implements C0R93 {
        public StartNodeCallback() {
        }

        @Override // X.C0R93
        public final void LIZIZ(Object obj, boolean z) {
            WaveNode.this.LIZ.LIZ(new ALambdaS71S0210000_52(this, obj, z, 0));
        }

        @Override // X.C0R93
        public final void LIZ(Object info, DispatchPath dispatchPath) {
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(dispatchPath, "dispatchPath");
            WaveNode.this.LIZ.LIZ(new ALambdaS274S0300000_52(this, info, dispatchPath, 5));
        }

        @Override // X.C0R93
        public final void LIZJ(final int i, final Throwable t2) {
            Intrinsics.checkNotNullParameter(t2, "t");
            WaveNode.this.LIZ.LIZ(new Function1<C0T5O, Unit>() { // from class: com.bytedance.wave.core.WaveNode$StartNodeCallback$setFailed$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C0T5O c0t5o) {
                    C0T5O it = c0t5o;
                    Intrinsics.checkNotNullParameter(it, "it");
                    WaveNode.this.LJ.LJ(new WaveException(WaveNode.this.LJFF, t2, i, ""), it);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void LIZ(WaveNode... nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        LIZIZ(false, (WaveNode[]) Arrays.copyOf(nodes, nodes.length));
    }

    public final void LIZLLL(Object info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LJFF("onMsg", new ALambdaS524S0200000_52(this, info, 11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WaveNode(Object tag, Function0<? extends AbstractC753930Tb2> gen2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(gen2, "gen");
        this.LJFF = tag;
        this.LJI = gen2;
        this.LIZ = new C2381281I3n(this);
        this.LIZIZ = C2381401I3z.LIZ;
        this.LJ = new C2381351I3u(tag, AFLambdaS412S0000000_52.get$arr$(23), new WaveNode$stateMachine$2(this));
    }

    public final boolean LIZIZ(boolean z, WaveNode... nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        C2381281I3n c2381281I3n = this.LIZ;
        WaveNode[] nodes2 = (WaveNode[]) Arrays.copyOf(nodes, nodes.length);
        c2381281I3n.getClass();
        Intrinsics.checkNotNullParameter(nodes2, "nodes");
        WaveNet waveNet = c2381281I3n.LIZJ;
        if (waveNet != null && waveNet.LIZJ().LIZIZ && !z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2381281I3n.LIZLLL.LJFF);
            sb.append(" add depend failed cause net is started");
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            C1I41 c1i41 = C2381321I3r.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("WaveKey: ");
            sb2.append(msg);
            c1i41.log(StringBuilderCache.release(sb2));
            return false;
        }
        for (WaveNode waveNode : nodes2) {
            c2381281I3n.LIZ.add(waveNode);
            waveNode.LIZ.LIZIZ.add(c2381281I3n.LIZLLL);
        }
        return true;
    }

    public final void LJFF(String str, Function1<? super C0T5O, Unit> function1) {
        Executor executor;
        C2381281I3n c2381281I3n = this.LIZ;
        ALambdaS132S1200000_52 aLambdaS132S1200000_52 = new ALambdaS132S1200000_52(this, function1, str, 1);
        c2381281I3n.getClass();
        AbstractC2381391I3y abstractC2381391I3y = c2381281I3n.LIZLLL.LIZIZ;
        if (Intrinsics.areEqual(abstractC2381391I3y, C2381401I3z.LIZ)) {
            WaveNet waveNet = c2381281I3n.LIZJ;
            if (waveNet == null) {
                Intrinsics.throwUninitializedPropertyAccessException("net");
            }
            executor = waveNet.LIZJ;
        } else {
            if (!Intrinsics.areEqual(abstractC2381391I3y, C1I40.LIZ)) {
                if (abstractC2381391I3y instanceof C1I43) {
                    abstractC2381391I3y.getClass();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            executor = null;
        }
        WaveNet waveNet2 = c2381281I3n.LIZJ;
        if (waveNet2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
        }
        waveNet2.getClass();
        WaveNet.LIZLLL(executor, aLambdaS132S1200000_52);
    }
}
