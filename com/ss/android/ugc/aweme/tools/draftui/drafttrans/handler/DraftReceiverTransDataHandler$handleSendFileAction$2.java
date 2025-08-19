package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C1382590lyQ;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSendFileAction$2", f = "DraftTransDataHandler.kt", i = {0, 0, 1}, l = {576, 582}, m = "invokeSuspend", n = {"fileOutputStream", "$this$invokeSuspend_u24lambda_u240", "fileOutputStream"}, s = {"L$0", "L$3", "L$0"})
/* loaded from: classes24.dex */
public final class DraftReceiverTransDataHandler$handleSendFileAction$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1382590lyQ $header;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ DraftReceiverTransDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftReceiverTransDataHandler$handleSendFileAction$2(DraftReceiverTransDataHandler draftReceiverTransDataHandler, C1382590lyQ c1382590lyQ, Continuation<? super DraftReceiverTransDataHandler$handleSendFileAction$2> continuation) {
        super(2, continuation);
        this.this$0 = draftReceiverTransDataHandler;
        this.$header = c1382590lyQ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftReceiverTransDataHandler$handleSendFileAction$2(this.this$0, this.$header, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0178 A[Catch: Exception -> 0x0186, all -> 0x01ba, TryCatch #6 {Exception -> 0x0186, all -> 0x01ba, blocks: (B:46:0x016e, B:50:0x0181, B:49:0x0178, B:42:0x0140, B:43:0x0143), top: B:83:0x0140 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b2 A[PHI: r4
      0x01b2: PHI (r4v8 java.io.OutputStream) = (r4v16 java.io.OutputStream), (r4v17 java.io.OutputStream) binds: [B:66:0x01b0, B:52:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01bd  */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0lyN, com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0lyN] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.0lyN] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.BufferedOutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler$handleSendFileAction$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
