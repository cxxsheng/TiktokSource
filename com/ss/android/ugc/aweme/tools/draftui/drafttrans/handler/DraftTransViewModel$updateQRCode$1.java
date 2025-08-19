package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$updateQRCode$1", f = "DraftTransViewModel.kt", i = {0, 0}, l = {319}, m = "invokeSuspend", n = {"ip", "secUid"}, s = {"L$0", "L$1"})
/* loaded from: classes24.dex */
public final class DraftTransViewModel$updateQRCode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $targetDimen;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ DraftTransViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransViewModel$updateQRCode$1(DraftTransViewModel draftTransViewModel, int i, Continuation<? super DraftTransViewModel$updateQRCode$1> continuation) {
        super(2, continuation);
        this.this$0 = draftTransViewModel;
        this.$targetDimen = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransViewModel$updateQRCode$1(this.this$0, this.$targetDimen, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0110  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$updateQRCode$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
