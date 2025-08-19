package io.github.alexzhirkevich.compottie;

import X.AnonymousClass0971;
import X.C0EVA;
import X.InterfaceC373060EdB;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottieCompositionKt$rememberLottieComposition$1$1", f = "LottieComposition.kt", i = {2}, l = {BaseNotice.CREATOR, 66, 68, 71}, m = "invokeSuspend", n = {"c"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class LottieCompositionKt$rememberLottieComposition$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AnonymousClass0971 $cache;
    public final /* synthetic */ LottieCompositionResultImpl $result;
    public final /* synthetic */ Function1<Continuation<? super InterfaceC373060EdB>, Object> $spec;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LottieCompositionKt$rememberLottieComposition$1$1(LottieCompositionResultImpl lottieCompositionResultImpl, Function1<? super Continuation<? super InterfaceC373060EdB>, ? extends Object> function1, AnonymousClass0971 anonymousClass0971, Continuation<? super LottieCompositionKt$rememberLottieComposition$1$1> continuation) {
        super(2, continuation);
        this.$result = lottieCompositionResultImpl;
        this.$spec = function1;
        this.$cache = anonymousClass0971;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottieCompositionKt$rememberLottieComposition$1$1(this.$result, this.$spec, this.$cache, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (CancellationException e) {
            LottieCompositionResultImpl lottieCompositionResultImpl = this.$result;
            this.L$0 = e;
            this.label = 3;
            if (lottieCompositionResultImpl.LJIILJJIL(e, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw e;
        } catch (Throwable th) {
            LottieCompositionResultImpl lottieCompositionResultImpl2 = this.$result;
            CompottieException compottieException = new CompottieException("Composition failed to load", th);
            this.label = 4;
            if (lottieCompositionResultImpl2.LJIILJJIL(compottieException, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        Throwable th2 = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        throw th2;
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullParameter(C0EVA.LIZ, "<this>");
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            LottieCompositionKt$rememberLottieComposition$1$1$composition$1 lottieCompositionKt$rememberLottieComposition$1$1$composition$1 = new LottieCompositionKt$rememberLottieComposition$1$1$composition$1(this.$spec, this.$cache, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, lottieCompositionKt$rememberLottieComposition$1$1$composition$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        LottieCompositionResultImpl lottieCompositionResultImpl3 = this.$result;
        this.label = 2;
        if (lottieCompositionResultImpl3.LJI((LottieComposition) obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
