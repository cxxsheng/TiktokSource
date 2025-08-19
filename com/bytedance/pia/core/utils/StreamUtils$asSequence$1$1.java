package com.bytedance.pia.core.utils;

import androidx.core.view.MotionEventCompat;
import java.io.InputStreamReader;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

@DebugMetadata(c = "com.bytedance.pia.core.utils.StreamUtils$asSequence$1$1", f = "StreamUtils.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {"$this$sequence", "buffer"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class StreamUtils$asSequence$1$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super char[]>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $chunkSize;
    public final /* synthetic */ InputStreamReader $reader;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamUtils$asSequence$1$1(int i, InputStreamReader inputStreamReader, Continuation<? super StreamUtils$asSequence$1$1> continuation) {
        super(2, continuation);
        this.$chunkSize = i;
        this.$reader = inputStreamReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StreamUtils$asSequence$1$1 streamUtils$asSequence$1$1 = new StreamUtils$asSequence$1$1(this.$chunkSize, this.$reader, continuation);
        streamUtils$asSequence$1$1.L$0 = obj;
        return streamUtils$asSequence$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super char[]> sequenceScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002e -> B:6:0x0016). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.io.IOException {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            if (r0 == 0) goto L31
            if (r0 != r4) goto L46
            java.lang.Object r3 = r6.L$1
            char[] r3 = (char[]) r3
            java.lang.Object r2 = r6.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.ResultKt.throwOnFailure(r7)
        L16:
            java.io.InputStreamReader r0 = r6.$reader
            int r1 = r0.read(r3)
        L1c:
            r0 = -1
            if (r1 == r0) goto L43
            r0 = 0
            char[] r0 = kotlin.collections.ArraysKt.copyOfRange(r3, r0, r1)
            r6.L$0 = r2
            r6.L$1 = r3
            r6.label = r4
            java.lang.Object r0 = r2.yield(r0, r6)
            if (r0 != r5) goto L16
            return r5
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r2 = r6.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            int r0 = r6.$chunkSize
            char[] r3 = new char[r0]
            java.io.InputStreamReader r0 = r6.$reader
            int r1 = r0.read(r3)
            goto L1c
        L43:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L46:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pia.core.utils.StreamUtils$asSequence$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
