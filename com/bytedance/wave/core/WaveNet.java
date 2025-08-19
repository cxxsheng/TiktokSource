package com.bytedance.wave.core;

import X.AbstractC745160T4t;
import X.AbstractC745490T6a;
import X.AbstractC745520T6d;
import X.C0T42;
import X.C0T5O;
import X.C0T6V;
import X.C0T6W;
import X.C0T6X;
import X.C0T6Y;
import X.C0T6Z;
import X.C0T72;
import X.C0T73;
import X.C1I44;
import X.C1I46;
import X.C1I4L;
import X.C2381261I3l;
import X.C2381281I3n;
import X.C2381311I3q;
import X.C2381351I3u;
import X.InterfaceC2381381I3x;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.ALambdaS988S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class WaveNet {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final C0T72 LIZ;
    public Executor LIZIZ;
    public Executor LIZJ;
    public Executor LIZLLL;
    public final List<Object> LJ;
    public final List<Object> LJFF;
    public final C2381351I3u LJI;
    public final String LJII;
    public final WaveNode[] LJIIIIZZ;

    public final C1I46 LIZJ() {
        T t2 = this.LJI.LIZJ.LIZ;
        if (t2 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("invoker");
        }
        return (C1I46) t2;
    }

    public final void LJII() {
        LJ(new ALambdaS936S0100000_52(this, 96));
    }

    public final void LIZ(C0T73 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LJ(new ALambdaS491S0200000_18(this, observer, 0));
    }

    public final void LIZIZ(Object obj) {
        LJ(new ALambdaS524S0200000_52(this, obj, 9));
    }

    public final void LJ(Function1<? super C0T5O, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LIZLLL(this.LIZIZ, action);
    }

    public final void LJI(AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALambdaS936S0100000_52 aLambdaS936S0100000_52 = new ALambdaS936S0100000_52(this, 95);
        LIZLLL(this.LIZLLL, new ALambdaS491S0200000_18(this, event, 1));
        if (aLambdaS936S0100000_52.invoke$0(event)) {
            this.LJI.LJFF(null);
        }
    }

    public static void LIZLLL(Executor executor, final Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        final C0T5O c0t5o = new C0T5O(0);
        if (executor == null) {
            action.invoke(c0t5o);
        } else {
            executor.execute(new Runnable() { // from class: X.1I3p
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    action.invoke(c0t5o);
                }
            });
        }
    }

    public static void LJFF(WaveNet waveNet, Object info) {
        DispatchPath dispatchPath = DispatchPath.ALL;
        waveNet.getClass();
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(dispatchPath, "dispatchPath");
        waveNet.LJ(new WaveNet$sendMsg$1(waveNet, info, dispatchPath, new C0T5O(0)));
    }

    public final void LJIIIIZZ(Function1 action, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (WaveNode waveNode : this.LJIIIIZZ) {
            ((WaveNet$travel$1) new Function4<WaveNode, Set<WaveNode>, Boolean, Function1<? super WaveNode, ? extends Unit>, Unit>() { // from class: com.bytedance.wave.core.WaveNet$travel$1
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(WaveNode waveNode2, Set<WaveNode> set, Boolean bool, Function1<? super WaveNode, ? extends Unit> function1) {
                    invoke(waveNode2, set, bool.booleanValue(), (Function1<? super WaveNode, Unit>) function1);
                    return Unit.INSTANCE;
                }

                public final void invoke(WaveNode startNode, Set<WaveNode> traveled, boolean z2, Function1<? super WaveNode, Unit> action2) {
                    Intrinsics.checkNotNullParameter(startNode, "startNode");
                    Intrinsics.checkNotNullParameter(traveled, "traveled");
                    Intrinsics.checkNotNullParameter(action2, "action");
                    if (!traveled.contains(startNode)) {
                        if (z2 || startNode.LIZJ().LIZIZ) {
                            traveled.add(startNode);
                            action2.invoke(startNode);
                            if (z2 || (startNode.LIZJ() instanceof C1I44)) {
                                Iterator<WaveNode> it = startNode.LIZ.LIZIZ.iterator();
                                while (it.hasNext()) {
                                    invoke(it.next(), traveled, z2, action2);
                                }
                            }
                        }
                    }
                }
            }).invoke(waveNode, linkedHashSet, z, (Function1<? super WaveNode, Unit>) action);
        }
    }

    public WaveNet(String tag, WaveNode... startNodes) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(startNodes, "startNodes");
        this.LJII = tag;
        this.LJIIIIZZ = startNodes;
        for (WaveNode waveNode : startNodes) {
            C2381281I3n c2381281I3n = waveNode.LIZ;
            c2381281I3n.getClass();
            c2381281I3n.LIZJ = this;
        }
        this.LIZ = new C0T72();
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJI = new C2381351I3u(this.LJII, AFLambdaS412S0000000_52.get$arr$(22), new InterfaceC2381381I3x() { // from class: com.bytedance.wave.core.WaveNet$stateMachine$2
            @Override // X.InterfaceC2381381I3x
            public final void onStart() {
                WaveNet waveNet = this.LIZ;
                waveNet.LJI(new C0T6X(waveNet.LJII, new C0T42(waveNet.LJ), new C0T5O(0)));
                WaveNet waveNet2 = this.LIZ;
                waveNet2.getClass();
                if (!new ALambdaS883S0100000_52(waveNet2, 52).invoke$0()) {
                    C2381261I3l tag2 = C2381261I3l.LIZ;
                    ALambdaS988S0100000_52 aLambdaS988S0100000_52 = new ALambdaS988S0100000_52(waveNet2, 70);
                    Intrinsics.checkNotNullParameter(tag2, "tag");
                    C2381311I3q c2381311I3q = new C2381311I3q(tag2, new ALambdaS868S0100000_37(aLambdaS988S0100000_52, 269));
                    WaveNode waveNode2 = new WaveNode(c2381311I3q.LIZIZ, c2381311I3q.LIZJ);
                    waveNode2.LIZIZ = c2381311I3q.LIZ;
                    waveNet2.LJIIIIZZ(new ALambdaS936S0100000_52(waveNode2, 91), true);
                    for (WaveNode waveNode3 : this.LIZ.LJIIIIZZ) {
                        waveNode3.LJ();
                    }
                    return;
                }
                throw new WaveInternalException("net has circle", String.valueOf(777003), null);
            }

            @Override // X.InterfaceC2381381I3x
            public final void LIZ(Object obj) {
                if (this.LIZ.LIZJ() instanceof C1I4L) {
                    WaveNet waveNet = this.LIZ;
                    waveNet.LJI(new AbstractC745490T6a(waveNet.LJII, new C0T5O(0), obj) { // from class: X.0T6c
                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(this.LIZ);
                            sb.append(" Msg-NetFailedFinish info:");
                            sb.append(this.LIZJ);
                            return StringBuilderCache.release(sb);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(sourceTag, obj, happenTime);
                            Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
                            Intrinsics.checkNotNullParameter(happenTime, "happenTime");
                        }
                    });
                } else {
                    WaveNet waveNet2 = this.LIZ;
                    waveNet2.LJI(new C0T6Y(waveNet2.LJII, new C0T5O(0), obj));
                }
            }

            @Override // X.InterfaceC2381381I3x
            public final void LIZJ(AbstractC745160T4t cause) {
                Intrinsics.checkNotNullParameter(cause, "cause");
                WaveNet waveNet = this.LIZ;
                waveNet.LJI(new C0T6W(waveNet.LJII, new C0T5O(0), cause));
                WaveNetKt.LIZIZ(this.LIZ, new ALambdaS936S0100000_52(cause, 97));
            }

            @Override // X.InterfaceC2381381I3x
            public final void LJI(WaveException e, boolean z, C0T5O happenTime) {
                Intrinsics.checkNotNullParameter(e, "e");
                Intrinsics.checkNotNullParameter(happenTime, "happenTime");
                WaveNet waveNet = this.LIZ;
                waveNet.LJI(new C0T6Z(waveNet.LJII, e, happenTime));
                WaveNetKt.LIZIZ(this.LIZ, new ALambdaS936S0100000_52(e, 98));
            }

            @Override // X.InterfaceC2381381I3x
            public final void LJIIIIZZ(Object obj, boolean z, boolean z2, C0T5O happenTime) {
                Intrinsics.checkNotNullParameter(happenTime, "happenTime");
                WaveNet waveNet = this.LIZ;
                waveNet.LJI(new C0T6V(waveNet.LJII, obj, z, happenTime));
            }
        });
    }
}
