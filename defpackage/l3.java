package defpackage;

import X.RunnableC215118190n;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.l3;

/* loaded from: classes40.dex */
public final class l3 {
    public static final /* synthetic */ int LJ = 0;
    public boolean LIZ;
    public long LIZIZ;
    public TransmitHandler LIZJ;
    public final RunnableC215118190n LIZLLL = new Runnable() { // from class: X.190n
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            l3 l3Var = this.a;
            if (l3Var.LIZ) {
                l3Var.LIZIZ += 200;
                TransmitHandler transmitHandler = l3Var.LIZJ;
                if (transmitHandler != null) {
                    transmitHandler.postDelayed(this, 200L);
                }
            }
        }
    };
}
