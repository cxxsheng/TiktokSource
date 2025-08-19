package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask$onSend$4$1", f = "ShareMsgTask.kt", i = {0, 1, 1}, l = {270, 275}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "resultPath"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes11.dex */
public final class ShareMsgTask$onSend$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Boolean> $cont;
    public final /* synthetic */ ShareMsgParam $msgParam;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ShareMsgTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareMsgTask$onSend$4$1(ShareMsgParam shareMsgParam, ShareMsgTask shareMsgTask, Continuation<? super Boolean> continuation, Continuation<? super ShareMsgTask$onSend$4$1> continuation2) {
        super(2, continuation2);
        this.$msgParam = shareMsgParam;
        this.this$0 = shareMsgTask;
        this.$cont = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShareMsgTask$onSend$4$1 shareMsgTask$onSend$4$1 = new ShareMsgTask$onSend$4$1(this.$msgParam, this.this$0, this.$cont, continuation);
        shareMsgTask$onSend$4$1.L$0 = obj;
        return shareMsgTask$onSend$4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0254 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025b A[Catch: all -> 0x0272, TRY_ENTER, TryCatch #0 {all -> 0x0272, blocks: (B:108:0x026b, B:109:0x026e, B:105:0x025b), top: B:140:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0270 A[PHI: r1 r11
      0x0270: PHI (r1v40 java.lang.String) = (r1v36 java.lang.String), (r1v38 java.lang.String), (r1v42 java.lang.String) binds: [B:90:0x0202, B:96:0x0218, B:109:0x026e] A[DONT_GENERATE, DONT_INLINE]
      0x0270: PHI (r11v4 java.lang.Object) = (r11v3 java.lang.Object), (r11v3 java.lang.Object), (r11v5 java.lang.Object) binds: [B:90:0x0202, B:96:0x0218, B:109:0x026e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask$onSend$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
