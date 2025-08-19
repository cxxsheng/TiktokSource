package io.github.alexzhirkevich.compottie;

import X.C0EV3;
import X.C0EV6;
import X.C0EV8;
import X.C0EVA;
import X.C370480EXr;
import X.C372710Ecc;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.assets.ImageAsset;
import io.github.alexzhirkevich.compottie.internal.assets.LottieAsset;
import java.util.concurrent.CancellationException;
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

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieComposition$loadAssets$2$1$1", f = "LottieComposition.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LottieComposition$loadAssets$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LottieAsset $asset;
    public final /* synthetic */ C0EV8 $assetsManager;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieComposition$loadAssets$2$1$1(C0EV8 c0ev8, LottieAsset lottieAsset, Continuation<? super LottieComposition$loadAssets$2$1$1> continuation) {
        super(2, continuation);
        this.$assetsManager = c0ev8;
        this.$asset = lottieAsset;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottieComposition$loadAssets$2$1$1(this.$assetsManager, this.$asset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                C0EV8 c0ev8 = this.$assetsManager;
                C370480EXr c370480EXr = ((ImageAsset) this.$asset).LJII;
                this.label = 1;
                obj = c0ev8.LIZ(c370480EXr, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C0EV6 c0ev6 = (C0EV6) obj;
            if (c0ev6 != null) {
                LottieAsset lottieAsset = this.$asset;
                ImageAsset imageAsset = (ImageAsset) lottieAsset;
                C0EV3 bitmap = c0ev6.LIZ(((ImageAsset) lottieAsset).LIZIZ(), ((ImageAsset) lottieAsset).LIZ());
                imageAsset.getClass();
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                imageAsset.LJIIIIZZ = imageAsset.LIZJ(bitmap);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            C372710Ecc c372710Ecc = C0EVA.LIZIZ;
            if (c372710Ecc != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Image asset failed to load: ");
                sb.append(((ImageAsset) this.$asset).LIZLLL);
                c372710Ecc.LIZ(StringBuilderCache.release(sb), th);
            }
        }
        return Unit.INSTANCE;
    }
}
