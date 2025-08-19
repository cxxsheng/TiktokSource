package com.bytedance.wave.core;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0T42;
import X.C0T5O;
import X.C0T6V;
import X.C0T6W;
import X.C0T6X;
import X.C0T6Y;
import X.C0T6Z;
import X.C0TX6;
import X.C1I44;
import X.C1I47;
import X.C2381261I3l;
import X.C2381281I3n;
import X.C2381321I3r;
import X.InterfaceC2381381I3x;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode.StartNodeCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class WaveNode$stateMachine$2 implements InterfaceC2381381I3x {
    public final /* synthetic */ WaveNode LIZ;

    @Override // X.InterfaceC2381381I3x
    public final void onStart() {
        C2381281I3n c2381281I3n = this.LIZ.LIZ;
        c2381281I3n.getClass();
        ArrayList arrayList = new ArrayList();
        if (c2381281I3n.LIZ.isEmpty()) {
            WaveNet waveNet = c2381281I3n.LIZJ;
            if (waveNet == null) {
                Intrinsics.throwUninitializedPropertyAccessException("net");
            }
            arrayList.addAll(waveNet.LJFF);
        }
        WaveNet waveNet2 = c2381281I3n.LIZJ;
        if (waveNet2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
        }
        arrayList.addAll(waveNet2.LJ);
        Set<WaveNode> set = c2381281I3n.LIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<WaveNode> it = set.iterator();
        while (it.hasNext()) {
            C1I47 c1i47LIZJ = it.next().LIZJ();
            if (c1i47LIZJ != null) {
                Object obj = ((C1I44) c1i47LIZJ).LIZJ;
                if (obj != null) {
                    arrayList2.add(obj);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.wave.core.NodeState.Finish.TotalFinish.Success");
            }
        }
        arrayList.addAll(arrayList2);
        C0T42 c0t42 = new C0T42(arrayList);
        if (Intrinsics.areEqual(this.LIZ.LJFF, C2381261I3l.LIZ)) {
            WaveNode waveNode = this.LIZ;
            waveNode.LIZJ = waveNode.LJI.invoke();
            AbstractC753930Tb2 abstractC753930Tb2 = this.LIZ.LIZJ;
            Intrinsics.checkNotNull(abstractC753930Tb2);
            abstractC753930Tb2.LIZJ(c0t42, this.LIZ.new StartNodeCallback());
            return;
        }
        WaveNode waveNode2 = this.LIZ;
        waveNode2.LIZ.LIZIZ(new C0T6X(waveNode2.LJFF, c0t42, new C0T5O(0)));
        this.LIZ.LJFF("onStart", new ALambdaS524S0200000_52(this, c0t42, 13));
    }

    public WaveNode$stateMachine$2(WaveNode waveNode) {
        this.LIZ = waveNode;
    }

    @Override // X.InterfaceC2381381I3x
    public final void LIZ(Object obj) {
        if (Intrinsics.areEqual(this.LIZ.LJFF, C2381261I3l.LIZ)) {
            return;
        }
        WaveNode waveNode = this.LIZ;
        waveNode.LIZ.LIZIZ(new C0T6Y(waveNode.LJFF, new C0T5O(0), obj));
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Node:");
        sb.append(this.LIZ.LJFF);
        sb.append(' ');
        sb.append(msg);
        C2381321I3r.LIZIZ(777002, StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC2381381I3x
    public final void LIZJ(AbstractC745160T4t cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        if (Intrinsics.areEqual(this.LIZ.LJFF, C2381261I3l.LIZ)) {
            return;
        }
        WaveNode waveNode = this.LIZ;
        waveNode.LIZ.LIZIZ(new C0T6W(waveNode.LJFF, new C0T5O(0), cause));
        this.LIZ.LJFF("onCancel", new ALambdaS524S0200000_52(this, cause, 12));
    }

    @Override // X.InterfaceC2381381I3x
    public final void LJI(final WaveException e, boolean z, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        if (z) {
            if (this.LIZ.LIZLLL) {
                LIZIZ("set failed on cancel state when task support cancel");
            }
            WaveNode waveNode = this.LIZ;
            waveNode.LIZ.LIZIZ(new C0T6Y(waveNode.LJFF, happenTime, new C0TX6(e) { // from class: X.0TX7
                {
                    Intrinsics.checkNotNullParameter(e, "e");
                }
            }));
            return;
        }
        C2381281I3n c2381281I3n = this.LIZ.LIZ;
        c2381281I3n.getClass();
        WaveNet waveNet = c2381281I3n.LIZJ;
        if (waveNet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
        }
        waveNet.LJI(new C0T6Z(c2381281I3n.LIZLLL.LJFF, e, happenTime));
        WaveNet waveNet2 = c2381281I3n.LIZJ;
        if (waveNet2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
        }
        waveNet2.getClass();
        waveNet2.LJI.LJ(e, happenTime);
    }

    @Override // X.InterfaceC2381381I3x
    public final void LJIIIIZZ(final Object obj, boolean z, boolean z2, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        if (z2) {
            if (this.LIZ.LIZLLL) {
                LIZIZ("set success on cancel state when task support cancel");
            }
            WaveNode waveNode = this.LIZ;
            waveNode.LIZ.LIZIZ(new C0T6Y(waveNode.LJFF, happenTime, new C0TX6(obj) { // from class: X.0TX8
                public final Object LIZ;

                {
                    this.LIZ = obj;
                }
            }));
            return;
        }
        C2381281I3n c2381281I3n = this.LIZ.LIZ;
        c2381281I3n.getClass();
        WaveNet waveNet = c2381281I3n.LIZJ;
        if (waveNet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
        }
        waveNet.LJI(new C0T6V(c2381281I3n.LIZLLL.LJFF, obj, z, happenTime));
        Iterator<WaveNode> it = c2381281I3n.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
    }
}
