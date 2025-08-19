package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BatchUrlListUseCase$batchFetchAndSetUrlModel$2", f = "ChatThemeDataUseCase.kt", i = {}, l = {299}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BatchUrlListUseCase$batchFetchAndSetUrlModel$2 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends UrlModel>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<UrlModel> $urlModelList;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatchUrlListUseCase$batchFetchAndSetUrlModel$2(List<UrlModel> list, Continuation<? super BatchUrlListUseCase$batchFetchAndSetUrlModel$2> continuation) {
        super(2, continuation);
        this.$urlModelList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BatchUrlListUseCase$batchFetchAndSetUrlModel$2 batchUrlListUseCase$batchFetchAndSetUrlModel$2 = new BatchUrlListUseCase$batchFetchAndSetUrlModel$2(this.$urlModelList, continuation);
        batchUrlListUseCase$batchFetchAndSetUrlModel$2.L$0 = obj;
        return batchUrlListUseCase$batchFetchAndSetUrlModel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super List<? extends UrlModel>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            List<UrlModel> list = this.$urlModelList;
            this.label = 1;
            if (flowCollector.emit(list, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
