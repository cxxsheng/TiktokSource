package com.ss.android.ugc.aweme.tools.draft.service2;

import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService$saveDraft$3$invokeSuspend$lambda$5$$inlined$onError$1", f = "DraftSaveService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftSaveService$saveDraft$3$invokeSuspend$lambda$5$$inlined$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Throwable $it;
    public final /* synthetic */ CreationData $it$inlined;
    public final /* synthetic */ DraftSaveFrom $saveFrom$inlined;
    public final /* synthetic */ long $start$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftSaveService$saveDraft$3$invokeSuspend$lambda$5$$inlined$onError$1(Throwable th, Continuation continuation, CreationData creationData, DraftSaveFrom draftSaveFrom, long j) {
        super(2, continuation);
        this.$it = th;
        this.$it$inlined = creationData;
        this.$saveFrom$inlined = draftSaveFrom;
        this.$start$inlined = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftSaveService$saveDraft$3$invokeSuspend$lambda$5$$inlined$onError$1(this.$it, continuation, this.$it$inlined, this.$saveFrom$inlined, this.$start$inlined);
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
            InfiniDraftService infiniDraftService = InfiniDraftService.LIZ;
            CreationData creationData = this.$it$inlined;
            DraftSaveFrom draftSaveFrom = this.$saveFrom$inlined;
            long j = this.$start$inlined;
            String message = th.getMessage();
            infiniDraftService.getClass();
            InfiniDraftService.LJFF(creationData, draftSaveFrom, j, "DraftSaveService", message);
            th.getMessage();
            throw th;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
