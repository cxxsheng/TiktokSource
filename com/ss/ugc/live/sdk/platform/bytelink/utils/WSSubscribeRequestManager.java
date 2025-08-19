package com.ss.ugc.live.sdk.platform.bytelink.utils;

import X.C1DIA;
import X.C1DIK;
import android.os.Handler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.msg.utils.MainTaskScheduler;
import com.ss.ugc.live.sdk.platform.bytelink.utils.WSSubscribeRequestManager;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class WSSubscribeRequestManager {
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public final AtomicInteger LIZIZ = new AtomicInteger(0);
    public final ConcurrentHashMap<Long, C1DIK> LIZJ = new ConcurrentHashMap<>();
    public final C1DIA LIZLLL = new Runnable() { // from class: X.1DIA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            WSSubscribeRequestManager wSSubscribeRequestManager = this.a;
            wSSubscribeRequestManager.LIZIZ.floatValue();
            wSSubscribeRequestManager.LIZ.floatValue();
            wSSubscribeRequestManager.LIZ.set(0);
            wSSubscribeRequestManager.LIZIZ.set(0);
            wSSubscribeRequestManager.LIZJ.clear();
            C1DIA c1dia = wSSubscribeRequestManager.LIZLLL;
            if (c1dia != null) {
                ((Handler) MainTaskScheduler.LIZ.getValue()).postDelayed(c1dia, 30000L);
            } else {
                Lazy lazy = MainTaskScheduler.LIZ;
            }
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1DIL, java.lang.Runnable] */
    public final void LIZ(final C1DIK request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ.incrementAndGet();
        this.LIZJ.put(Long.valueOf(request.LIZ), request);
        final ALambdaS573S0200000_48 aLambdaS573S0200000_48 = new ALambdaS573S0200000_48(this, request, 98);
        ?? r3 = new Runnable() { // from class: X.1DIL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1DIK c1dik = request;
                c1dik.LIZJ = true;
                InterfaceC2257751DIk interfaceC2257751DIk = c1dik.LIZLLL;
                if (interfaceC2257751DIk != null) {
                    interfaceC2257751DIk.LIZ();
                }
                aLambdaS573S0200000_48.invoke();
            }
        };
        request.LIZIZ = r3;
        ((Handler) MainTaskScheduler.LIZ.getValue()).postDelayed(r3, PageSessionHandleDelay.DEFAULT);
    }
}
