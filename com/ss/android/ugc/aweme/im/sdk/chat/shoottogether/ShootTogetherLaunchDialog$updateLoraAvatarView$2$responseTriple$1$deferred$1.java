package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether;

import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.ShootTogetherLaunchDialog$updateLoraAvatarView$2$responseTriple$1$deferred$1", f = "ShootTogetherLaunchDialog.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ShootTogetherLaunchDialog$updateLoraAvatarView$2$responseTriple$1$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends AiPortraitModelStruct, ? extends AiProfileModelResponse, ? extends AiPortraitModelListResponse>>, Object> {
    public int label;

    public ShootTogetherLaunchDialog$updateLoraAvatarView$2$responseTriple$1$deferred$1(Continuation<? super ShootTogetherLaunchDialog$updateLoraAvatarView$2$responseTriple$1$deferred$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShootTogetherLaunchDialog$updateLoraAvatarView$2$responseTriple$1$deferred$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends AiPortraitModelStruct, ? extends AiProfileModelResponse, ? extends AiPortraitModelListResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<AiPortraitModelStruct, AiProfileModelResponse, AiPortraitModelListResponse>> continuation) {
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
            IAIGCLoraService iAIGCLoraServiceAigcLoraService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcLoraService();
            IAIGCLoraService.Business business = IAIGCLoraService.Business.IM_GROUP_CHAT;
            this.label = 1;
            obj = iAIGCLoraServiceAigcLoraService.getModelList(business, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
