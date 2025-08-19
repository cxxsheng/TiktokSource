package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C0KL2;
import X.C0KL7;
import android.content.Context;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationAssetMethod$generateFlowControlCallback$1$onResult$2", f = "LifeCreationAssetMethod.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LifeCreationAssetMethod$generateFlowControlCallback$1$onResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<C0KL7> $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ IExternalService $externalService;
    public final /* synthetic */ C0KL2 $params;
    public final /* synthetic */ IFlowResult $result;
    public int label;
    public final /* synthetic */ LifeCreationAssetMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeCreationAssetMethod$generateFlowControlCallback$1$onResult$2(LifeCreationAssetMethod lifeCreationAssetMethod, IFlowResult iFlowResult, Context context, IExternalService iExternalService, C0KL2 c0kl2, CompletionBlock<C0KL7> completionBlock, Continuation<? super LifeCreationAssetMethod$generateFlowControlCallback$1$onResult$2> continuation) {
        super(2, continuation);
        this.this$0 = lifeCreationAssetMethod;
        this.$result = iFlowResult;
        this.$context = context;
        this.$externalService = iExternalService;
        this.$params = c0kl2;
        this.$callback = completionBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeCreationAssetMethod$generateFlowControlCallback$1$onResult$2(this.this$0, this.$result, this.$context, this.$externalService, this.$params, this.$callback, continuation);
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
            LifeCreationAssetMethod lifeCreationAssetMethod = this.this$0;
            EditorCompileFlowResult editorCompileFlowResult = (EditorCompileFlowResult) this.$result;
            Context context = this.$context;
            IExternalService iExternalService = this.$externalService;
            C0KL2 c0kl2 = this.$params;
            CompletionBlock<C0KL7> completionBlock = this.$callback;
            this.label = 1;
            if (lifeCreationAssetMethod.LIZLLL(editorCompileFlowResult, context, iExternalService, c0kl2, completionBlock, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
