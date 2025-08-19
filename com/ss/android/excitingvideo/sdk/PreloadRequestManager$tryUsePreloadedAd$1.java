package com.ss.android.excitingvideo.sdk;

import X.AbstractC547850LTw;
import X.C547860LTx;
import X.C547870LTy;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1", f = "PreloadRequestManager.kt", i = {0}, l = {122}, m = "invokeSuspend", n = {"hasResponded"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class PreloadRequestManager$tryUsePreloadedAd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ExcitingAdParamsModel $paramsModel;
    public final /* synthetic */ ExcitingVideoListener $videoListener;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadRequestManager$tryUsePreloadedAd$1(ExcitingVideoListener excitingVideoListener, ExcitingAdParamsModel excitingAdParamsModel, Continuation<? super PreloadRequestManager$tryUsePreloadedAd$1> continuation) {
        super(2, continuation);
        this.$videoListener = excitingVideoListener;
        this.$paramsModel = excitingAdParamsModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreloadRequestManager$tryUsePreloadedAd$1(this.$videoListener, this.$paramsModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1", f = "PreloadRequestManager.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.BooleanRef $hasResponded;
        public final /* synthetic */ ExcitingAdParamsModel $paramsModel;
        public final /* synthetic */ ExcitingVideoListener $videoListener;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ExcitingAdParamsModel excitingAdParamsModel, Ref.BooleanRef booleanRef, ExcitingVideoListener excitingVideoListener, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$paramsModel = excitingAdParamsModel;
            this.$hasResponded = booleanRef;
            this.$videoListener = excitingVideoListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$paramsModel, this.$hasResponded, this.$videoListener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$2", f = "PreloadRequestManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<AbstractC547850LTw, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Ref.BooleanRef $hasResponded;
            public final /* synthetic */ ExcitingVideoListener $videoListener;
            public /* synthetic */ Object L$0;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Ref.BooleanRef booleanRef, ExcitingVideoListener excitingVideoListener, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$hasResponded = booleanRef;
                this.$videoListener = excitingVideoListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$hasResponded, this.$videoListener, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(AbstractC547850LTw abstractC547850LTw, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(abstractC547850LTw, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ExcitingVideoListener excitingVideoListener;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    AbstractC547850LTw abstractC547850LTw = (AbstractC547850LTw) this.L$0;
                    this.$hasResponded.element = true;
                    if (abstractC547850LTw instanceof C547870LTy) {
                        ExcitingVideoListener excitingVideoListener2 = this.$videoListener;
                        if (excitingVideoListener2 != null) {
                            excitingVideoListener2.onSuccess();
                        }
                    } else if ((abstractC547850LTw instanceof C547860LTx) && (excitingVideoListener = this.$videoListener) != null) {
                        C547860LTx c547860LTx = (C547860LTx) abstractC547850LTw;
                        excitingVideoListener.onError(c547860LTx.LIZIZ, c547860LTx.LIZJ);
                    }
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
                final MutableSharedFlow<AbstractC547850LTw> mutableSharedFlow = PreloadRequestManager.LIZLLL;
                final ExcitingAdParamsModel excitingAdParamsModel = this.$paramsModel;
                Flow<AbstractC547850LTw> flow = new Flow<AbstractC547850LTw>() { // from class: com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1

                    /* renamed from: com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    public static final class AnonymousClass2 implements FlowCollector<AbstractC547850LTw> {
                        public final /* synthetic */ FlowCollector a;
                        public final /* synthetic */ PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1 b;

                        @DebugMetadata(c = "com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1$2", f = "PreloadRequestManager.kt", i = {}, l = {134}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            public Object L$0;
                            public Object L$1;
                            public Object L$2;
                            public Object L$3;
                            public Object L$4;
                            public Object L$5;
                            public Object L$6;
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

                        public AnonymousClass2(FlowCollector flowCollector, PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1 preloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1) {
                            this.a = flowCollector;
                            this.b = preloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(X.AbstractC547850LTw r7, kotlin.coroutines.Continuation r8) {
                            /*
                                r6 = this;
                                boolean r0 = r8 instanceof com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L46
                                r5 = r8
                                com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1$2$1 r5 = (com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r5
                                int r2 = r5.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L46
                                int r2 = r2 - r1
                                r5.label = r2
                            L12:
                                java.lang.Object r1 = r5.result
                                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r5.label
                                r3 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r3) goto L4c
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r2 = r6.a
                                r0 = r7
                                X.0LTw r0 = (X.AbstractC547850LTw) r0
                                java.lang.String r1 = r0.LIZ
                                com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1 r0 = r6.b
                                com.ss.android.excitingvideo.model.ExcitingAdParamsModel r0 = r2
                                java.lang.String r0 = com.ss.android.excitingvideo.utils.extensions.ExtensionsKt.getCacheKey(r0)
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                if (r0 == 0) goto L54
                                r5.label = r3
                                java.lang.Object r0 = r2.emit(r7, r5)
                                if (r0 != r4) goto L22
                                return r4
                            L46:
                                com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1$2$1 r5 = new com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1$2$1
                                r5.<init>(r8)
                                goto L12
                            L4c:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            L54:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super AbstractC547850LTw> flowCollector, Continuation continuation) {
                        Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector, this), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }
                };
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$hasResponded, this.$videoListener, null);
                this.label = 1;
                if (FlowKt.collectLatest(flow, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        ExcitingVideoListener excitingVideoListener;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                booleanRef = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            booleanRef = new Ref.BooleanRef();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$paramsModel, booleanRef, this.$videoListener, null);
            this.L$0 = booleanRef;
            this.label = 1;
            if (TimeoutKt.withTimeoutOrNull(ImSdkSlowDbOpCostLimitSettings.DEFAULT, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!booleanRef.element && (excitingVideoListener = this.$videoListener) != null) {
            excitingVideoListener.onError(-2, "wait preload request timeout");
        }
        return Unit.INSTANCE;
    }
}
