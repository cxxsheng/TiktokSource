package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C0L56;
import X.C807102yo;
import X.InterfaceC415110G9i;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.homepage.experiment.HomeActivityLottieEffectControlExp;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.lottie.MPFTabLottieComponent$onViewCreated$1", f = "MPFTabLottieComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes47.dex */
public final class MPFTabLottieComponent$onViewCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MPFTabLottieComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPFTabLottieComponent$onViewCreated$1(MPFTabLottieComponent mPFTabLottieComponent, Continuation<? super MPFTabLottieComponent$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = mPFTabLottieComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MPFTabLottieComponent$onViewCreated$1(this.this$0, continuation);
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
            C807102yo c807102yo = HomeTabLottieConfigManager.LIZ;
            MPFTabLottieComponent mPFTabLottieComponent = this.this$0;
            if (HomeTabLottiePreloadExp.LIZ()) {
                HomeTabLottieConfigManager.LIZ((InterfaceC415110G9i) mPFTabLottieComponent.a.getValue());
                Keva keva = C0L56.LIZ;
                Map lottieRes = HomeTabLottieConfigManager.LIZIZ();
                Intrinsics.checkNotNullParameter(lottieRes, "lottieRes");
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) TabLottieScope.LIZ.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new TabLottieCacheManager$preloadToLocal$1(lottieRes, null), 2, null);
            }
            if (HomeActivityLottieEffectControlExp.LIZ().LIZIZ()) {
                HomeTabLottieConfigManager.LIZ((InterfaceC415110G9i) mPFTabLottieComponent.b.getValue());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
