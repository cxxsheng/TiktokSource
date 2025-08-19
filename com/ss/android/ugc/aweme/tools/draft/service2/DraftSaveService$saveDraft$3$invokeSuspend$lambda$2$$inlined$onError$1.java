package com.ss.android.ugc.aweme.tools.draft.service2;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$3$invokeSuspend$lambda$2$$inlined$onError$1", f = "DraftSaveService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftSaveService$saveDraft$3$invokeSuspend$lambda$2$$inlined$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft$inlined;
    public final /* synthetic */ Throwable $it;
    public final /* synthetic */ DraftSaveFrom $saveFrom$inlined;
    public final /* synthetic */ long $start$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSaveService$saveDraft$3$invokeSuspend$lambda$2$$inlined$onError$1(Throwable th, Continuation continuation, AwemeDraft awemeDraft, DraftSaveFrom draftSaveFrom, long j) {
        super(2, continuation);
        this.$it = th;
        this.$draft$inlined = awemeDraft;
        this.$saveFrom$inlined = draftSaveFrom;
        this.$start$inlined = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftSaveService$saveDraft$3$invokeSuspend$lambda$2$$inlined$onError$1(this.$it, continuation, this.$draft$inlined, this.$saveFrom$inlined, this.$start$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = this.$it;
            DraftMobService.LJIIIIZZ(-1L, this.$draft$inlined, th.getMessage(), this.$saveFrom$inlined, this.$start$inlined, null, th, 96);
            th.getMessage();
            throw th;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
