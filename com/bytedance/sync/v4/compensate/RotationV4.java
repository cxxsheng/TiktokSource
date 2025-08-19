package com.bytedance.sync.v4.compensate;

import X.C14T7;
import X.C20311914Ta;
import X.C20332614aP;
import X.C20336814b5;
import X.InterfaceC20312414Tf;
import X.InterfaceC20315814Un;
import X.RunnableC20336714b4;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes37.dex */
public abstract class RotationV4 {
    public final InterfaceC20312414Tf LIZ;
    public final C14T7<Handler> LIZIZ;
    public final InterfaceC20315814Un LIZJ;
    public C20336814b5 LJ;
    public boolean LJFF = true;
    public final RunnableC20336714b4 LJI = new Runnable() { // from class: X.14b4
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZIZ();
            this.a.LJ();
        }
    };
    public final String LIZLLL = "[CompensatorV4] ";

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract int LIZJ();

    public abstract boolean LIZLLL(BsyncProtocol bsyncProtocol);

    public final void LJ() {
        long j;
        boolean z = ((C20311914Ta) this.LIZ).g;
        if (z) {
            j = this.LJ.LIZ;
        } else {
            j = this.LJ.LIZIZ;
        }
        long j2 = j * 1000;
        this.LJFF = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append("next time to request: ");
        sb.append(j2 / 1000);
        sb.append("s");
        C20332614aP.LIZJ(StringBuilderCache.release(sb));
        if (j2 < 0) {
            return;
        }
        this.LIZIZ.LIZIZ(new Object[0]).postDelayed(this.LJI, j2);
    }

    public final void LJFF(BsyncProtocol bsyncProtocol) {
        if (LIZLLL(bsyncProtocol)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append("receive data, do reset rotate");
            C20332614aP.LIZJ(StringBuilderCache.release(sb));
            QmiHandler.removeCallbacks2(this.LIZIZ.LIZIZ(new Object[0]), this.LJI);
            LJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.14b4] */
    public RotationV4(InterfaceC20312414Tf interfaceC20312414Tf, InterfaceC20315814Un interfaceC20315814Un, C14T7 c14t7, C20336814b5 c20336814b5) {
        this.LIZ = interfaceC20312414Tf;
        this.LIZJ = interfaceC20315814Un;
        this.LIZIZ = c14t7;
        this.LJ = c20336814b5;
    }
}
