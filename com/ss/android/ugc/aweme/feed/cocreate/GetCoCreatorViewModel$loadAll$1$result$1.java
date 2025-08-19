package com.ss.android.ugc.aweme.feed.cocreate;

import X.C379090Emu;
import com.ss.android.ugc.aweme.feed.cocreate.panel.data.GetCoCreatorListResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.GetCoCreatorViewModel$loadAll$1$result$1", f = "GetCoCreatorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GetCoCreatorViewModel$loadAll$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetCoCreatorListResponse>, Object> {
    public int label;
    public final /* synthetic */ GetCoCreatorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCoCreatorViewModel$loadAll$1$result$1(GetCoCreatorViewModel getCoCreatorViewModel, Continuation<? super GetCoCreatorViewModel$loadAll$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = getCoCreatorViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetCoCreatorViewModel$loadAll$1$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetCoCreatorListResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoCreateApi.LIZ.getClass();
            CoCreateApi coCreateApiLIZ = C379090Emu.LIZ();
            GetCoCreatorViewModel getCoCreatorViewModel = this.this$0;
            return coCreateApiLIZ.getCoCreatorList(getCoCreatorViewModel.d, getCoCreatorViewModel.e).execute().body();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
