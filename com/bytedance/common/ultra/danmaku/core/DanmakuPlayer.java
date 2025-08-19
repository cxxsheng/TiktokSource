package com.bytedance.common.ultra.danmaku.core;

import android.graphics.Rect;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.core.DanmakuPlayer;
import com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor;
import com.bytedance.common.ultra.danmaku.core.IDanmakuTimer;
import com.bytedance.common.ultra.danmaku.core.IUpdateDriver;
import com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource;
import com.bytedance.common.ultra.danmaku.empty.EError;
import com.bytedance.common.ultra.danmaku.empty.ESHolderKey;
import com.bytedance.common.ultra.danmaku.empty.ESTrackCenter;
import com.bytedance.common.ultra.danmaku.features.IDanmakuFeature;
import com.bytedance.common.ultra.danmaku.features.IDanmakuFilterRegister;
import com.bytedance.common.ultra.danmaku.features.IDanmakuGuideFeature;
import com.bytedance.common.ultra.danmaku.features.IDanmakuMask;
import com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback;
import com.bytedance.common.ultra.danmaku.features.IDanmakuUserInteract;
import com.bytedance.common.ultra.danmaku.filter.FilterRegister;
import com.bytedance.common.ultra.danmaku.layer.IDanmakuLayer;
import com.bytedance.common.ultra.danmaku.layer.LayerParams;
import com.bytedance.common.ultra.danmaku.layer.SingleDanmakuRetainer;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.common.ultra.danmaku.monitor.GlobalMonitor;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.render.IRender;
import com.bytedance.common.ultra.danmaku.render.RenderRootImpl;
import com.bytedance.common.ultra.danmaku.render.mask.MaskRenderer;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.android.HandlerDispatcherKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DanmakuPlayer implements IDanmakuPlayer, IDanmakuMonitor {
    public static volatile HandlerThread danmakusHandlerThread;
    public final MutableStateFlow<IUpdateDriver.DriverState> _driverState;
    public final MutableStateFlow<IDanmakuPlayback.State> _playbackState;
    public DanmakuContext context;
    public DanmakuEngine engine;
    public final ESHolderKey esHolderKey;
    public final CoroutineExceptionHandler exceptionHandler;
    public final Map<KClass<? extends IDanmakuFeature>, IDanmakuFeature> extendActions;
    public final FilterRegister filterRegister;
    public final DanmakuPlayer$guideDanmakusGenerator$1 guideDanmakusGenerator;
    public final DanmakuPlayer$guideFeature$1 guideFeature;
    public volatile boolean isPrepared;
    public long lastRenderFrameTimeNanos;
    public long lastUpdateFrameTimeNanos;
    public DanmakuConfig mConfig;
    public IDanmakuView mDanmakuView;
    public IDanmakuDataSource mDataSource;
    public final DanmakuPlayer$mPlayback$1 mPlayback;
    public final MaskRenderer maskRenderer;
    public final DanmakuMonitor monitor;
    public Job prepareJob;
    public final long seekThreshold;
    public final DefaultTimer timer;
    public IUpdateDriver updateDriver;
    public final long upperIntervalNans;
    public final View.OnLayoutChangeListener viewLayoutChangedListener;
    public Job viewVisibleMonitorJob;
    public final Rect viewVisibleRect;
    public static final Companion Companion = new Companion();
    public static final int $stable = 8;

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor
    public void setDanmakuEventListener(IDanmakuMonitor.EventListener eventListener) {
        this.monitor.setDanmakuEventListener(eventListener);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public DanmakuConfig config() {
        return this.mConfig;
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public IDanmakuDataSource currentDataSource() {
        return this.mDataSource;
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public StateFlow<IUpdateDriver.DriverState> getDriverStateFlow() {
        return this._driverState;
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public DanmakuTime danmakuTime() {
        return this.timer.getDanmakuTime();
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public StateFlow<IDanmakuPlayback.State> playBackState() {
        return FlowKt.asStateFlow(this._playbackState);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public void prepareRenderCanvas() {
        IDanmakuView iDanmakuView = this.mDanmakuView;
        if (iDanmakuView != null) {
            iDanmakuView.prepareRenderCanvas();
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public void release() {
        reset();
        GlobalMonitor.INSTANCE.onStop(this);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public int currentPlayDanmakuCount() {
        if (this.isPrepared) {
            DanmakuEngine danmakuEngine = this.engine;
            if (danmakuEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
                danmakuEngine = null;
            }
            return danmakuEngine.getRenderRoot().renderDanmakusCount();
        }
        return 0;
    }

    public static final class Companion {
        public final synchronized HandlerThread getDanmakusThread() {
            if (DanmakuPlayer.danmakusHandlerThread != null) {
                HandlerThread handlerThread = DanmakuPlayer.danmakusHandlerThread;
                boolean z = false;
                if (handlerThread != null && ThreadMethodProxy.isAlive(handlerThread)) {
                    z = true;
                }
                if (z) {
                    HandlerThread handlerThread2 = DanmakuPlayer.danmakusHandlerThread;
                    Intrinsics.checkNotNull(handlerThread2);
                    return handlerThread2;
                }
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("danmaku-driver", DanmakuGlobalConfig.Companion.getInstance().getDriverThreadPriority());
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            DanmakuPlayer.danmakusHandlerThread = pthreadHandlerThreadV2;
            HandlerThread handlerThread3 = DanmakuPlayer.danmakusHandlerThread;
            Intrinsics.checkNotNull(handlerThread3);
            return handlerThread3;
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public void reset() {
        Job job = this.prepareJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (this.isPrepared) {
            IUpdateDriver iUpdateDriver = this.updateDriver;
            if (iUpdateDriver == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateDriver");
                iUpdateDriver = null;
            }
            iUpdateDriver.release();
            DanmakuContext danmakuContext = this.context;
            if (danmakuContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                danmakuContext = null;
            }
            JobKt__JobKt.cancel$default(danmakuContext.getBatchCoroutineContext(), (CancellationException) null, 1, (Object) null);
            DanmakuContext danmakuContext2 = this.context;
            if (danmakuContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                danmakuContext2 = null;
            }
            CoroutineScopeKt.cancel$default(danmakuContext2.getDriverCoroutineScope(), null, 1, null);
        }
        this.isPrepared = false;
        this.prepareJob = null;
    }

    public final void requestNextRender(int i) {
        IDanmakuView iDanmakuView = this.mDanmakuView;
        if (iDanmakuView != null) {
            iDanmakuView.requestNextFrame(i);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public void setDataSource(IDanmakuDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.mDataSource = dataSource;
        if (this.isPrepared) {
            DanmakuEngine danmakuEngine = this.engine;
            if (danmakuEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
                danmakuEngine = null;
            }
            danmakuEngine.setDataSource(dataSource);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public void tryUpdatePlayTime(long j) {
        if (currentPlayDanmakuCount() > 0) {
            return;
        }
        IDanmakuTimer.DefaultImpls.reset$default(this.timer, j, false, 2, null);
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$playback$2", f = "DanmakuPlayer.kt", i = {}, l = {432, 433}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$playback$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2428512 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> $block;
        public final /* synthetic */ IDanmakuView $danmakuView;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2428512(IDanmakuView iDanmakuView, Function2<? super IDanmakuPlayback, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C2428512> continuation) {
            super(2, continuation);
            this.$danmakuView = iDanmakuView;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuPlayer.this.new C2428512(this.$danmakuView, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$playback$2$1", f = "DanmakuPlayer.kt", i = {}, l = {434}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$playback$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> $block;
            public int label;
            public final /* synthetic */ DanmakuPlayer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Function2<? super IDanmakuPlayback, ? super Continuation<? super Unit>, ? extends Object> function2, DanmakuPlayer danmakuPlayer, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$block = function2;
                this.this$0 = danmakuPlayer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$block, this.this$0, continuation);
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
                    Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> function2 = this.$block;
                    DanmakuPlayer$mPlayback$1 danmakuPlayer$mPlayback$1 = this.this$0.mPlayback;
                    this.label = 1;
                    if (function2.invoke(danmakuPlayer$mPlayback$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                DanmakuPlayer danmakuPlayer = DanmakuPlayer.this;
                IDanmakuView iDanmakuView = this.$danmakuView;
                CoroutineContext computeCoroutineContext = DanmakuGlobalConfig.Companion.getInstance().getComputeCoroutineContext();
                this.label = 1;
                if (danmakuPlayer.prepare(iDanmakuView, computeCoroutineContext, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            DanmakuContext danmakuContext = DanmakuPlayer.this.context;
            if (danmakuContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                danmakuContext = null;
            }
            MainCoroutineDispatcher driverCoroutineContext = danmakuContext.getDriverCoroutineContext();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, DanmakuPlayer.this, null);
            this.label = 2;
            if (BuildersKt.withContext(driverCoroutineContext, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$prepare$2", f = "DanmakuPlayer.kt", i = {}, l = {259}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$prepare$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2428522 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ CoroutineContext $computeContext;
        public final /* synthetic */ IDanmakuView $danmakuView;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2428522(IDanmakuView iDanmakuView, CoroutineContext coroutineContext, Continuation<? super C2428522> continuation) {
            super(2, continuation);
            this.$danmakuView = iDanmakuView;
            this.$computeContext = coroutineContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuPlayer.this.new C2428522(this.$danmakuView, this.$computeContext, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$prepare$2$1", f = "DanmakuPlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$prepare$2$1, reason: invalid class name */
        /* loaded from: classes54.dex */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(continuation);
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
                    DanmakuGlobalConfig.Companion.getInstance().getDriverInitBlock().invoke();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Looper looper;
            MainCoroutineDispatcher mainCoroutineDispatcherFrom$default;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            DanmakuContext danmakuContext = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                if (DanmakuPlayer.this.isPrepared) {
                    return Unit.INSTANCE;
                }
                if (this.$danmakuView.renderOnUIThread()) {
                    looper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    mainCoroutineDispatcherFrom$default = Dispatchers.getMain();
                } else {
                    looper = DanmakuPlayer.Companion.getDanmakusThread().getLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looper);
                    QmiHandler.setName2(transmitHandler, "DanmakuPlayer$prepare$2_invokeSuspend");
                    mainCoroutineDispatcherFrom$default = HandlerDispatcherKt.from$default(transmitHandler, null, 1, null);
                }
                CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcherFrom$default.plus(DanmakuPlayer.this.exceptionHandler));
                DanmakuPlayer danmakuPlayer = DanmakuPlayer.this;
                DanmakuConfig danmakuConfig = danmakuPlayer.mConfig;
                KClass<?> kClassCanvasType = this.$danmakuView.canvasType();
                Intrinsics.checkNotNull(looper);
                danmakuPlayer.context = new DanmakuContext(danmakuConfig, kClassCanvasType, looper, CoroutineScope, mainCoroutineDispatcherFrom$default, this.$computeContext, DanmakuPlayer.this.exceptionHandler);
                DanmakuPlayer danmakuPlayer2 = DanmakuPlayer.this;
                DefaultTimer defaultTimer = danmakuPlayer2.timer;
                DanmakuContext danmakuContext2 = danmakuPlayer2.context;
                if (danmakuContext2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    danmakuContext2 = null;
                }
                RenderRootImpl renderRootImpl = new RenderRootImpl(danmakuPlayer2, defaultTimer, danmakuContext2, new DanmakuPlayer$prepare$2$renderRoot$1(DanmakuPlayer.this), this.$danmakuView.getViewVisibleState(), DanmakuPlayer.this.maskRenderer);
                VsyncUpdateDriver vsyncUpdateDriver = new VsyncUpdateDriver(looper);
                DanmakuGlobalConfig.Companion companion = DanmakuGlobalConfig.Companion;
                if (companion.getInstance().getLayerTypes().size() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int iIntValue = ((Number) CollectionsKt___CollectionsKt.first((List) companion.getInstance().getLayerTypes())).intValue();
                    DanmakuContext danmakuContext3 = DanmakuPlayer.this.context;
                    if (danmakuContext3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        danmakuContext3 = null;
                    }
                    IDanmakuLayer iDanmakuLayerCreateLayer = companion.getInstance().getLayerFactory().createLayer(new LayerParams(iIntValue, danmakuContext3, DanmakuPlayer.this.viewVisibleRect.width()));
                    if (iDanmakuLayerCreateLayer != null) {
                        iDanmakuLayerCreateLayer.setMonitor(DanmakuPlayer.this.monitor);
                        SingleDanmakuRetainer singleDanmakuRetainer = new SingleDanmakuRetainer(iDanmakuLayerCreateLayer, new DanmakuPlayer$prepare$2$retainer$1(DanmakuPlayer.this));
                        DanmakuPlayer danmakuPlayer3 = DanmakuPlayer.this;
                        DanmakuContext danmakuContext4 = danmakuPlayer3.context;
                        if (danmakuContext4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            danmakuContext4 = null;
                        }
                        DanmakuPlayer danmakuPlayer4 = DanmakuPlayer.this;
                        danmakuPlayer3.engine = new DanmakuEngine(danmakuContext4, vsyncUpdateDriver, danmakuPlayer4.timer, danmakuPlayer4, renderRootImpl, singleDanmakuRetainer, danmakuPlayer4.monitor, 0, danmakuPlayer4.filterRegister, danmakuPlayer4.guideDanmakusGenerator, danmakuPlayer4.mDataSource);
                        DanmakuPlayer danmakuPlayer5 = DanmakuPlayer.this;
                        DanmakuEngine danmakuEngine = danmakuPlayer5.engine;
                        if (danmakuEngine == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("engine");
                            danmakuEngine = null;
                        }
                        danmakuPlayer5.initDriverState(vsyncUpdateDriver, danmakuEngine);
                        DanmakuContext danmakuContext5 = DanmakuPlayer.this.context;
                        if (danmakuContext5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            danmakuContext5 = null;
                        }
                        MainCoroutineDispatcher driverCoroutineContext = danmakuContext5.getDriverCoroutineContext();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                        this.label = 1;
                        if (BuildersKt.withContext(driverCoroutineContext, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new IllegalArgumentException("未实现布局类型");
                    }
                } else {
                    throw new IllegalArgumentException("未实现布局类型");
                }
            }
            DanmakuPlayer danmakuPlayer6 = DanmakuPlayer.this;
            DanmakuContext danmakuContext6 = danmakuPlayer6.context;
            if (danmakuContext6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                danmakuContext = danmakuContext6;
            }
            danmakuPlayer6.initViewState(danmakuContext, this.$danmakuView);
            DanmakuPlayer.this.isPrepared = true;
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$initViewState$1", f = "DanmakuPlayer.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$initViewState$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2428491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IDanmakuView $danmakuView;
        public int label;
        public final /* synthetic */ DanmakuPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2428491(IDanmakuView iDanmakuView, DanmakuPlayer danmakuPlayer, Continuation<? super C2428491> continuation) {
            super(2, continuation);
            this.$danmakuView = iDanmakuView;
            this.this$0 = danmakuPlayer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2428491(this.$danmakuView, this.this$0, continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> viewVisibleState = this.$danmakuView.getViewVisibleState();
                final DanmakuPlayer danmakuPlayer = this.this$0;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer.initViewState.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        String simpleName;
                        Integer numBoxInt;
                        DanmakuPlayer danmakuPlayer2 = danmakuPlayer;
                        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
                        IUpdateDriver iUpdateDriver = null;
                        if (logger != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("viewVisibleStateChanged:view=");
                            IDanmakuView iDanmakuView = danmakuPlayer2.mDanmakuView;
                            if (iDanmakuView != null) {
                                simpleName = iDanmakuView.getClass().getSimpleName();
                            } else {
                                simpleName = null;
                            }
                            sb.append(simpleName);
                            sb.append('@');
                            IDanmakuView iDanmakuView2 = danmakuPlayer2.mDanmakuView;
                            if (iDanmakuView2 != null) {
                                numBoxInt = Boxing.boxInt(iDanmakuView2.hashCode());
                            } else {
                                numBoxInt = null;
                            }
                            sb.append(numBoxInt);
                            sb.append(",visible=");
                            sb.append(z);
                            sb.append(",driver=");
                            IUpdateDriver iUpdateDriver2 = danmakuPlayer2.updateDriver;
                            if (iUpdateDriver2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("updateDriver");
                                iUpdateDriver2 = null;
                            }
                            sb.append(iUpdateDriver2);
                            IDanmakuLog.DefaultImpls.d$default(logger, "danmaku_render", StringBuilderCache.release(sb), false, null, 12, null);
                        }
                        if (z) {
                            IUpdateDriver iUpdateDriver3 = danmakuPlayer.updateDriver;
                            if (iUpdateDriver3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("updateDriver");
                            } else {
                                iUpdateDriver = iUpdateDriver3;
                            }
                            iUpdateDriver.cancelIdle();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (viewVisibleState.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$playback$1", f = "DanmakuPlayer.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$playback$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2428501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> $block;
        public int label;
        public final /* synthetic */ DanmakuPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2428501(Function2<? super IDanmakuPlayback, ? super Continuation<? super Unit>, ? extends Object> function2, DanmakuPlayer danmakuPlayer, Continuation<? super C2428501> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.this$0 = danmakuPlayer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2428501(this.$block, this.this$0, continuation);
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
                Function2<IDanmakuPlayback, Continuation<? super Unit>, Object> function2 = this.$block;
                DanmakuPlayer$mPlayback$1 danmakuPlayer$mPlayback$1 = this.this$0.mPlayback;
                this.label = 1;
                if (function2.invoke(danmakuPlayer$mPlayback$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static final Unit maskRenderer$lambda$2(DanmakuPlayer danmakuPlayer) {
        DanmakuContext danmakuContext = danmakuPlayer.context;
        if (danmakuContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            danmakuContext = null;
        }
        BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuPlayer$maskRenderer$lambda$2$$inlined$runOnDriverThread$1(null, danmakuPlayer), 2, null);
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public void setDanmakuView(IDanmakuView danmakuView) {
        Intrinsics.checkNotNullParameter(danmakuView, "danmakuView");
        if (Intrinsics.areEqual(danmakuView, this.mDanmakuView)) {
            return;
        }
        if (this.mDanmakuView == null) {
            danmakuView.setRender(new IRender() { // from class: X.0XCn
                @Override // com.bytedance.common.ultra.danmaku.render.IRender
                public final void render(Object obj) {
                    DanmakuPlayer.setDanmakuView$lambda$8(this.LIZ, obj);
                }
            });
            this.mDanmakuView = danmakuView;
            return;
        }
        throw new IllegalArgumentException("已经绑定过View了");
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public void modifyConfig(Function1<? super DanmakuConfig, DanmakuConfig> update) {
        Intrinsics.checkNotNullParameter(update, "update");
        DanmakuConfig danmakuConfig = this.mConfig;
        this.mConfig = update.invoke(danmakuConfig);
        if (this.isPrepared) {
            DanmakuContext danmakuContext = this.context;
            DanmakuEngine danmakuEngine = null;
            if (danmakuContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                danmakuContext = null;
            }
            danmakuContext.setConfig$feed_danmaku_sdk_release(this.mConfig);
            DanmakuEngine danmakuEngine2 = this.engine;
            if (danmakuEngine2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
            } else {
                danmakuEngine = danmakuEngine2;
            }
            danmakuEngine.updateConfig(danmakuConfig, this.mConfig);
            IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
            if (logger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("danmakuConfigChanged:\nold=");
                sb.append(danmakuConfig);
                sb.append("\n,new=");
                sb.append(this.mConfig);
                IDanmakuLog.DefaultImpls.v$default(logger, "danmaku_conf", StringBuilderCache.release(sb), null, 4, null);
            }
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public void playback(Function2<? super IDanmakuPlayback, ? super Continuation<? super Unit>, ? extends Object> block) {
        IDanmakuView iDanmakuView;
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.isPrepared) {
            DanmakuContext danmakuContext = this.context;
            if (danmakuContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                danmakuContext = null;
            }
            BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), null, null, new C2428501(block, this, null), 3, null);
            return;
        }
        if (this.prepareJob != null || (iDanmakuView = this.mDanmakuView) == null) {
            return;
        }
        this.prepareJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new C2428512(iDanmakuView, block, null), 3, null);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public <T extends IDanmakuItem> T findDanmakuByPosition(float f, float f2) {
        if (this.isPrepared) {
            DanmakuEngine danmakuEngine = this.engine;
            if (danmakuEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("engine");
                danmakuEngine = null;
            }
            T t2 = (T) danmakuEngine.findDanmaku(f, f2);
            if (t2 instanceof IDanmakuItem) {
                return t2;
            }
        }
        return null;
    }

    public static final void setDanmakuView$lambda$8(DanmakuPlayer danmakuPlayer, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (danmakuPlayer.isPrepared) {
            Looper looperMyLooper = Looper.myLooper();
            DanmakuContext danmakuContext = danmakuPlayer.context;
            DanmakuEngine danmakuEngine = null;
            if (danmakuContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                danmakuContext = null;
            }
            if (Intrinsics.areEqual(looperMyLooper, danmakuContext.getDriverLooper())) {
                DanmakuEngine danmakuEngine2 = danmakuPlayer.engine;
                if (danmakuEngine2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("engine");
                } else {
                    danmakuEngine = danmakuEngine2;
                }
                danmakuEngine.getRenderRoot().render(it);
            }
        }
    }

    public final void adjustViewSizeByDanmakus(int i, int i2) {
        View view;
        ViewGroup.LayoutParams layoutParams;
        final View view2;
        IDanmakuView iDanmakuView = this.mDanmakuView;
        if (iDanmakuView != null && (view = iDanmakuView.getView()) != null && (layoutParams = view.getLayoutParams()) != null) {
            if (layoutParams.width != i || layoutParams.height != i2) {
                layoutParams.width = i;
                layoutParams.height = i2;
                IDanmakuView iDanmakuView2 = this.mDanmakuView;
                if (iDanmakuView2 != null && (view2 = iDanmakuView2.getView()) != null) {
                    TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0XCl
                        @Override // java.lang.Runnable
                        public final void run() {
                            view2.requestLayout();
                        }
                    });
                }
            }
        }
    }

    public final void initDriverState(final IUpdateDriver iUpdateDriver, final DanmakuEngine danmakuEngine) {
        IUpdateDriver.DriverState driverState;
        this.updateDriver = iUpdateDriver;
        iUpdateDriver.addListener(this.timer);
        iUpdateDriver.addListener(new IUpdateDriver.Listener() { // from class: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer.initDriverState.1
            @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
            public void onIdle() {
                IUpdateDriver.Listener.DefaultImpls.onIdle(this);
                DanmakuPlayer.this._driverState.setValue(IUpdateDriver.DriverState.IDLE);
            }

            @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
            public void onResume() {
                IUpdateDriver.Listener.DefaultImpls.onResume(this);
                DanmakuPlayer.this._driverState.setValue(IUpdateDriver.DriverState.RUNNING);
            }

            @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
            public void onStart() {
                DanmakuPlayer danmakuPlayer = DanmakuPlayer.this;
                danmakuPlayer.lastUpdateFrameTimeNanos = 0L;
                danmakuPlayer._driverState.setValue(IUpdateDriver.DriverState.RUNNING);
            }

            @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
            public void onStop() {
                IUpdateDriver.Listener.DefaultImpls.onStop(this);
                DanmakuPlayer.this._driverState.setValue(IUpdateDriver.DriverState.STOP);
            }

            @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
            public void onUpdate(long j) {
                long j2 = DanmakuPlayer.this.lastUpdateFrameTimeNanos;
                if (j2 != 0) {
                    long jAbs = Math.abs(j - j2);
                    DanmakuPlayer danmakuPlayer = DanmakuPlayer.this;
                    if (jAbs < danmakuPlayer.upperIntervalNans) {
                        danmakuPlayer.requestNextRender(-1);
                        DanmakuPlayer.this.lastRenderFrameTimeNanos = j;
                        return;
                    }
                }
                DanmakuPlayer.this.lastUpdateFrameTimeNanos = j;
                danmakuEngine.onUpdate();
                DanmakuPlayer.this.lastRenderFrameTimeNanos = j;
            }
        });
        MutableStateFlow<IUpdateDriver.DriverState> mutableStateFlow = this._driverState;
        if (!iUpdateDriver.isOpen()) {
            driverState = IUpdateDriver.DriverState.STOP;
        } else if (iUpdateDriver.isIdle()) {
            driverState = IUpdateDriver.DriverState.IDLE;
        } else {
            driverState = IUpdateDriver.DriverState.RUNNING;
        }
        mutableStateFlow.setValue(driverState);
        DanmakuGlobalConfig.Companion companion = DanmakuGlobalConfig.Companion;
        if (companion.getInstance().getEnableEmptySceneReport()) {
            iUpdateDriver.addListener(new IUpdateDriver.Listener() { // from class: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer.initDriverState.2
                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onUpdate(long j) {
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onIdle() {
                    IUpdateDriver.Listener.DefaultImpls.onIdle(this);
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onStop() {
                    IUpdateDriver.Listener.DefaultImpls.onStop(this);
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onResume() {
                    IUpdateDriver.Listener.DefaultImpls.onResume(this);
                    onVsyncChange("driver_onResume");
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onStart() {
                    IUpdateDriver.Listener.DefaultImpls.onStart(this);
                    onVsyncChange("driver_onStart");
                }

                private final void onVsyncChange(String str) {
                    if (iUpdateDriver.isOpen() && !iUpdateDriver.isIdle()) {
                        ESTrackCenter.INSTANCE.onCompute(this.esHolderKey, str, EError.VSYNC);
                    }
                }
            });
        }
        if (companion.getInstance().isDebugMode()) {
            iUpdateDriver.addListener(new IUpdateDriver.Listener() { // from class: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer.initDriverState.3
                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onIdle() {
                    IUpdateDriver.Listener.DefaultImpls.onIdle(this);
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onResume() {
                    IUpdateDriver.Listener.DefaultImpls.onResume(this);
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onStart() {
                    IUpdateDriver.Listener.DefaultImpls.onStart(this);
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onStop() {
                    IUpdateDriver.Listener.DefaultImpls.onStop(this);
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onUpdate(long j) {
                    IDanmakuMonitor.EventListener eventListener$feed_danmaku_sdk_release = DanmakuPlayer.this.monitor.getEventListener$feed_danmaku_sdk_release();
                    if (eventListener$feed_danmaku_sdk_release != null) {
                        eventListener$feed_danmaku_sdk_release.onPlayTimeChange(DanmakuPlayer.this.timer.getDanmakuTime().getVideoTime());
                    }
                }
            });
        }
        if (companion.getInstance().getCollectFrameData()) {
            iUpdateDriver.addListener(new IUpdateDriver.Listener() { // from class: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer.initDriverState.4
                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onIdle() {
                    IUpdateDriver.Listener.DefaultImpls.onIdle(this);
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onResume() {
                    IUpdateDriver.Listener.DefaultImpls.onResume(this);
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onStart() {
                    IUpdateDriver.Listener.DefaultImpls.onStart(this);
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onStop() {
                    IUpdateDriver.Listener.DefaultImpls.onStop(this);
                }

                @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver.Listener
                public void onUpdate(long j) {
                    IDanmakuMonitor.EventListener eventListener$feed_danmaku_sdk_release = DanmakuPlayer.this.monitor.getEventListener$feed_danmaku_sdk_release();
                    if (eventListener$feed_danmaku_sdk_release != null) {
                        eventListener$feed_danmaku_sdk_release.onFrame(j);
                    }
                }
            });
        }
    }

    public final void initViewState(DanmakuContext danmakuContext, IDanmakuView iDanmakuView) {
        Job job = this.viewVisibleMonitorJob;
        DanmakuEngine danmakuEngine = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.viewVisibleMonitorJob = BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), null, null, new C2428491(iDanmakuView, this, null), 3, null);
        iDanmakuView.setDanmakuContext(danmakuContext);
        View view = iDanmakuView.getView();
        this.viewVisibleRect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        view.addOnLayoutChangeListener(this.viewLayoutChangedListener);
        DanmakuEngine danmakuEngine2 = this.engine;
        if (danmakuEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("engine");
        } else {
            danmakuEngine = danmakuEngine2;
        }
        danmakuEngine.getRetainer().setVisibleRect(this.viewVisibleRect);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer
    public <T extends IDanmakuFeature> void invoke(KClass<T> type, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(block, "block");
        DanmakuEngine danmakuEngine = null;
        if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(IDanmakuUserInteract.class))) {
            if (this.isPrepared) {
                DanmakuEngine danmakuEngine2 = this.engine;
                if (danmakuEngine2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("engine");
                } else {
                    danmakuEngine = danmakuEngine2;
                }
                block.invoke(danmakuEngine);
                return;
            }
            return;
        }
        IDanmakuFeature iDanmakuFeature = this.extendActions.get(type);
        if ((iDanmakuFeature instanceof IDanmakuFeature) && iDanmakuFeature != null) {
            block.invoke(iDanmakuFeature);
            if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(IDanmakuFilterRegister.class)) && this.isPrepared) {
                DanmakuEngine danmakuEngine3 = this.engine;
                if (danmakuEngine3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("engine");
                } else {
                    danmakuEngine = danmakuEngine3;
                }
                danmakuEngine.onFilterChanged();
            }
        }
    }

    public final Object prepare(IDanmakuView iDanmakuView, CoroutineContext coroutineContext, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(coroutineContext, new C2428522(iDanmakuView, coroutineContext, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$guideFeature$1, java.lang.Object] */
    public DanmakuPlayer(DanmakuConfig config, DanmakuMonitor monitor, ESHolderKey esHolderKey) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(esHolderKey, "esHolderKey");
        this.monitor = monitor;
        this.esHolderKey = esHolderKey;
        this.timer = new DefaultTimer();
        this.mConfig = config;
        this.mDataSource = IDanmakuDataSource.Companion.getEMPTY();
        FilterRegister filterRegister = new FilterRegister();
        this.filterRegister = filterRegister;
        this.exceptionHandler = new DanmakuPlayer$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);
        this.guideDanmakusGenerator = new DanmakuPlayer$guideDanmakusGenerator$1();
        ?? r4 = new IDanmakuGuideFeature() { // from class: com.bytedance.common.ultra.danmaku.core.DanmakuPlayer$guideFeature$1
            @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuGuideFeature
            public void bindGuideDanmakusGenerator(IDanmakuGuideFeature.Generator generator) {
                Intrinsics.checkNotNullParameter(generator, "generator");
                this.this$0.guideDanmakusGenerator.setCustomGuideGenerator(generator);
            }
        };
        this.guideFeature = r4;
        MaskRenderer maskRenderer = new MaskRenderer(new Function0() { // from class: X.0XCo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DanmakuPlayer.maskRenderer$lambda$2(this.a);
            }
        });
        this.maskRenderer = maskRenderer;
        this.viewVisibleRect = new Rect();
        this.viewLayoutChangedListener = new View.OnLayoutChangeListener() { // from class: X.0XCm
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                DanmakuPlayer.viewLayoutChangedListener$lambda$4(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
        this.seekThreshold = 500L;
        this.upperIntervalNans = DanmakuGlobalConfig.Companion.getInstance().getUpperIntervalMills() * 1000000;
        this._driverState = StateFlowKt.MutableStateFlow(IUpdateDriver.DriverState.STOP);
        this._playbackState = StateFlowKt.MutableStateFlow(IDanmakuPlayback.State.Init);
        DanmakuPlayer$mPlayback$1 danmakuPlayer$mPlayback$1 = new DanmakuPlayer$mPlayback$1(this);
        this.mPlayback = danmakuPlayer$mPlayback$1;
        this.extendActions = MapsKt__MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(IDanmakuPlayback.class), danmakuPlayer$mPlayback$1), TuplesKt.to(Reflection.getOrCreateKotlinClass(IDanmakuFilterRegister.class), filterRegister), TuplesKt.to(Reflection.getOrCreateKotlinClass(IDanmakuGuideFeature.class), r4), TuplesKt.to(Reflection.getOrCreateKotlinClass(IDanmakuMask.class), maskRenderer));
    }

    public static final void viewLayoutChangedListener$lambda$4(DanmakuPlayer danmakuPlayer, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("viewLayoutChangedListener:isActivated=");
            sb.append(view.isActivated());
            sb.append(",v=");
            sb.append(Reflection.getOrCreateKotlinClass(view.getClass()).getSimpleName());
            sb.append('@');
            sb.append(view.hashCode());
            IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_render", StringBuilderCache.release(sb), false, null, 12, null);
        }
        if (i != i5 || i3 != i7 || i2 != i6 || i4 != i8) {
            danmakuPlayer.viewVisibleRect.set(i, i2, i3, i4);
            if (danmakuPlayer.isPrepared) {
                DanmakuEngine danmakuEngine = danmakuPlayer.engine;
                DanmakuEngine danmakuEngine2 = null;
                if (danmakuEngine == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("engine");
                    danmakuEngine = null;
                }
                danmakuEngine.getRetainer().setVisibleRect(danmakuPlayer.viewVisibleRect);
                DanmakuEngine danmakuEngine3 = danmakuPlayer.engine;
                if (danmakuEngine3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("engine");
                } else {
                    danmakuEngine2 = danmakuEngine3;
                }
                danmakuEngine2.forceRender();
            }
        }
    }
}
