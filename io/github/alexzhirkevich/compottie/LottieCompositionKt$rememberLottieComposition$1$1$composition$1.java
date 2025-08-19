package io.github.alexzhirkevich.compottie;

import X.AnonymousClass0971;
import X.InterfaceC373060EdB;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieCompositionKt$rememberLottieComposition$1$1$composition$1", f = "LottieComposition.kt", i = {1}, l = {IMOptSubThreadExperiment.ALL_OPEN, 64, 64}, m = "invokeSuspend", n = {"specInstance"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class LottieCompositionKt$rememberLottieComposition$1$1$composition$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LottieComposition>, Object> {
    public final /* synthetic */ AnonymousClass0971 $cache;
    public final /* synthetic */ Function1<Continuation<? super InterfaceC373060EdB>, Object> $spec;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LottieCompositionKt$rememberLottieComposition$1$1$composition$1(Function1<? super Continuation<? super InterfaceC373060EdB>, ? extends Object> function1, AnonymousClass0971 anonymousClass0971, Continuation<? super LottieCompositionKt$rememberLottieComposition$1$1$composition$1> continuation) {
        super(2, continuation);
        this.$spec = function1;
        this.$cache = anonymousClass0971;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottieCompositionKt$rememberLottieComposition$1$1$composition$1(this.$spec, this.$cache, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LottieComposition> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* renamed from: io.github.alexzhirkevich.compottie.LottieCompositionKt$rememberLottieComposition$1$1$composition$1$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Continuation<? super LottieComposition>, Object>, SuspendFunction {
        public AnonymousClass1(Object obj) {
            super(1, obj, InterfaceC373060EdB.class, TrackLoadSettingsAtom.TYPE, "load(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super LottieComposition> continuation) {
            return ((InterfaceC373060EdB) this.receiver).LIZ(continuation);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 3
            r4 = 2
            r1 = 1
            if (r0 == 0) goto L15
            if (r0 == r1) goto L23
            if (r0 == r4) goto L41
            if (r0 != r5) goto L56
            kotlin.ResultKt.throwOnFailure(r8)
        L14:
            return r8
        L15:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super X.0EdB>, java.lang.Object> r0 = r7.$spec
            r7.label = r1
            java.lang.Object r8 = r0.invoke(r7)
            if (r8 != r6) goto L26
            return r6
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
        L26:
            r1 = r8
            X.0EdB r1 = (X.InterfaceC373060EdB) r1
            X.0971 r3 = r7.$cache
            if (r3 == 0) goto L4a
            java.lang.String r2 = r1.getKey()
            io.github.alexzhirkevich.compottie.LottieCompositionKt$rememberLottieComposition$1$1$composition$1$1 r0 = new io.github.alexzhirkevich.compottie.LottieCompositionKt$rememberLottieComposition$1$1$composition$1$1
            r0.<init>(r1)
            r7.L$0 = r1
            r7.label = r4
            java.lang.Object r8 = r3.LIZ(r2, r0, r7)
            if (r8 != r6) goto L48
            return r6
        L41:
            java.lang.Object r1 = r7.L$0
            X.0EdB r1 = (X.InterfaceC373060EdB) r1
            kotlin.ResultKt.throwOnFailure(r8)
        L48:
            if (r8 != 0) goto L14
        L4a:
            r0 = 0
            r7.L$0 = r0
            r7.label = r5
            java.lang.Object r8 = r1.LIZ(r7)
            if (r8 != r6) goto L14
            return r6
        L56:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.LottieCompositionKt$rememberLottieComposition$1$1$composition$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
