package com.ss.android.ugc.aweme.sticker.handler;

import com.ss.ugc.aweme.BurningManInfo;
import com.ss.ugc.aweme.ImSocialRequestType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$handleBurningManResponse$1$avatarPath$1", f = "IMSocialEffectMessageHandler.kt", i = {}, l = {523}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class IMSocialEffectMessageHandler$handleBurningManResponse$1$avatarPath$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ BurningManInfo $data;
    public final /* synthetic */ ImSocialRequestType $requestType;
    public int label;
    public final /* synthetic */ IMSocialEffectMessageHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSocialEffectMessageHandler$handleBurningManResponse$1$avatarPath$1(IMSocialEffectMessageHandler iMSocialEffectMessageHandler, BurningManInfo burningManInfo, ImSocialRequestType imSocialRequestType, Continuation<? super IMSocialEffectMessageHandler$handleBurningManResponse$1$avatarPath$1> continuation) {
        super(2, continuation);
        this.this$0 = iMSocialEffectMessageHandler;
        this.$data = burningManInfo;
        this.$requestType = imSocialRequestType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMSocialEffectMessageHandler$handleBurningManResponse$1$avatarPath$1(this.this$0, this.$data, this.$requestType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String avatarUrl;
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
            IMSocialEffectMessageHandler iMSocialEffectMessageHandler = this.this$0;
            BurningManInfo burningManInfo = this.$data;
            if (burningManInfo == null || (avatarUrl = burningManInfo.getAvatarUrl()) == null) {
                avatarUrl = "";
            }
            ImSocialRequestType imSocialRequestType = this.$requestType;
            this.label = 1;
            iMSocialEffectMessageHandler.getClass();
            obj = IMSocialEffectMessageHandler.LJIIJ(avatarUrl, imSocialRequestType, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
