package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0X8Y;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$1$1$1;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$3$1$1;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$4$1$1;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1", f = "DanmakuConfig2Config.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DanmakuConfig2Config$bind$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DanmakuConfig $config;
    public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
    public final /* synthetic */ CoroutineDispatcher $defaultDispatcherOnce;
    public final /* synthetic */ int $displayWidth;
    public final /* synthetic */ Flow<Float> $lineHeightFlow;
    public final /* synthetic */ Flow<Float> $maxHeightFlow;
    public final /* synthetic */ C0X8Y $receiver;
    public final /* synthetic */ Flow<Float> $specialLineHeightFlow;
    public final /* synthetic */ MutableStateFlow<Float> $textSizeFlow;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuConfig2Config$bind$1(C0X8Y c0x8y, CoroutineDispatcher coroutineDispatcher, IDanmakuPlayer iDanmakuPlayer, MutableStateFlow<Float> mutableStateFlow, Flow<Float> flow, Flow<Float> flow2, Flow<Float> flow3, DanmakuConfig danmakuConfig, int i, Continuation<? super DanmakuConfig2Config$bind$1> continuation) {
        super(2, continuation);
        this.$receiver = c0x8y;
        this.$defaultDispatcherOnce = coroutineDispatcher;
        this.$danmakuPlayer = iDanmakuPlayer;
        this.$textSizeFlow = mutableStateFlow;
        this.$lineHeightFlow = flow;
        this.$specialLineHeightFlow = flow2;
        this.$maxHeightFlow = flow3;
        this.$config = danmakuConfig;
        this.$displayWidth = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DanmakuConfig2Config$bind$1 danmakuConfig2Config$bind$1 = new DanmakuConfig2Config$bind$1(this.$receiver, this.$defaultDispatcherOnce, this.$danmakuPlayer, this.$textSizeFlow, this.$lineHeightFlow, this.$specialLineHeightFlow, this.$maxHeightFlow, this.$config, this.$displayWidth, continuation);
        danmakuConfig2Config$bind$1.L$0 = obj;
        return danmakuConfig2Config$bind$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$2", f = "DanmakuConfig2Config.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
        public final /* synthetic */ CoroutineDispatcher $defaultDispatcherOnce;
        public final /* synthetic */ Flow<Float> $lineHeightFlow;
        public final /* synthetic */ Flow<Float> $maxHeightFlow;
        public final /* synthetic */ Flow<Float> $specialLineHeightFlow;
        public final /* synthetic */ MutableStateFlow<Float> $textSizeFlow;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MutableStateFlow<Float> mutableStateFlow, Flow<Float> flow, Flow<Float> flow2, Flow<Float> flow3, CoroutineDispatcher coroutineDispatcher, IDanmakuPlayer iDanmakuPlayer, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$textSizeFlow = mutableStateFlow;
            this.$lineHeightFlow = flow;
            this.$specialLineHeightFlow = flow2;
            this.$maxHeightFlow = flow3;
            this.$defaultDispatcherOnce = coroutineDispatcher;
            this.$danmakuPlayer = iDanmakuPlayer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$textSizeFlow, this.$lineHeightFlow, this.$specialLineHeightFlow, this.$maxHeightFlow, this.$defaultDispatcherOnce, this.$danmakuPlayer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$2$1", f = "DanmakuConfig2Config.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function5<Float, Float, Float, Float, Continuation<? super Unit>, Object> {
            public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
            public final /* synthetic */ CoroutineDispatcher $defaultDispatcherOnce;
            public /* synthetic */ float F$0;
            public /* synthetic */ float F$1;
            public /* synthetic */ float F$2;
            public /* synthetic */ float F$3;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CoroutineDispatcher coroutineDispatcher, IDanmakuPlayer iDanmakuPlayer, Continuation<? super AnonymousClass1> continuation) {
                super(5, continuation);
                this.$defaultDispatcherOnce = coroutineDispatcher;
                this.$danmakuPlayer = iDanmakuPlayer;
            }

            public final Object invoke(float f, float f2, float f3, float f4, Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$defaultDispatcherOnce, this.$danmakuPlayer, continuation);
                anonymousClass1.F$0 = f;
                anonymousClass1.F$1 = f2;
                anonymousClass1.F$2 = f3;
                anonymousClass1.F$3 = f4;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Object invoke(Float f, Float f2, Float f3, Float f4, Continuation<? super Unit> continuation) {
                return invoke(f.floatValue(), f2.floatValue(), f3.floatValue(), f4.floatValue(), continuation);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$2$1$1", f = "DanmakuConfig2Config.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$2$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C02471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
                public final /* synthetic */ float $lineHeight;
                public final /* synthetic */ float $maxHeight;
                public final /* synthetic */ float $specialLineHeight;
                public final /* synthetic */ float $textSize;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02471(IDanmakuPlayer iDanmakuPlayer, float f, float f2, float f3, float f4, Continuation<? super C02471> continuation) {
                    super(2, continuation);
                    this.$danmakuPlayer = iDanmakuPlayer;
                    this.$textSize = f;
                    this.$lineHeight = f2;
                    this.$maxHeight = f3;
                    this.$specialLineHeight = f4;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C02471(this.$danmakuPlayer, this.$textSize, this.$lineHeight, this.$maxHeight, this.$specialLineHeight, continuation);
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
                        IDanmakuPlayer iDanmakuPlayer = this.$danmakuPlayer;
                        final float f = this.$textSize;
                        final float f2 = this.$lineHeight;
                        final float f3 = this.$maxHeight;
                        final float f4 = this.$specialLineHeight;
                        iDanmakuPlayer.modifyConfig(new Function1<com.bytedance.common.ultra.danmaku.DanmakuConfig, com.bytedance.common.ultra.danmaku.DanmakuConfig>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config.bind.1.2.1.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ com.bytedance.common.ultra.danmaku.DanmakuConfig invoke(com.bytedance.common.ultra.danmaku.DanmakuConfig danmakuConfig) {
                                boolean z;
                                com.bytedance.common.ultra.danmaku.DanmakuConfig old = danmakuConfig;
                                Intrinsics.checkNotNullParameter(old, "old");
                                float f5 = f;
                                float f6 = f2;
                                float f7 = f3;
                                float f8 = f4;
                                float f9 = f7 + f8;
                                if (f8 > 0.0f) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                return old.copy(old.alpha, old.textColor, f5, old.textStrokeColor, old.textStrokeWidth, old.textLetterSpacing, old.borderWidth, old.borderColor, old.backgroundColor, old.itemMarginStart, f6, f9, z, old.itemMarginTop, old.itemMarginEnd, old.itemMarginBottom, old.scrollDuration, old.itemPaddingStart, old.itemPaddingTop, old.itemPaddingEnd, old.itemPaddingBottom, old.itemRadius, old.supportSeamless);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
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
                    float f = this.F$0;
                    float f2 = this.F$1;
                    float f3 = this.F$2;
                    float f4 = this.F$3;
                    CoroutineDispatcher coroutineDispatcher = this.$defaultDispatcherOnce;
                    C02471 c02471 = new C02471(this.$danmakuPlayer, f, f2, f4, f3, null);
                    this.label = 1;
                    if (BuildersKt.withContext(coroutineDispatcher, c02471, this) == coroutine_suspended) {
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Flow flowCombine = FlowKt.combine(this.$textSizeFlow, this.$lineHeightFlow, this.$specialLineHeightFlow, this.$maxHeightFlow, new AnonymousClass1(this.$defaultDispatcherOnce, this.$danmakuPlayer, null));
                this.label = 1;
                if (FlowKt.collect(flowCombine, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$1", f = "DanmakuConfig2Config.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
        public final /* synthetic */ CoroutineDispatcher $defaultDispatcherOnce;
        public final /* synthetic */ C0X8Y $receiver;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0X8Y c0x8y, CoroutineDispatcher coroutineDispatcher, IDanmakuPlayer iDanmakuPlayer, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$receiver = c0x8y;
            this.$defaultDispatcherOnce = coroutineDispatcher;
            this.$danmakuPlayer = iDanmakuPlayer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$receiver, this.$defaultDispatcherOnce, this.$danmakuPlayer, continuation);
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
                MutableStateFlow<Integer> mutableStateFlow = this.$receiver.LIZIZ;
                final CoroutineDispatcher coroutineDispatcher = this.$defaultDispatcherOnce;
                final IDanmakuPlayer iDanmakuPlayer = this.$danmakuPlayer;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: X.0Ef9
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, new DanmakuConfig2Config$bind$1$1$1$1(iDanmakuPlayer, ((Number) obj2).intValue(), null), continuation);
                        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return Unit.INSTANCE;
                        }
                        return objWithContext;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$3", f = "DanmakuConfig2Config.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ DanmakuConfig $config;
        public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
        public final /* synthetic */ CoroutineDispatcher $defaultDispatcherOnce;
        public final /* synthetic */ int $displayWidth;
        public final /* synthetic */ C0X8Y $receiver;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(C0X8Y c0x8y, CoroutineDispatcher coroutineDispatcher, IDanmakuPlayer iDanmakuPlayer, DanmakuConfig danmakuConfig, int i, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$receiver = c0x8y;
            this.$defaultDispatcherOnce = coroutineDispatcher;
            this.$danmakuPlayer = iDanmakuPlayer;
            this.$config = danmakuConfig;
            this.$displayWidth = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$receiver, this.$defaultDispatcherOnce, this.$danmakuPlayer, this.$config, this.$displayWidth, continuation);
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
                MutableStateFlow<Long> mutableStateFlow = this.$receiver.LJI;
                final CoroutineDispatcher coroutineDispatcher = this.$defaultDispatcherOnce;
                final IDanmakuPlayer iDanmakuPlayer = this.$danmakuPlayer;
                final DanmakuConfig danmakuConfig = this.$config;
                final int i2 = this.$displayWidth;
                FlowCollector<? super Long> flowCollector = new FlowCollector() { // from class: X.0EfA
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, new DanmakuConfig2Config$bind$1$3$1$1(iDanmakuPlayer, danmakuConfig, i2, ((Number) obj2).longValue(), null), continuation);
                        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return Unit.INSTANCE;
                        }
                        return objWithContext;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$4", f = "DanmakuConfig2Config.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuConfig2Config$bind$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IDanmakuPlayer $danmakuPlayer;
        public final /* synthetic */ CoroutineDispatcher $defaultDispatcherOnce;
        public final /* synthetic */ C0X8Y $receiver;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(C0X8Y c0x8y, CoroutineDispatcher coroutineDispatcher, IDanmakuPlayer iDanmakuPlayer, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$receiver = c0x8y;
            this.$defaultDispatcherOnce = coroutineDispatcher;
            this.$danmakuPlayer = iDanmakuPlayer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$receiver, this.$defaultDispatcherOnce, this.$danmakuPlayer, continuation);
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
                final C0X8Y c0x8y = this.$receiver;
                MutableStateFlow<Integer> mutableStateFlow = c0x8y.LJIIIIZZ;
                final CoroutineDispatcher coroutineDispatcher = this.$defaultDispatcherOnce;
                final IDanmakuPlayer iDanmakuPlayer = this.$danmakuPlayer;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: X.0EfB
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        ((Number) obj2).intValue();
                        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, new DanmakuConfig2Config$bind$1$4$1$1(iDanmakuPlayer, c0x8y, null), continuation);
                        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return Unit.INSTANCE;
                        }
                        return objWithContext;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$receiver, this.$defaultDispatcherOnce, this.$danmakuPlayer, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$textSizeFlow, this.$lineHeightFlow, this.$specialLineHeightFlow, this.$maxHeightFlow, this.$defaultDispatcherOnce, this.$danmakuPlayer, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$receiver, this.$defaultDispatcherOnce, this.$danmakuPlayer, this.$config, this.$displayWidth, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.$receiver, this.$defaultDispatcherOnce, this.$danmakuPlayer, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
