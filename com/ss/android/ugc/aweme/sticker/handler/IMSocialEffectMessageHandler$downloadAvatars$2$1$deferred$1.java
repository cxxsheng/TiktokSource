package com.ss.android.ugc.aweme.sticker.handler;

import com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo;
import com.ss.ugc.aweme.ImSocialRequestType;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$downloadAvatars$2$1$deferred$1", f = "IMSocialEffectMessageHandler.kt", i = {}, l = {396}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class IMSocialEffectMessageHandler$downloadAvatars$2$1$deferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
    public final /* synthetic */ String $uid;
    public final /* synthetic */ MediaUserInfo $userInfo;
    public int label;
    public final /* synthetic */ IMSocialEffectMessageHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSocialEffectMessageHandler$downloadAvatars$2$1$deferred$1(IMSocialEffectMessageHandler iMSocialEffectMessageHandler, MediaUserInfo mediaUserInfo, String str, Continuation<? super IMSocialEffectMessageHandler$downloadAvatars$2$1$deferred$1> continuation) {
        super(2, continuation);
        this.this$0 = iMSocialEffectMessageHandler;
        this.$userInfo = mediaUserInfo;
        this.$uid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMSocialEffectMessageHandler$downloadAvatars$2$1$deferred$1(this.this$0, this.$userInfo, this.$uid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, String>> continuation) {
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
            IMSocialEffectMessageHandler iMSocialEffectMessageHandler = this.this$0;
            String avatar = this.$userInfo.getAvatar();
            if (avatar == null) {
                avatar = "";
            }
            ImSocialRequestType imSocialRequestType = ImSocialRequestType.UserInfo;
            this.label = 1;
            iMSocialEffectMessageHandler.getClass();
            obj = IMSocialEffectMessageHandler.LJIIJ(avatar, imSocialRequestType, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return TuplesKt.to(this.$uid, obj);
    }
}
