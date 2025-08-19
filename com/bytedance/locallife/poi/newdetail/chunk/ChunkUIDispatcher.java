package com.bytedance.locallife.poi.newdetail.chunk;

import X.C1914190znq;
import X.C1914200znr;
import X.InterfaceC1914180znp;
import X.InterfaceC1914250znw;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ChunkUIDispatcher implements InterfaceC1914250znw {
    public final long LIZ;
    public final long LIZIZ;
    public final Queue<InterfaceC1914180znp> LIZJ;
    public final C1914190znq LIZLLL;
    public final C1914190znq LJ;

    public ChunkUIDispatcher() {
        this(1500L, 500L);
    }

    @Override // X.InterfaceC1914250znw
    public final void LIZ(InterfaceC1914180znp chunkUpdater) {
        InterfaceC1914180znp interfaceC1914180znp;
        String strName;
        Intrinsics.checkNotNullParameter(chunkUpdater, "chunkUpdater");
        if (!Intrinsics.areEqual(((LinkedList) this.LIZJ).peek(), chunkUpdater)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前第一个:");
            InterfaceC1914180znp interfaceC1914180znp2 = (InterfaceC1914180znp) ((LinkedList) this.LIZJ).peek();
            if (interfaceC1914180znp2 != null) {
                strName = interfaceC1914180znp2.name();
            } else {
                strName = null;
            }
            sb.append(strName);
            sb.append(", 目前可更新：");
            sb.append(chunkUpdater.name());
            StringBuilderCache.release(sb);
            return;
        }
        while (!this.LIZJ.isEmpty() && (interfaceC1914180znp = (InterfaceC1914180znp) ((LinkedList) this.LIZJ).poll()) != null && interfaceC1914180znp.isReady()) {
            interfaceC1914180znp.update();
        }
        if (this.LIZJ.isEmpty()) {
            LIZIZ(false, true, true);
        }
    }

    public ChunkUIDispatcher(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = new LinkedList();
        this.LIZLLL = new C1914190znq(this.LIZIZ, new ALambdaS868S0100000_37(this, 204));
        this.LJ = new C1914190znq(this.LIZ, new ALambdaS868S0100000_37(this, 205));
    }

    public final void LIZIZ(boolean z, boolean z2, boolean z3) {
        if (z3) {
            C1914200znr c1914200znr = this.LIZLLL.LIZIZ;
            synchronized (c1914200znr) {
                c1914200znr.LJ = true;
                c1914200znr.LJI = false;
                c1914200znr.LJII = false;
                QmiHandler.removeMessages2(c1914200znr.LJIIIIZZ, 1);
            }
        }
        if (z2) {
            this.LJ.LIZ();
        }
        if (z) {
            if (!this.LIZLLL.LIZIZ()) {
                this.LIZLLL.LIZIZ.LJ();
            }
            if (!this.LJ.LIZIZ()) {
                this.LJ.LIZIZ.LJ();
            }
        }
    }
}
