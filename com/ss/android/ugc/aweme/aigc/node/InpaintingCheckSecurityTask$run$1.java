package com.ss.android.ugc.aweme.aigc.node;

import X.C0R93;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.node.InpaintingCheckSecurityTask$run$1", f = "InpaintingCheckSecurityTask.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InpaintingCheckSecurityTask$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcProcessRequest $aigcProcessRequest;
    public final /* synthetic */ C0R93 $nodeCallback;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ InpaintingCheckSecurityTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InpaintingCheckSecurityTask$run$1(AigcProcessRequest aigcProcessRequest, InpaintingCheckSecurityTask inpaintingCheckSecurityTask, C0R93 c0r93, Continuation<? super InpaintingCheckSecurityTask$run$1> continuation) {
        super(2, continuation);
        this.$aigcProcessRequest = aigcProcessRequest;
        this.this$0 = inpaintingCheckSecurityTask;
        this.$nodeCallback = c0r93;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InpaintingCheckSecurityTask$run$1(this.$aigcProcessRequest, this.this$0, this.$nodeCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2 A[Catch: all -> 0x012f, TRY_ENTER, TryCatch #1 {all -> 0x012f, blocks: (B:12:0x0050, B:13:0x0053, B:15:0x005a, B:16:0x005e, B:20:0x0072, B:27:0x0082, B:29:0x0088, B:33:0x0091, B:46:0x0129, B:45:0x00f7, B:36:0x00b2, B:40:0x00d3, B:41:0x00db, B:43:0x00e5, B:44:0x00e9, B:9:0x0031), top: B:56:0x0013, inners: #0 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.node.InpaintingCheckSecurityTask$run$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
