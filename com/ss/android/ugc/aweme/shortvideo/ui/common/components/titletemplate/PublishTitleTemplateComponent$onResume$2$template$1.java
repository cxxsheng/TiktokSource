package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate;

import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$onResume$2$template$1", f = "PublishTitleTemplateComponent.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PublishTitleTemplateComponent$onResume$2$template$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Sequence<? extends PublishTitleTemplateComponent.TplList>>, Object> {
    public int label;
    public final /* synthetic */ PublishTitleTemplateComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishTitleTemplateComponent$onResume$2$template$1(PublishTitleTemplateComponent publishTitleTemplateComponent, Continuation<? super PublishTitleTemplateComponent$onResume$2$template$1> continuation) {
        super(2, continuation);
        this.this$0 = publishTitleTemplateComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishTitleTemplateComponent$onResume$2$template$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Sequence<? extends PublishTitleTemplateComponent.TplList>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Sequence<PublishTitleTemplateComponent.TplList>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Sequence<PublishTitleTemplateComponent.TplList>> continuation) {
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
            PublishTitleTemplateComponent publishTitleTemplateComponent = this.this$0;
            this.label = 1;
            publishTitleTemplateComponent.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            EffectPlatformExtension.LIZLLL().LJIILL("biji_text_template", false, new IFetchEffectChannelListener() { // from class: X.0GCU
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                public final void onFail(ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Continuation<Sequence<PublishTitleTemplateComponent.TplList>> continuation = safeContinuation;
                    Exception exception = e.getException();
                    Intrinsics.checkNotNullExpressionValue(exception, "getException(...)");
                    Object objCreateFailure = ResultKt.createFailure(exception);
                    Result.m1866constructorimpl(objCreateFailure);
                    continuation.resumeWith(objCreateFailure);
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    EffectChannelResponse response = effectChannelResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    Sequence map = SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(response.getCategoryResponseList()), AFLambdaS362S0000000_9.get$arr$(380));
                    Continuation<Sequence<PublishTitleTemplateComponent.TplList>> continuation = safeContinuation;
                    Result.m1866constructorimpl(map);
                    continuation.resumeWith(map);
                }
            });
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
