package com.ss.ugc.clientai.aiservice.ohr;

import X.C139T;
import X.C200054139d;
import X.C962240b2R;
import X.InterfaceC200055139e;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS924S0100000_40;

/* loaded from: classes36.dex */
public final class OHRService$notifyPredictResult$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C139T a;
    public final /* synthetic */ C962240b2R b;

    public OHRService$notifyPredictResult$1(C139T c139t, C962240b2R c962240b2R) {
        this.a = c139t;
        this.b = c962240b2R;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C200054139d<InterfaceC200055139e> c200054139d = this.a.LIZLLL;
        ALambdaS924S0100000_40 aLambdaS924S0100000_40 = new ALambdaS924S0100000_40(this, 225);
        c200054139d.getClass();
        Iterator<InterfaceC200055139e> it = c200054139d.LIZ.iterator();
        while (it.hasNext()) {
            aLambdaS924S0100000_40.invoke(it.next());
        }
    }
}
