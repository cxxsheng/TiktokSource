package com.ss.android.ugc.aweme.sticker.handler;

import X.AbstractC533250Koy;
import X.C1G59;
import X.C970550bFq;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.MediaUserInfo;
import com.ss.ugc.aweme.ImSocialRequestType;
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
import kotlinx.coroutines.TimeoutKt;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$handleMyselfInfo$1", f = "IMSocialEffectMessageHandler.kt", i = {}, l = {367}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class IMSocialEffectMessageHandler$handleMyselfInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $arg2;
    public final /* synthetic */ MediaUserInfo $mediaUserInfo;
    public final /* synthetic */ ImSocialRequestType $requestType;
    public final /* synthetic */ String $url;
    public int label;
    public final /* synthetic */ IMSocialEffectMessageHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSocialEffectMessageHandler$handleMyselfInfo$1(IMSocialEffectMessageHandler iMSocialEffectMessageHandler, long j, ImSocialRequestType imSocialRequestType, MediaUserInfo mediaUserInfo, String str, Continuation<? super IMSocialEffectMessageHandler$handleMyselfInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = iMSocialEffectMessageHandler;
        this.$arg2 = j;
        this.$requestType = imSocialRequestType;
        this.$mediaUserInfo = mediaUserInfo;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMSocialEffectMessageHandler$handleMyselfInfo$1(this.this$0, this.$arg2, this.$requestType, this.$mediaUserInfo, this.$url, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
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
            IMSocialEffectMessageHandler$handleMyselfInfo$1$avatarPath$1 iMSocialEffectMessageHandler$handleMyselfInfo$1$avatarPath$1 = new IMSocialEffectMessageHandler$handleMyselfInfo$1$avatarPath$1(this.this$0, this.$url, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(5000L, iMSocialEffectMessageHandler$handleMyselfInfo$1$avatarPath$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        if (str == null || str.length() == 0) {
            C970550bFq c970550bFq = C970550bFq.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("single user info download avatar failed, avatar = ");
            sb.append(str);
            C1G59.LJI(c970550bFq, StringBuilderCache.release(sb));
        }
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler = this.this$0;
        long j = this.$arg2;
        int value = this.$requestType.getValue();
        JSONObject jSONObjectLJIIIIZZ = this.this$0.LJIIIIZZ(this.$mediaUserInfo, str);
        iMSocialEffectMessageHandler.getClass();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(IMSocialEffectMessageHandler.LJII(value, 0, jSONObjectLJIIIIZZ));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        AbstractC533250Koy.LJFF(iMSocialEffectMessageHandler, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, 9);
        return Unit.INSTANCE;
    }
}
