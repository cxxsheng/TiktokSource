package com.ss.android.ugc.aweme.ad.feed.detail;

import X.C0UV6;
import X.C0UVV;
import com.ss.android.ugc.aweme.payment.api.IPlayletInsertAdApiService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes28.dex */
public final class CommercializeInsertAdApiService implements IPlayletInsertAdApiService {
    public static volatile CommercializeInsertAdApiService LIZIZ;
    public final PlayletApiHelper LIZ = new PlayletApiHelper();

    public static CommercializeInsertAdApiService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (CommercializeInsertAdApiService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommercializeInsertAdApiService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPlayletInsertAdApiService
    public final Object LIZ(C0UVV c0uvv, Continuation<? super C0UV6> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.LIZ.LIZIZ(c0uvv.LIZ, c0uvv.LIZIZ, c0uvv.LIZJ, new ALambdaS917S0100000_33(cancellableContinuationImpl, (CancellableContinuation<? super C0UV6>) NitaOptAB.OPEN_ALL));
        cancellableContinuationImpl.invokeOnCancellation(new ALambdaS917S0100000_33(this, 128));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
