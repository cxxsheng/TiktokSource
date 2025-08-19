package com.ss.android.ugc.aweme.lvideo.videotask.up;

import X.C1101670efK;
import X.C832370WeG;
import X.C832380WeH;
import X.C832450WeO;
import X.C939980aSX;
import X.InterfaceC1101630efG;
import X.InterfaceC1102140eg5;
import X.InterfaceC1102410egW;
import X.InterfaceC1977607i7;
import X.InterfaceC784100Uib;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lvideo.ab.VideoTaskFlowerAB;
import com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes19.dex */
public final class VideoTaskFloatWindowImpl implements InterfaceC1102140eg5 {
    public final /* synthetic */ C832380WeH $$delegate_0 = C832370WeG.LIZ("task_win");
    public CoroutineScope bindScope;
    public LVTVideoTaskDelegate mVideoTaskDelegate;
    public InterfaceC1102410egW task;

    public InterfaceC1101630efG getLogger() {
        return this.$$delegate_0.LIZ;
    }

    @Override // X.InterfaceC1102140eg5
    public void unbind() {
        Lazy lazy = VideoTaskFlowerAB.LIZ;
        getLogger().log("unbind", null);
        CoroutineScope coroutineScope = this.bindScope;
        if (coroutineScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindScope");
            coroutineScope = null;
        }
        CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0efM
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
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1", f = "VideoTaskFloatWindowImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Boolean, Unit> $onRuleChange;
        public final /* synthetic */ InterfaceC1102410egW $task;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(InterfaceC1102410egW interfaceC1102410egW, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$task = interfaceC1102410egW;
            this.$onRuleChange = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoTaskFloatWindowImpl.this.new AnonymousClass1(this.$task, this.$onRuleChange, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$4", f = "VideoTaskFloatWindowImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$4, reason: invalid class name */
        public static final class AnonymousClass4 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            public final /* synthetic */ InterfaceC1102410egW $task;
            public int label;
            public final /* synthetic */ VideoTaskFloatWindowImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(VideoTaskFloatWindowImpl videoTaskFloatWindowImpl, InterfaceC1102410egW interfaceC1102410egW, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = videoTaskFloatWindowImpl;
                this.$task = interfaceC1102410egW;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, this.$task, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Map<String, String> map;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    LVTVideoTaskDelegate lVTVideoTaskDelegate = this.this$0.mVideoTaskDelegate;
                    if (lVTVideoTaskDelegate != null && (map = lVTVideoTaskDelegate.d) != null) {
                        InterfaceC1102410egW interfaceC1102410egW = this.$task;
                        String strLJI = interfaceC1102410egW.LJII().LJI();
                        String str = "";
                        if (strLJI == null) {
                            strLJI = "";
                        }
                        String strLIZLLL = interfaceC1102410egW.LJII().LIZLLL();
                        if (strLIZLLL != null) {
                            str = strLIZLLL;
                        }
                        C939980aSX.LIZIZ(str, strLJI, map);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$1", f = "VideoTaskFloatWindowImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03021 extends SuspendLambda implements Function2<Pair<? extends Activity, ? extends Boolean>, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function1<Boolean, Unit> $onRuleChange;
            public final /* synthetic */ InterfaceC1102410egW $task;
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ VideoTaskFloatWindowImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C03021(VideoTaskFloatWindowImpl videoTaskFloatWindowImpl, InterfaceC1102410egW interfaceC1102410egW, Function1<? super Boolean, Unit> function1, Continuation<? super C03021> continuation) {
                super(2, continuation);
                this.this$0 = videoTaskFloatWindowImpl;
                this.$task = interfaceC1102410egW;
                this.$onRuleChange = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03021 c03021 = new C03021(this.this$0, this.$task, this.$onRuleChange, continuation);
                c03021.L$0 = obj;
                return c03021;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Activity, ? extends Boolean> pair, Continuation<? super Unit> continuation) {
                return invoke2((Pair<? extends Activity, Boolean>) pair, continuation);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Pair<? extends Activity, Boolean> pair, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.L$0;
                    Object first = pair.getFirst();
                    boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
                    InterfaceC1101630efG logger = this.this$0.getLogger();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ac=");
                    sb.append(first);
                    sb.append(", onRuleChange(");
                    sb.append(zBooleanValue);
                    sb.append("), fromCache=");
                    sb.append(this.$task.LIZJ());
                    sb.append(", start=");
                    sb.append(this.$task.getStartTime());
                    logger.log(StringBuilderCache.release(sb), null);
                    this.$onRuleChange.invoke(Boxing.boxBoolean(!zBooleanValue));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Type inference failed for: r1v4, types: [com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableSharedFlow mutableSharedFlow;
            final Flow flowOnEach;
            Flow flowOnEach2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoTaskFloatWindowImpl.this.mVideoTaskDelegate = C1101670efK.LIZIZ.LIZ();
                InterfaceC1101630efG logger = VideoTaskFloatWindowImpl.this.getLogger();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindRule, fromCache=");
                sb.append(this.$task.LIZJ());
                sb.append(", start=");
                sb.append(this.$task.getStartTime());
                sb.append(", delegate=");
                sb.append(VideoTaskFloatWindowImpl.this.mVideoTaskDelegate);
                CoroutineScope coroutineScope = null;
                logger.log(StringBuilderCache.release(sb), null);
                VideoTaskFloatWindowImpl videoTaskFloatWindowImpl = VideoTaskFloatWindowImpl.this;
                LVTVideoTaskDelegate lVTVideoTaskDelegate = videoTaskFloatWindowImpl.mVideoTaskDelegate;
                if (lVTVideoTaskDelegate != null && (mutableSharedFlow = lVTVideoTaskDelegate.h) != null && (flowOnEach = FlowKt.onEach(mutableSharedFlow, new C03021(videoTaskFloatWindowImpl, this.$task, this.$onRuleChange, null))) != null) {
                    final ?? r1 = new Flow<Pair<? extends Activity, ? extends Boolean>>() { // from class: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1
                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object collect(FlowCollector<? super Pair<? extends Activity, ? extends Boolean>> flowCollector, Continuation continuation) {
                            Object objCollect = flowOnEach.collect(new AnonymousClass2(flowCollector), continuation);
                            if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objCollect;
                            }
                            return Unit.INSTANCE;
                        }

                        /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector a;

                            @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1$2", f = "VideoTaskFloatWindowImpl.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                            /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                public Object L$0;
                                public Object L$1;
                                public int label;
                                public /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector) {
                                this.a = flowCollector;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                                /*
                                    r5 = this;
                                    boolean r0 = r7 instanceof com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L42
                                    r4 = r7
                                    com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1$2$1 r4 = (com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r4
                                    int r2 = r4.label
                                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r0 = r2 & r1
                                    if (r0 == 0) goto L42
                                    int r2 = r2 - r1
                                    r4.label = r2
                                L12:
                                    java.lang.Object r1 = r4.result
                                    java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                    int r0 = r4.label
                                    r2 = 1
                                    if (r0 == 0) goto L25
                                    if (r0 != r2) goto L48
                                    kotlin.ResultKt.throwOnFailure(r1)
                                L22:
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                L25:
                                    kotlin.ResultKt.throwOnFailure(r1)
                                    kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                                    r0 = r6
                                    kotlin.Pair r0 = (kotlin.Pair) r0
                                    java.lang.Object r0 = r0.getSecond()
                                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                                    boolean r0 = r0.booleanValue()
                                    if (r0 == 0) goto L22
                                    r4.label = r2
                                    java.lang.Object r0 = r1.emit(r6, r4)
                                    if (r0 != r3) goto L22
                                    return r3
                                L42:
                                    com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1$2$1 r4 = new com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1$2$1
                                    r4.<init>(r7)
                                    goto L12
                                L48:
                                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                    r1.<init>(r0)
                                    throw r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }
                    };
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(new Flow<String>() { // from class: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$map$1
                        @Override // kotlinx.coroutines.flow.Flow
                        public final Object collect(FlowCollector<? super String> flowCollector, Continuation continuation) {
                            Object objCollect = r1.collect(new AnonymousClass2(flowCollector), continuation);
                            if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objCollect;
                            }
                            return Unit.INSTANCE;
                        }

                        /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            public final /* synthetic */ FlowCollector a;

                            @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$map$1$2", f = "VideoTaskFloatWindowImpl.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                            /* renamed from: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                public Object L$0;
                                public int label;
                                public /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector) {
                                this.a = flowCollector;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                                /*
                                    r5 = this;
                                    boolean r0 = r7 instanceof com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L41
                                    r4 = r7
                                    com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                                    int r2 = r4.label
                                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r0 = r2 & r1
                                    if (r0 == 0) goto L41
                                    int r2 = r2 - r1
                                    r4.label = r2
                                L12:
                                    java.lang.Object r1 = r4.result
                                    java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                    int r0 = r4.label
                                    r2 = 1
                                    if (r0 == 0) goto L25
                                    if (r0 != r2) goto L47
                                    kotlin.ResultKt.throwOnFailure(r1)
                                L22:
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                L25:
                                    kotlin.ResultKt.throwOnFailure(r1)
                                    kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                                    kotlin.Pair r6 = (kotlin.Pair) r6
                                    java.lang.Object r0 = r6.getFirst()
                                    java.lang.Class r0 = r0.getClass()
                                    java.lang.String r0 = r0.getCanonicalName()
                                    r4.label = r2
                                    java.lang.Object r0 = r1.emit(r0, r4)
                                    if (r0 != r3) goto L22
                                    return r3
                                L41:
                                    com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$map$1$2$1
                                    r4.<init>(r7)
                                    goto L12
                                L47:
                                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                    r1.<init>(r0)
                                    throw r1
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.videotask.up.VideoTaskFloatWindowImpl$bindRule$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }
                    });
                    if (flowDistinctUntilChanged != null && (flowOnEach2 = FlowKt.onEach(flowDistinctUntilChanged, new AnonymousClass4(VideoTaskFloatWindowImpl.this, this.$task, null))) != null) {
                        CoroutineScope coroutineScope2 = VideoTaskFloatWindowImpl.this.bindScope;
                        if (coroutineScope2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bindScope");
                        } else {
                            coroutineScope = coroutineScope2;
                        }
                        FlowKt.launchIn(flowOnEach2, coroutineScope);
                    }
                }
                ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                final InterfaceC1102410egW interfaceC1102410egW = this.$task;
                final VideoTaskFloatWindowImpl videoTaskFloatWindowImpl2 = VideoTaskFloatWindowImpl.this;
                iTaskServiceLJJII.LJIIJJI(interfaceC1102410egW, new InterfaceC784100Uib() { // from class: X.0efI
                    @Override // X.InterfaceC784100Uib
                    public final void LIZ(ITask.State originState, ITask.State destState) {
                        Map<String, String> map;
                        Intrinsics.checkNotNullParameter(originState, "originState");
                        Intrinsics.checkNotNullParameter(destState, "destState");
                        if (C1101660efJ.LIZ[destState.ordinal()] == 1) {
                            videoTaskFloatWindowImpl2.getLogger().log("task finish", null);
                            LVTVideoTaskDelegate lVTVideoTaskDelegate2 = videoTaskFloatWindowImpl2.mVideoTaskDelegate;
                            if (lVTVideoTaskDelegate2 != null && (map = lVTVideoTaskDelegate2.d) != null) {
                                InterfaceC1102410egW interfaceC1102410egW2 = interfaceC1102410egW;
                                String strLJI = interfaceC1102410egW2.LJII().LJI();
                                String str = "";
                                if (strLJI == null) {
                                    strLJI = "";
                                }
                                String strLIZLLL = interfaceC1102410egW2.LJII().LIZLLL();
                                if (strLIZLLL != null) {
                                    str = strLIZLLL;
                                }
                                C939980aSX.LIZ(str, strLJI, map);
                            }
                        }
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, io.reactivex.disposables.Disposable] */
    @Override // X.InterfaceC1102140eg5
    public boolean onFinishClick(String str) {
        Lazy lazy = VideoTaskFlowerAB.LIZ;
        if (str == null) {
            return false;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (!(topActivity instanceof InterfaceC1977607i7)) {
            return false;
        }
        getLogger().log("current activity is landscape activity, finish it", null);
        if (!topActivity.isFinishing()) {
            topActivity.finish();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AppMonitor.INSTANCE.getActivityResumedOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS107S1200000_25(this, (VideoTaskFloatWindowImpl) str, (String) objectRef, (Ref.ObjectRef<Disposable>) 4), 90), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(438), 90));
        return true;
    }

    @Override // X.InterfaceC1102140eg5
    public void bindRule(InterfaceC1102410egW task, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        Lazy lazy = VideoTaskFlowerAB.LIZ;
        InterfaceC1101630efG logger = getLogger();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindRule, thread=");
        sb.append(ThreadMethodProxy.currentThread());
        logger.log(StringBuilderCache.release(sb), null);
        this.task = task;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(C832450WeO.LIZ));
        this.bindScope = CoroutineScope;
        if (CoroutineScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindScope");
            CoroutineScope = null;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(task, onRuleChange, null), 3, null);
    }
}
