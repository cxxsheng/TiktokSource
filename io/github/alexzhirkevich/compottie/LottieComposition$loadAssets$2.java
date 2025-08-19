package io.github.alexzhirkevich.compottie;

import X.C0EV8;
import com.GlobalProxyLancet;
import io.github.alexzhirkevich.compottie.internal.assets.ImageAsset;
import io.github.alexzhirkevich.compottie.internal.assets.LottieAsset;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieComposition$loadAssets$2", f = "LottieComposition.kt", i = {}, l = {276}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LottieComposition$loadAssets$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<LottieAsset> $assets;
    public final /* synthetic */ C0EV8 $assetsManager;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LottieComposition$loadAssets$2(List<? extends LottieAsset> list, C0EV8 c0ev8, Continuation<? super LottieComposition$loadAssets$2> continuation) {
        super(2, continuation);
        this.$assets = list;
        this.$assetsManager = c0ev8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LottieComposition$loadAssets$2 lottieComposition$loadAssets$2 = new LottieComposition$loadAssets$2(this.$assets, this.$assetsManager, continuation);
        lottieComposition$loadAssets$2.L$0 = obj;
        return lottieComposition$loadAssets$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job jobLaunch$default;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<LottieAsset> list = this.$assets;
            C0EV8 c0ev8 = this.$assetsManager;
            ArrayList arrayList = new ArrayList();
            for (LottieAsset lottieAsset : list) {
                if ((lottieAsset instanceof ImageAsset) && ((ImageAsset) lottieAsset).LJIIIIZZ == null && (jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new LottieComposition$loadAssets$2$1$1(c0ev8, lottieAsset, null), 2, null)) != null) {
                    arrayList.add(jobLaunch$default);
                }
            }
            this.label = 1;
            if (AwaitKt.joinAll(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
