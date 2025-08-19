package com.ss.android.ugc.aweme.wavepublish.infini.callbacks;

import X.C0GGK;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback$onError$2", f = "InfiniPublishEndingTaskCallback.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniPublishEndingTaskCallback$onError$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PublishModel $model;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPublishEndingTaskCallback$onError$2(PublishModel publishModel, Continuation<? super InfiniPublishEndingTaskCallback$onError$2> continuation) {
        super(2, continuation);
        this.$model = publishModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniPublishEndingTaskCallback$onError$2(this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            AwemeDraft draft = this.$model.getDraft();
            Intrinsics.checkNotNull(draft);
            SaveRequest saveRequestSave = SaveRequestKt.save(DraftSaveFrom.AI_SEARCH_PUBLISH_FAILED, AFLambdaS362S0000000_9.get$arr$(572));
            this.label = 1;
            if (draftSaveService.mo961updateDraft0E7RQCE(draft, saveRequestSave, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
