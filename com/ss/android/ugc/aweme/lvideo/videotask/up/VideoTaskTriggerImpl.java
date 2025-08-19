package com.ss.android.ugc.aweme.lvideo.videotask.up;

import X.C1101670efK;
import X.C832370WeG;
import X.C832380WeH;
import X.C832450WeO;
import X.InterfaceC1101630efG;
import X.InterfaceC1101640efH;
import X.InterfaceC1102150eg6;
import X.InterfaceC1102410egW;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lvideo.ab.VideoTaskFlowerAB;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.VideoTaskReason;
import com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Pair;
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
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes19.dex */
public final class VideoTaskTriggerImpl implements InterfaceC1102150eg6 {
    public final /* synthetic */ C832380WeH $$delegate_0 = C832370WeG.LIZ("task_tr");
    public CoroutineScope bindScope;
    public LVTVideoTaskDelegate mVideoTaskDelegate;

    public InterfaceC1101630efG getLogger() {
        return this.$$delegate_0.LIZ;
    }

    @Override // X.InterfaceC1102150eg6
    public void onDestory() {
        Lazy lazy = VideoTaskFlowerAB.LIZ;
        getLogger().log("onDestroy", null);
        CoroutineScope coroutineScope = this.bindScope;
        if (coroutineScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindScope");
            coroutineScope = null;
        }
        CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0efN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1101670efK.LIZIZ.LIZ.LIZ.log("destroy delegate", null);
                LVTVideoTaskDelegate lVTVideoTaskDelegate = C1101670efK.LIZJ;
                if (lVTVideoTaskDelegate != null && lVTVideoTaskDelegate.b.getCurrentState() != Lifecycle.State.DESTROYED) {
                    lVTVideoTaskDelegate.b.setCurrentState(Lifecycle.State.DESTROYED);
                    C832390WeI c832390WeI = lVTVideoTaskDelegate.a.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDestroy ");
                    sb.append(lVTVideoTaskDelegate);
                    c832390WeI.log(StringBuilderCache.release(sb), null);
                    CoroutineScopeKt.cancel$default(lVTVideoTaskDelegate.c, null, 1, null);
                    Disposable disposable = lVTVideoTaskDelegate.f;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
                C1101670efK.LIZJ = null;
            }
        });
        this.mVideoTaskDelegate = null;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskTriggerImpl$onCreate$1", f = "VideoTaskTriggerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskTriggerImpl$onCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC1101640efH $delegate;
        public final /* synthetic */ InterfaceC1102410egW $task;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC1102410egW interfaceC1102410egW, InterfaceC1101640efH interfaceC1101640efH, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$task = interfaceC1102410egW;
            this.$delegate = interfaceC1101640efH;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoTaskTriggerImpl.this.new AnonymousClass1(this.$task, this.$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskTriggerImpl$onCreate$1$1", f = "VideoTaskTriggerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskTriggerImpl$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03031 extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends VideoTaskReason>, Continuation<? super Unit>, Object> {
            public final /* synthetic */ InterfaceC1101640efH $delegate;
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ VideoTaskTriggerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03031(VideoTaskTriggerImpl videoTaskTriggerImpl, InterfaceC1101640efH interfaceC1101640efH, Continuation<? super C03031> continuation) {
                super(2, continuation);
                this.this$0 = videoTaskTriggerImpl;
                this.$delegate = interfaceC1101640efH;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03031 c03031 = new C03031(this.this$0, this.$delegate, continuation);
                c03031.L$0 = obj;
                return c03031;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Boolean, ? extends VideoTaskReason> pair, Continuation<? super Unit> continuation) {
                return invoke2((Pair<Boolean, ? extends VideoTaskReason>) pair, continuation);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Pair<Boolean, ? extends VideoTaskReason> pair, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.L$0;
                    InterfaceC1101630efG logger = this.this$0.getLogger();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("videoPlaying ");
                    sb.append(pair);
                    logger.log(StringBuilderCache.release(sb), null);
                    if (((Boolean) pair.getFirst()).booleanValue()) {
                        this.$delegate.LIZIZ(((VideoTaskReason) pair.getSecond()).getReason());
                    } else {
                        this.$delegate.LIZJ(((VideoTaskReason) pair.getSecond()).getReason());
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow<Pair<Boolean, VideoTaskReason>> mutableStateFlow;
            Flow flowOnEach;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoTaskTriggerImpl.this.mVideoTaskDelegate = C1101670efK.LIZIZ.LIZ();
                InterfaceC1101630efG logger = VideoTaskTriggerImpl.this.getLogger();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trigger onCreate, fromCache=");
                sb.append(this.$task.LIZJ());
                sb.append(", start=");
                sb.append(this.$task.getStartTime());
                sb.append(", delegate=");
                sb.append(VideoTaskTriggerImpl.this.mVideoTaskDelegate);
                CoroutineScope coroutineScope = null;
                logger.log(StringBuilderCache.release(sb), null);
                VideoTaskTriggerImpl videoTaskTriggerImpl = VideoTaskTriggerImpl.this;
                LVTVideoTaskDelegate lVTVideoTaskDelegate = videoTaskTriggerImpl.mVideoTaskDelegate;
                if (lVTVideoTaskDelegate != null && (mutableStateFlow = lVTVideoTaskDelegate.i) != null && (flowOnEach = FlowKt.onEach(mutableStateFlow, new C03031(videoTaskTriggerImpl, this.$delegate, null))) != null) {
                    CoroutineScope coroutineScope2 = VideoTaskTriggerImpl.this.bindScope;
                    if (coroutineScope2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bindScope");
                    } else {
                        coroutineScope = coroutineScope2;
                    }
                    FlowKt.launchIn(flowOnEach, coroutineScope);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.InterfaceC1102150eg6
    public void onCreate(InterfaceC1102410egW task, InterfaceC1101640efH delegate) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Lazy lazy = VideoTaskFlowerAB.LIZ;
        InterfaceC1101630efG logger = getLogger();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create, thread=");
        sb.append(ThreadMethodProxy.currentThread());
        logger.log(StringBuilderCache.release(sb), null);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(C832450WeO.LIZ));
        this.bindScope = CoroutineScope;
        if (CoroutineScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindScope");
            CoroutineScope = null;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(task, delegate, null), 3, null);
    }
}
