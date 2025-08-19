package com.ss.android.ugc.aweme.legoImp.task.memory.rapheal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager$checkAndUpload$1", f = "BaseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes21.dex */
public final class BaseManager$checkAndUpload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $updateCurrent;
    public int label;
    public final /* synthetic */ BaseManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseManager$checkAndUpload$1(BaseManager baseManager, boolean z, Continuation<? super BaseManager$checkAndUpload$1> continuation) {
        super(2, continuation);
        this.this$0 = baseManager;
        this.$updateCurrent = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseManager$checkAndUpload$1(this.this$0, this.$updateCurrent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x014e A[Catch: all -> 0x017f, TryCatch #7 {all -> 0x017f, blocks: (B:59:0x013a, B:61:0x014e, B:62:0x0152, B:64:0x0158, B:65:0x0167, B:54:0x010a, B:55:0x011f, B:56:0x0135), top: B:107:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0178 A[Catch: all -> 0x017d, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x017d, blocks: (B:66:0x016b, B:68:0x0178), top: B:105:0x016b }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager$checkAndUpload$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
