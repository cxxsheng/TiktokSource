package com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect;

import X.C419420GPx;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.MediaLocalDetectProcessor$detect$1", f = "MediaLocalDetectProcessor.kt", i = {0, 0, 1, 1}, l = {54, 57}, m = "invokeSuspend", n = {"resultsDir", "destination$iv$iv", "$this$invokeSuspend_u24lambda_u243_u24lambda_u242", "index"}, s = {"L$2", "L$3", "L$2", "L$3"})
/* loaded from: classes2.dex */
public final class MediaLocalDetectProcessor$detect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C419420GPx, Unit> $callback;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ MediaLocalDetectProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MediaLocalDetectProcessor$detect$1(MediaLocalDetectProcessor mediaLocalDetectProcessor, Function1<? super C419420GPx, Unit> function1, Continuation<? super MediaLocalDetectProcessor$detect$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaLocalDetectProcessor;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MediaLocalDetectProcessor$detect$1(this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0090 A[Catch: all -> 0x0126, TryCatch #0 {all -> 0x0126, blocks: (B:14:0x008a, B:16:0x0090, B:28:0x00db), top: B:44:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c3 A[Catch: all -> 0x00d9, LOOP:0: B:21:0x00bd->B:23:0x00c3, LOOP_END, TryCatch #2 {all -> 0x00d9, blocks: (B:20:0x00ae, B:21:0x00bd, B:23:0x00c3, B:24:0x00d3), top: B:47:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db A[Catch: all -> 0x0126, TRY_ENTER, TryCatch #0 {all -> 0x0126, blocks: (B:14:0x008a, B:16:0x0090, B:28:0x00db), top: B:44:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0145  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00ad -> B:47:0x00ae). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.MediaLocalDetectProcessor$detect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
