package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import X.C0GFA;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt$loadLoraMultiPortraitList$handleFailed$2", f = "LoraPortraitFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LoraPortraitFetcherKt$loadLoraMultiPortraitList$handleFailed$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GFA $callback;
    public final /* synthetic */ AiPortraitModelListResponse $data;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraPortraitFetcherKt$loadLoraMultiPortraitList$handleFailed$2(C0GFA c0gfa, AiPortraitModelListResponse aiPortraitModelListResponse, Continuation<? super LoraPortraitFetcherKt$loadLoraMultiPortraitList$handleFailed$2> continuation) {
        super(2, continuation);
        this.$callback = c0gfa;
        this.$data = aiPortraitModelListResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraPortraitFetcherKt$loadLoraMultiPortraitList$handleFailed$2(this.$callback, this.$data, continuation);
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
            this.$callback.onGetLoraMultiPortraitListFailed(this.$data);
            this.$callback.onGetDefaultPortraitModel(null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
