package com.ss.android.ugc.aweme.sticker.handler;

import X.AbstractC533250Koy;
import X.C1G59;
import X.C970110bF8;
import X.C970550bFq;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.BurningManInfo;
import com.ss.ugc.aweme.ImSocialBaseData;
import com.ss.ugc.aweme.ImSocialRequestType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.handler.IMSocialEffectMessageHandler$handleBurningManResponse$1", f = "IMSocialEffectMessageHandler.kt", i = {0}, l = {522}, m = "invokeSuspend", n = {"data"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class IMSocialEffectMessageHandler$handleBurningManResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $arg2;
    public final /* synthetic */ ImSocialRequestType $requestType;
    public final /* synthetic */ C970110bF8 $response;
    public Object L$0;
    public int label;
    public final /* synthetic */ IMSocialEffectMessageHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSocialEffectMessageHandler$handleBurningManResponse$1(C970110bF8 c970110bF8, ImSocialRequestType imSocialRequestType, IMSocialEffectMessageHandler iMSocialEffectMessageHandler, long j, Continuation<? super IMSocialEffectMessageHandler$handleBurningManResponse$1> continuation) {
        super(2, continuation);
        this.$response = c970110bF8;
        this.$requestType = imSocialRequestType;
        this.this$0 = iMSocialEffectMessageHandler;
        this.$arg2 = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMSocialEffectMessageHandler$handleBurningManResponse$1(this.$response, this.$requestType, this.this$0, this.$arg2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        BurningManInfo burningManInfo;
        String name;
        Boolean boolBoxBoolean;
        Integer level;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Integer sparkNum = null;
        if (i != 0) {
            if (i == 1) {
                burningManInfo = (BurningManInfo) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ImSocialBaseData imSocialBaseDataLIZ = this.$response.LIZ(this.$requestType);
            if (imSocialBaseDataLIZ instanceof BurningManInfo) {
                burningManInfo = (BurningManInfo) imSocialBaseDataLIZ;
            } else {
                burningManInfo = null;
            }
            IMSocialEffectMessageHandler$handleBurningManResponse$1$avatarPath$1 iMSocialEffectMessageHandler$handleBurningManResponse$1$avatarPath$1 = new IMSocialEffectMessageHandler$handleBurningManResponse$1$avatarPath$1(this.this$0, burningManInfo, this.$requestType, null);
            this.L$0 = burningManInfo;
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(5000L, iMSocialEffectMessageHandler$handleBurningManResponse$1$avatarPath$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        if (str == null || str.length() == 0) {
            C970550bFq c970550bFq = C970550bFq.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloadBurningManAvatar failed! path = ");
            sb.append(str);
            C1G59.LJI(c970550bFq, StringBuilderCache.release(sb));
        }
        C970550bFq c970550bFq2 = C970550bFq.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get ");
        sb2.append(this.$requestType.name());
        sb2.append(" data success! image_path = ");
        sb2.append(str);
        C1G59.LJIILIIL(c970550bFq2, StringBuilderCache.release(sb2));
        IMSocialEffectMessageHandler iMSocialEffectMessageHandler = this.this$0;
        long j = this.$arg2;
        int value = this.$requestType.getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("image_path", str);
        if (burningManInfo != null) {
            name = burningManInfo.getName();
        } else {
            name = null;
        }
        jSONObject.put("name", name);
        if (burningManInfo != null) {
            boolBoxBoolean = Boxing.boxBoolean(burningManInfo.getStatus());
        } else {
            boolBoxBoolean = null;
        }
        jSONObject.put("burning_status", boolBoxBoolean);
        if (burningManInfo != null) {
            level = burningManInfo.getLevel();
        } else {
            level = null;
        }
        jSONObject.put("level", level);
        if (burningManInfo != null) {
            sparkNum = burningManInfo.getSparkNum();
        }
        jSONObject.put("spark_num", sparkNum);
        iMSocialEffectMessageHandler.getClass();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(IMSocialEffectMessageHandler.LJII(value, 0, jSONObject));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        AbstractC533250Koy.LJFF(iMSocialEffectMessageHandler, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, 9);
        return Unit.INSTANCE;
    }
}
