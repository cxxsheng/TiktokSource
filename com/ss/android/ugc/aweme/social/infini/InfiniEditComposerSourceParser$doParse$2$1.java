package com.ss.android.ugc.aweme.social.infini;

import android.content.Intent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$doParse$2$1", f = "InfiniEditComposerSourceParser.kt", i = {0, 1}, l = {156, 157, 164, 187}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class InfiniEditComposerSourceParser$doParse$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Intent> $it;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InfiniEditComposerSourceParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditComposerSourceParser$doParse$2$1(InfiniEditComposerSourceParser infiniEditComposerSourceParser, CancellableContinuation<? super Intent> cancellableContinuation, Continuation<? super InfiniEditComposerSourceParser$doParse$2$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniEditComposerSourceParser;
        this.$it = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniEditComposerSourceParser$doParse$2$1 infiniEditComposerSourceParser$doParse$2$1 = new InfiniEditComposerSourceParser$doParse$2$1(this.this$0, this.$it, continuation);
        infiniEditComposerSourceParser$doParse$2$1.L$0 = obj;
        return infiniEditComposerSourceParser$doParse$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0147 A[LOOP:1: B:32:0x0141->B:34:0x0147, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0167 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0201 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$doParse$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
