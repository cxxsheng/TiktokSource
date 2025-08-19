package com.ss.android.ugc.aweme.tools.infini.debugtool;

import X.C0TXO;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.property.EditDraftAutoSaveInterval;
import com.ss.android.ugc.aweme.tools.infini.debugtool.ThrottleManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class ThrottleManager {
    public final long LIZ;
    public volatile Runnable LIZIZ;
    public final List<Function0<Boolean>> LIZJ;
    public TransmitHandler LIZLLL;
    public final C0TXO LJ;

    public final synchronized void LIZ() {
        Runnable runnable = this.LIZIZ;
        if (runnable != null) {
            runnable.run();
        }
        this.LIZIZ = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0TXO] */
    public ThrottleManager() {
        this.LIZ = PageSessionHandleDelay.DEFAULT;
        ArrayList arrayList = new ArrayList();
        this.LIZJ = arrayList;
        this.LJ = new Runnable() { // from class: X.0TXO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
                ThrottleManager throttleManager = this.a;
                TransmitHandler transmitHandler = throttleManager.LIZLLL;
                if (transmitHandler != null) {
                    transmitHandler.postDelayed(this, throttleManager.LIZ);
                }
            }
        };
        this.LIZ = ((Number) EditDraftAutoSaveInterval.LIZ.getValue()).longValue();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = -1L;
        arrayList.add(new ALambdaS543S0200000_18(longRef, this, 56));
    }
}
