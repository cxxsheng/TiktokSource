package io.github.alexzhirkevich.compottie;

import X.C0EVB;
import X.C0FC8;
import io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieComposition$loadFontsInternal$2$1$1", f = "LottieComposition.kt", i = {}, l = {293}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LottieComposition$loadFontsInternal$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends C0FC8>>>, Object> {
    public final /* synthetic */ C0EVB $fontManager;
    public final /* synthetic */ LottieFontAsset $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieComposition$loadFontsInternal$2$1$1(LottieFontAsset lottieFontAsset, C0EVB c0evb, Continuation<? super LottieComposition$loadFontsInternal$2$1$1> continuation) {
        super(2, continuation);
        this.$it = lottieFontAsset;
        this.$fontManager = c0evb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottieComposition$loadFontsInternal$2$1$1(this.$it, this.$fontManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends C0FC8>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<? extends Pair<String, ? extends C0FC8>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<String, ? extends C0FC8>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[Catch: all -> 0x0058, CancellationException -> 0x0081, TryCatch #2 {CancellationException -> 0x0081, all -> 0x0058, blocks: (B:15:0x0032, B:16:0x0035, B:17:0x0037, B:19:0x003d, B:9:0x0018, B:11:0x001e), top: B:28:0x0008 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L15
            if (r0 != r3) goto Ld
            goto L32
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L15:
            kotlin.ResultKt.throwOnFailure(r6)
            io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset r0 = r5.$it     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            X.0FC8 r6 = r0.LJIIIIZZ     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            if (r6 != 0) goto L37
            X.0EVB r1 = r5.$fontManager     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            kotlin.Lazy r0 = r0.LJIIIZ     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            io.github.alexzhirkevich.compottie.assets.LottieFontSpec r0 = (io.github.alexzhirkevich.compottie.assets.LottieFontSpec) r0     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            r5.label = r3     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            r1.LIZ()     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            if (r2 != 0) goto L30
            return r2
        L30:
            r6 = r4
            goto L35
        L32:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
        L35:
            X.0FC8 r6 = (X.C0FC8) r6     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
        L37:
            io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset r1 = r5.$it     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            r1.LJIIIIZZ = r6     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            if (r6 == 0) goto L80
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            java.lang.String r0 = r1.LIZ     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r6)     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            r0 = 0
            r2[r0] = r1     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset r0 = r5.$it     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            java.lang.String r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r6)     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            r2[r3] = r0     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            java.util.List r4 = kotlin.collections.CollectionsKt.listOf(r2)     // Catch: java.lang.Throwable -> L58 java.util.concurrent.CancellationException -> L81
            return r4
        L58:
            r3 = move-exception
            X.0Ecc r2 = X.C0EVA.LIZIZ
            if (r2 == 0) goto L80
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Font asset failed to load: "
            r1.append(r0)
            io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset r0 = r5.$it
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            java.lang.String r0 = " - "
            r1.append(r0)
            io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset r0 = r5.$it
            java.lang.String r0 = r0.LIZIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZ(r0, r3)
        L80:
            return r4
        L81:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.LottieComposition$loadFontsInternal$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
