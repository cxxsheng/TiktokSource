package com.ss.android.ugc.aweme.init.runnable;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;

/* loaded from: classes5.dex */
public final class ExternalServiceInitRunnable implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        IExternalService.Companion.tryInitialize(AFLambdaS365S0000000_12.get$arr$(452));
    }
}
