package com.ss.android.ugc.aweme.tools.infini.applytemplate.async;

import X.InterfaceC417940GKf;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1$aiProcessSuccess$3", f = "AigcTemplateAsyncComponent.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1$aiProcessSuccess$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AigcProcessResponse $aiProcessResponse;
    public int label;
    public final /* synthetic */ AigcTemplateAsyncComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1$aiProcessSuccess$3(AigcTemplateAsyncComponent aigcTemplateAsyncComponent, AigcProcessResponse aigcProcessResponse, Continuation<? super AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1$aiProcessSuccess$3> continuation) {
        super(2, continuation);
        this.this$0 = aigcTemplateAsyncComponent;
        this.$aiProcessResponse = aigcProcessResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1$aiProcessSuccess$3(this.this$0, this.$aiProcessResponse, continuation);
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
            InterfaceC417940GKf interfaceC417940GKfA0 = this.this$0.A0();
            UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = UnifyAIGCLoadingSceneDisplay.TEMPLATE;
            AigcProcessResponse aigcProcessResponse = this.$aiProcessResponse;
            this.label = 1;
            if (interfaceC417940GKfA0.KK(unifyAIGCLoadingSceneDisplay, aigcProcessResponse, null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
