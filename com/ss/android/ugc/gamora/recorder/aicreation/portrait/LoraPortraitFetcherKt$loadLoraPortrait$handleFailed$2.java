package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import com.ss.android.ugc.aweme.aigc.LoraPortraitCallback;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt$loadLoraPortrait$handleFailed$2", f = "LoraPortraitFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LoraPortraitFetcherKt$loadLoraPortrait$handleFailed$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LoraPortraitCallback $callback;
    public final /* synthetic */ AiProfileModelResponse $data;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraPortraitFetcherKt$loadLoraPortrait$handleFailed$2(LoraPortraitCallback loraPortraitCallback, AiProfileModelResponse aiProfileModelResponse, Continuation<? super LoraPortraitFetcherKt$loadLoraPortrait$handleFailed$2> continuation) {
        super(2, continuation);
        this.$callback = loraPortraitCallback;
        this.$data = aiProfileModelResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraPortraitFetcherKt$loadLoraPortrait$handleFailed$2(this.$callback, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$callback.onGetLoraPortraitFailed(this.$data);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
