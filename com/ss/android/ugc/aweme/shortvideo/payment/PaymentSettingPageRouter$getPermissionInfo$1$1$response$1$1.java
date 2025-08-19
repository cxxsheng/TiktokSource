package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C0TF3;
import X.C0TGO;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingPageRouter$getPermissionInfo$1$1$response$1$1", f = "PaymentSettingPageRouter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class PaymentSettingPageRouter$getPermissionInfo$1$1$response$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $videoType;
    public int label;
    public final /* synthetic */ C0TGO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentSettingPageRouter$getPermissionInfo$1$1$response$1$1(C0TGO c0tgo, int i, Continuation<? super PaymentSettingPageRouter$getPermissionInfo$1$1$response$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c0tgo;
        this.$videoType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentSettingPageRouter$getPermissionInfo$1$1$response$1$1(this.this$0, this.$videoType, continuation);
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
            CreativeStyleToastFactory.LIZLLL(this.this$0.LIZ, "网络错误，请重试", CreativeStyleToastFactory.ToastScene.PUBLISH);
            C0TF3 c0tf3 = this.this$0.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPermissionInfo videoType =");
            sb.append(this.$videoType);
            sb.append(", net_error fail, get null");
            c0tf3.LIZ(StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
