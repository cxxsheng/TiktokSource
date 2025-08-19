package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C0L56;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieCacheManager$getCompositionFromUrlWithCache$2", f = "TabLottieCacheManager.kt", i = {0}, l = {133}, m = "invokeSuspend", n = {"cacheType"}, s = {"L$3"})
/* loaded from: classes5.dex */
public final class TabLottieCacheManager$getCompositionFromUrlWithCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Throwable, Unit> $onFailed;
    public final /* synthetic */ Function2<LottieComposition, Integer, Unit> $onSuccess;
    public final /* synthetic */ String $tabId;
    public final /* synthetic */ String $url;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TabLottieCacheManager$getCompositionFromUrlWithCache$2(String str, String str2, Function2<? super LottieComposition, ? super Integer, Unit> function2, Function1<? super Throwable, Unit> function1, Continuation<? super TabLottieCacheManager$getCompositionFromUrlWithCache$2> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$tabId = str2;
        this.$onSuccess = function2;
        this.$onFailed = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLottieCacheManager$getCompositionFromUrlWithCache$2(this.$url, this.$tabId, this.$onSuccess, this.$onFailed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object obj2;
        Function2 function2;
        Ref.IntRef intRef;
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    intRef = (Ref.IntRef) this.L$3;
                    function2 = (Function2) this.L$2;
                    obj2 = this.L$1;
                    Object obj3 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str = obj3;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                String str2 = this.$url;
                obj2 = this.$tabId;
                function2 = this.$onSuccess;
                intRef = new Ref.IntRef();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                TabLottieCacheManager$getCompositionFromUrlWithCache$2$1$result$1 tabLottieCacheManager$getCompositionFromUrlWithCache$2$1$result$1 = new TabLottieCacheManager$getCompositionFromUrlWithCache$2$1$result$1(str2, intRef, null);
                this.L$0 = str2;
                this.L$1 = obj2;
                this.L$2 = function2;
                this.L$3 = intRef;
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, tabLottieCacheManager$getCompositionFromUrlWithCache$2$1$result$1, this);
                str = str2;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (LottieComposition) obj;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.lot.TabLottieCacheManager$getCompositionFromUrlWithCache$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (objCreateFailure != null) {
            ConcurrentHashMap concurrentHashMap = C0L56.LIZIZ.get(obj2);
            if (concurrentHashMap != null) {
            }
            function2.invoke(objCreateFailure, Boxing.boxInt(intRef.element));
            Result.m1866constructorimpl(objCreateFailure);
            Function1<Throwable, Unit> function1 = this.$onFailed;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Lazy lazy = TabLottieScope.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCompositionFromUrlWithCache: error: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                TabLottieScope.LIZ(StringBuilderCache.release(sb));
                function1.invoke(thM1869exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
        throw new Throwable("getCompositionError: get null");
    }
}
