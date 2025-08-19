package com.ss.android.ugc.aweme.ad.feed.quickpendant.base;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieResult;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter$Companion$bindLottieView$2$task$1", f = "BasePendantPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class BasePendantPresenter$Companion$bindLottieView$2$task$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LottieResult<LottieComposition>>, Object> {
    public final /* synthetic */ String $lottieSourceUrl;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePendantPresenter$Companion$bindLottieView$2$task$1(String str, Continuation<? super BasePendantPresenter$Companion$bindLottieView$2$task$1> continuation) {
        super(2, continuation);
        this.$lottieSourceUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePendantPresenter$Companion$bindLottieView$2$task$1(this.$lottieSourceUrl, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LottieResult<LottieComposition>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return LottieCompositionFactory.fromUrlSync(AppContextManager.INSTANCE.getApplicationContext(), this.$lottieSourceUrl);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
