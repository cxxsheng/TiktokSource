package com.ss.android.ugc.aweme.tools.infini.effect.ai.retry;

import X.C0GN1;
import X.C0GN3;
import X.C416920GGh;
import X.C418660GMz;
import android.app.Activity;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.lora.LoraRetryAction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.RetryHandler$startLoraRetry$1", f = "RetryHandler.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RetryHandler$startLoraRetry$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EditPageSlideEffectMobModel $editSlideModel;
    public final /* synthetic */ C0GN3 $launchFlows;
    public int label;
    public final /* synthetic */ C418660GMz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryHandler$startLoraRetry$1(C418660GMz c418660GMz, EditPageSlideEffectMobModel editPageSlideEffectMobModel, C0GN3 c0gn3, Continuation<? super RetryHandler$startLoraRetry$1> continuation) {
        super(2, continuation);
        this.this$0 = c418660GMz;
        this.$editSlideModel = editPageSlideEffectMobModel;
        this.$launchFlows = c0gn3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RetryHandler$startLoraRetry$1(this.this$0, this.$editSlideModel, this.$launchFlows, continuation);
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
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Object value = RetryManager.LIZ.getValue();
            C418660GMz c418660GMz = this.this$0;
            Activity activity = c418660GMz.LIZ;
            C416920GGh retryData = c418660GMz.LIZLLL;
            String creationId = c418660GMz.LIZJ.getEditContextModel().getCreationId();
            C418660GMz c418660GMz2 = this.this$0;
            CreationData creationData = c418660GMz2.LIZJ;
            C0GN1 mobParams = c418660GMz2.LJFF;
            EditPageSlideEffectMobModel editSlideModel = this.$editSlideModel;
            C0GN3 launchFlows = this.$launchFlows;
            value.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(retryData, "retryData");
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            Intrinsics.checkNotNullParameter(editSlideModel, "editSlideModel");
            Intrinsics.checkNotNullParameter(mobParams, "mobParams");
            Intrinsics.checkNotNullParameter(launchFlows, "launchFlows");
            LoraRetryAction loraRetryAction = new LoraRetryAction(activity, retryData, creationData, editSlideModel, creationId, mobParams, launchFlows);
            this.label = 1;
            if (loraRetryAction.LIZ(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
