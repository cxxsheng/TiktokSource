package com.ss.android.ugc.aweme.feed.presenter.handler.refresh;

import X.AbstractC1020580cYX;
import X.C03HC;
import X.C1020510cYQ;
import X.C1020520cYR;
import X.C1020630cYc;
import X.C1020750cYo;
import X.C1022820cc9;
import X.C206400k7;
import X.C21337218Vj;
import X.C2237781CbV;
import X.C997103oM;
import X.InterfaceC1020340cY9;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.FeedCacheDelayOnSplashOpt;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheConfig;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes17.dex */
public final class FeedLoadCacheHandler extends RecommendFeedFetchHandler {
    public Pair<C1020630cYc, C1020750cYo<FeedItemList>> feedCacheDataOnSplash;
    public boolean isFeedCacheLoaded;
    public final AtomicBoolean delayEmitOnSplash = new AtomicBoolean(false);
    public final Lazy uiHandler$delegate = LazyKt__LazyJVMKt.lazy((FeedLoadCacheHandler$uiHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$uiHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FeedLoadCacheHandler$uiHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy delayEmitObserver$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 388));
    public final Lazy timeoutEmitRunnable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 389));

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler", f = "FeedLoadCacheHandler.kt", i = {0, 0}, l = {194, 196, 199}, m = "emitResponseWithSplash", n = {"model", "response"}, s = {"L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$emitResponseWithSplash$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeedLoadCacheHandler.this.emitResponseWithSplash(null, null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler", f = "FeedLoadCacheHandler.kt", i = {0}, l = {89, 92}, m = "handle", n = {"chain"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$handle$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431051 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2431051(Continuation<? super C2431051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeedLoadCacheHandler.this.handle(null, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler", f = "FeedLoadCacheHandler.kt", i = {0, 0, 0, 0}, l = {136, 170}, m = "loadFeedCacheLocked", n = {"this", "model", "readyData", "response"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$loadFeedCacheLocked$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431061 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public /* synthetic */ Object result;

        public C2431061(Continuation<? super C2431061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeedLoadCacheHandler.this.loadFeedCacheLocked(null, 0, null, null, null, this);
        }
    }

    private final Runnable getTimeoutEmitRunnable() {
        return (Runnable) this.timeoutEmitRunnable$delegate.getValue();
    }

    public final Observer<C21337218Vj> getDelayEmitObserver() {
        return (Observer) this.delayEmitObserver$delegate.getValue();
    }

    public final Handler getUiHandler() {
        return (Handler) this.uiHandler$delegate.getValue();
    }

    private final void markFeedCacheWithSplash() {
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C21337218Vj value = C03HC.LIZ().LIZ.getValue();
        if (value != null && !Intrinsics.areEqual(value.LIZIZ, "UnKnown") && value.LIZ()) {
            C1022820cc9.LIZ("feed_cache_with_splash", 1);
        }
    }

    public final void resetFeedCacheOnSplash() {
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C03HC.LIZ().LIZ.removeObserver(getDelayEmitObserver());
        QmiHandler.removeCallbacks2(getUiHandler(), getTimeoutEmitRunnable());
        this.feedCacheDataOnSplash = null;
        this.delayEmitOnSplash.set(false);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$execEmitOnSplash$1", f = "FeedLoadCacheHandler.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$execEmitOnSplash$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2431041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1020630cYc $model;
        public final /* synthetic */ C1020750cYo<FeedItemList> $response;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2431041(C1020630cYc c1020630cYc, C1020750cYo<FeedItemList> c1020750cYo, Continuation<? super C2431041> continuation) {
            super(2, continuation);
            this.$model = c1020630cYc;
            this.$response = c1020750cYo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeedLoadCacheHandler.this.new C2431041(this.$model, this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                if (FeedLoadCacheHandler.this.delayEmitOnSplash.compareAndSet(false, true)) {
                    FeedLoadCacheHandler.this.resetFeedCacheOnSplash();
                    MutableSharedFlow<C1020750cYo<FeedItemList>> mutableSharedFlowLJIILIIL = this.$model.LJIILIIL();
                    C1020750cYo<FeedItemList> c1020750cYo = this.$response;
                    this.label = 1;
                    if (mutableSharedFlowLJIILIIL.emit(c1020750cYo, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$loadFeedCacheLocked$2", f = "FeedLoadCacheHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$loadFeedCacheLocked$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes14.dex */
    public static final class C2431072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2431072(Continuation<? super C2431072> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2431072(continuation);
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
                BootHomeStyleService.LIZ.getClass();
                BootHomeStyleService.Companion.LIZ().LJIILL("not_cache");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$notifyFeedCacheStatus$2", f = "FeedLoadCacheHandler.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$notifyFeedCacheStatus$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2431082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ MutableLiveData<Integer> $feedCacheStatus;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2431082(MutableLiveData<Integer> mutableLiveData, Continuation<? super C2431082> continuation) {
            super(2, continuation);
            this.$feedCacheStatus = mutableLiveData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2431082(this.$feedCacheStatus, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                long j = C206400k7.LIZIZ;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$feedCacheStatus.setValue(Boxing.boxInt(2));
            return Unit.INSTANCE;
        }
    }

    private final void ensureLaunchFinished(Lock lock) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (lock != null && FeedCacheConfig.LIZLLL.getValue().booleanValue()) {
            try {
                lock.tryLock(1500L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.fee125", "trcal1", "java/lang/InterruptedException", ProfileManager.VERSION);
            } catch (Throwable th) {
                C1020520cYR.LIZ(lock);
                throw th;
            }
            C1020520cYR.LIZ(lock);
        }
        C997103oM.LIZ.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "feed_cache_ensure_launch");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$handle$2", f = "FeedLoadCacheHandler.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler$handle$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> $chain;
        public final /* synthetic */ C1020510cYQ $param;
        public final /* synthetic */ Ref.ObjectRef<FeedItemList> $readyData;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C1020510cYQ c1020510cYQ, InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Ref.ObjectRef<FeedItemList> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$param = c1020510cYQ;
            this.$chain = interfaceC1020340cY9;
            this.$readyData = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeedLoadCacheHandler.this.new AnonymousClass2(this.$param, this.$chain, this.$readyData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                C1022820cc9.LIZJ("feed_cache_request_to_response");
                FeedLoadCacheHandler feedLoadCacheHandler = FeedLoadCacheHandler.this;
                C1020510cYQ c1020510cYQ = this.$param;
                Lock lock = c1020510cYQ.LJIJJ;
                int i2 = c1020510cYQ.LIZIZ;
                C1020630cYc c1020630cYcLIZIZ = this.$chain.LIZIZ();
                FeedItemList feedItemList = this.$readyData.element;
                this.label = 1;
                if (feedLoadCacheHandler.loadFeedCacheLocked(lock, i2, null, c1020630cYcLIZIZ, feedItemList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void execEmitOnSplash(C1020630cYc c1020630cYc, C1020750cYo<FeedItemList> c1020750cYo) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new C2431041(c1020630cYc, c1020750cYo, null), 3, null);
    }

    private final void delayEmitResponseOnSplash(final C1020630cYc c1020630cYc, C1020750cYo<FeedItemList> c1020750cYo) {
        this.feedCacheDataOnSplash = new Pair<>(c1020630cYc, c1020750cYo);
        Handler uiHandler = getUiHandler();
        uiHandler.post(new Runnable() { // from class: X.0cYP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZ.observe(c1020630cYc.b, this.getDelayEmitObserver(), false);
            }
        });
        Runnable timeoutEmitRunnable = getTimeoutEmitRunnable();
        C2237781CbV c2237781CbV = FeedCacheDelayOnSplashOpt.LIZ;
        uiHandler.postDelayed(timeoutEmitRunnable, ((Number) FeedCacheDelayOnSplashOpt.LJFF.getValue()).longValue());
    }

    public final Object notifyFeedCacheStatus(MutableLiveData<Integer> mutableLiveData, Continuation<? super Unit> continuation) {
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boxing.boxInt(1));
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate()), null, null, new C2431082(mutableLiveData, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014a  */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.AbstractC1020580cYX, X.C1020630cYc> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emitResponseWithSplash(X.C1020630cYc r11, X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler.emitResponseWithSplash(X.0cYc, X.0cYo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadFeedCacheLocked(java.util.concurrent.locks.Lock r19, int r20, androidx.lifecycle.MutableLiveData<java.lang.Integer> r21, X.C1020630cYc r22, com.ss.android.ugc.aweme.feed.model.FeedItemList r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.handler.refresh.FeedLoadCacheHandler.loadFeedCacheLocked(java.util.concurrent.locks.Lock, int, androidx.lifecycle.MutableLiveData, X.0cYc, com.ss.android.ugc.aweme.feed.model.FeedItemList, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
