package com.ss.android.ugc.aweme.servicimpl.pixelplastic;

import X.C0GFA;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticServiceImpl$handleAIPortraitTemplate$2$multiPortraitResp$1", f = "PixelPlasticServiceImpl.kt", i = {}, l = {332}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PixelPlasticServiceImpl$handleAIPortraitTemplate$2$multiPortraitResp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AiPortraitModelListResponse>, Object> {
    public final /* synthetic */ Map<String, Object> $commonParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelPlasticServiceImpl$handleAIPortraitTemplate$2$multiPortraitResp$1(Map<String, ? extends Object> map, Continuation<? super PixelPlasticServiceImpl$handleAIPortraitTemplate$2$multiPortraitResp$1> continuation) {
        super(2, continuation);
        this.$commonParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PixelPlasticServiceImpl$handleAIPortraitTemplate$2$multiPortraitResp$1(this.$commonParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AiPortraitModelListResponse> continuation) {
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
            PixelPlasticServiceImpl pixelPlasticServiceImpl = PixelPlasticServiceImpl.LIZ;
            Map<String, Object> map = this.$commonParams;
            this.label = 1;
            obj = null;
            if (map != null) {
                obj = map.get("ai_creation_multi_lora_portrait_data");
            }
            if (!(obj instanceof AiPortraitModelListResponse) || obj == null) {
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                LoraPortraitFetcherKt.LIZIZ(FetchPortraitScene.AiLoraCustomPanel, new C0GFA() { // from class: X.091U
                    @Override // X.C0GFA
                    public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                    }

                    @Override // X.C0GFA
                    public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
                    }

                    @Override // X.C0GFA
                    public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                        CancellableContinuation<AiPortraitModelListResponse> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(null);
                        cancellableContinuation.resumeWith(null);
                    }

                    @Override // X.C0GFA
                    public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        CancellableContinuation<AiPortraitModelListResponse> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(data);
                        cancellableContinuation.resumeWith(data);
                    }
                });
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
