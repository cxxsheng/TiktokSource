package com.ss.android.ugc.aweme.detail.ultra.wrapper;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.wrapper.UltraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1", f = "UltraOperatorWrapper.kt", i = {0}, l = {173, 176}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class UltraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ UltraOperatorWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UltraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1(Aweme aweme, UltraOperatorWrapper ultraOperatorWrapper, Continuation<? super UltraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.this$0 = ultraOperatorWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UltraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1 ultraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1 = new UltraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1(this.$aweme, this.this$0, continuation);
        ultraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1.L$0 = obj;
        return ultraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01e2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ultra.wrapper.UltraOperatorWrapper$onPageInitCompleted$1$onDetailSuccess$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
