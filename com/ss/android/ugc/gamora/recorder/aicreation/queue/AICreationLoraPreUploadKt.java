package com.ss.android.ugc.gamora.recorder.aicreation.queue;

import X.C1382910lyw;
import X.C415120G9j;
import com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;

/* loaded from: classes2.dex */
public final class AICreationLoraPreUploadKt {
    public static final Object LIZ(Continuation<? super UploadAIGCConfig> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C1382910lyw.LJI(new ALambdaS893S0100000_9(safeContinuation, (Continuation<? super C415120G9j>) 1108), new ALambdaS893S0100000_9(safeContinuation, (Continuation<? super C415120G9j>) 1109), false);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
