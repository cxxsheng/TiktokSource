package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C0L56;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.bytedance.keva.Keva;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieCacheManager$getCompositionFromUrlWithCache$2$1$result$1", f = "TabLottieCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class TabLottieCacheManager$getCompositionFromUrlWithCache$2$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LottieComposition>, Object> {
    public final /* synthetic */ Ref.IntRef $cacheType;
    public final /* synthetic */ String $url;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLottieCacheManager$getCompositionFromUrlWithCache$2$1$result$1(String str, Ref.IntRef intRef, Continuation<? super TabLottieCacheManager$getCompositionFromUrlWithCache$2$1$result$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$cacheType = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLottieCacheManager$getCompositionFromUrlWithCache$2$1$result$1(this.$url, this.$cacheType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LottieComposition> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Keva keva = C0L56.LIZ;
            LottieComposition lottieCompositionLIZLLL = C0L56.LIZLLL(this.$url);
            if (lottieCompositionLIZLLL != null) {
                this.$cacheType.element = 2;
                return lottieCompositionLIZLLL;
            }
            LottieComposition value = LottieCompositionFactory.fromUrlSync(C0L56.LIZIZ(), this.$url).getValue();
            if (value != null) {
                this.$cacheType.element = 3;
                return value;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
