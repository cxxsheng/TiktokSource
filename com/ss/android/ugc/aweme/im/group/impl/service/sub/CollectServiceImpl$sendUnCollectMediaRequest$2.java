package com.ss.android.ugc.aweme.im.group.impl.service.sub;

import X.C0LV4;
import X.C556880Llz;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$sendUnCollectMediaRequest$2", f = "CollectServiceImpl.kt", i = {0}, l = {212}, m = "invokeSuspend", n = {"t"}, s = {"J$0"})
/* loaded from: classes6.dex */
public final class CollectServiceImpl$sendUnCollectMediaRequest$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0LV4>, Object> {
    public final /* synthetic */ C556880Llz $request;
    public long J$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectServiceImpl$sendUnCollectMediaRequest$2(C556880Llz c556880Llz, Continuation<? super CollectServiceImpl$sendUnCollectMediaRequest$2> continuation) {
        super(2, continuation);
        this.$request = c556880Llz;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectServiceImpl$sendUnCollectMediaRequest$2(this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0LV4> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cd  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$sendUnCollectMediaRequest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
