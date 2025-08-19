package com.ss.android.ugc.aweme.social.familiarrecommend;

import X.C374020Eej;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment;
import com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel;
import com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendUtils;
import com.ss.android.ugc.aweme.social.familiarrecommend.exp.ProfileRecommendTipSettings;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment$registerObserve$1", f = "FamiliarRecommendTabFragment.kt", i = {}, l = {462}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FamiliarRecommendTabFragment$registerObserve$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FamiliarRecommendTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarRecommendTabFragment$registerObserve$1(FamiliarRecommendTabFragment familiarRecommendTabFragment, Continuation<? super FamiliarRecommendTabFragment$registerObserve$1> continuation) {
        super(2, continuation);
        this.this$0 = familiarRecommendTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamiliarRecommendTabFragment$registerObserve$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment$registerObserve$1$1", f = "FamiliarRecommendTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment$registerObserve$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ FamiliarRecommendTabFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FamiliarRecommendTabFragment familiarRecommendTabFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = familiarRecommendTabFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment$registerObserve$1$1$1", f = "FamiliarRecommendTabFragment.kt", i = {}, l = {464}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment$registerObserve$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ FamiliarRecommendTabFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03791(FamiliarRecommendTabFragment familiarRecommendTabFragment, Continuation<? super C03791> continuation) {
                super(2, continuation);
                this.this$0 = familiarRecommendTabFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03791(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                SharedFlow<List<Aweme>> sharedFlow;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV = this.this$0.MV();
                    if (familiarRecommendTabViewModelMV != null && (sharedFlow = familiarRecommendTabViewModelMV.f) != null) {
                        final FamiliarRecommendTabFragment familiarRecommendTabFragment = this.this$0;
                        FlowCollector<? super List<Aweme>> flowCollector = new FlowCollector() { // from class: X.10wR
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                Boolean boolValueOf;
                                List<Aweme> listEmptyList;
                                List list = (List) obj2;
                                FamiliarRecommendTabFragment familiarRecommendTabFragment2 = familiarRecommendTabFragment;
                                familiarRecommendTabFragment2.getClass();
                                Lazy lazy = FamiliarRecommendUtils.LIZ;
                                familiarRecommendTabFragment2.KV().resetLoadMoreState();
                                Boolean boolValueOf2 = null;
                                if (!list.isEmpty()) {
                                    ((DmtStatusView) familiarRecommendTabFragment2._$_findCachedViewById(R.id.uje)).reset(true);
                                    C10KP c10kpKV = familiarRecommendTabFragment2.KV();
                                    FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV2 = familiarRecommendTabFragment2.MV();
                                    if (familiarRecommendTabViewModelMV2 == null || (listEmptyList = familiarRecommendTabViewModelMV2.i) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    c10kpKV.setData(listEmptyList);
                                    C19450110wS c19450110wS = (C19450110wS) familiarRecommendTabFragment2.y.getValue();
                                    if (c19450110wS.LIZ()) {
                                        if (!C2253641D2p.LIZIZ.LJJLIIIJL() && !c19450110wS.LIZJ()) {
                                            int iLIZIZ = c19450110wS.LIZIZ();
                                            ProfileRecommendTipSettings.LIZ.getClass();
                                            Lazy lazy2 = ProfileRecommendTipSettings.LIZJ;
                                            if (iLIZIZ < ((C19450410wV) lazy2.getValue()).LIZIZ() || c19450110wS.LIZJ()) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("\n                tryShowTipByDefault=>\n                defaultShowTipCount: ");
                                                sb.append(c19450110wS.LIZIZ());
                                                sb.append("  maxCount: ");
                                                sb.append(((C19450410wV) lazy2.getValue()).LIZIZ());
                                                sb.append("\n                localTipShowing: ");
                                                sb.append(c19450110wS.LJ);
                                                sb.append("\n            ");
                                                C10KQ.LIZ(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
                                                if (!c19450110wS.LIZJ()) {
                                                    c19450110wS.LIZJ.LIZIZ(c19450110wS, C19450110wS.LJFF[0], c19450110wS.LIZIZ() + 1);
                                                }
                                                c19450110wS.LIZLLL();
                                            }
                                        } else {
                                            C10KQ.LIZ("tryShowTipByDefault=> Fans Can See");
                                            c19450110wS.LIZLLL();
                                        }
                                    }
                                } else {
                                    FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV3 = familiarRecommendTabFragment2.MV();
                                    if (familiarRecommendTabViewModelMV3 != null) {
                                        boolValueOf = Boolean.valueOf(familiarRecommendTabViewModelMV3.c);
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (C098S.LIZ(boolValueOf)) {
                                        familiarRecommendTabFragment2.OV();
                                    }
                                }
                                if (list.isEmpty()) {
                                    FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV4 = familiarRecommendTabFragment2.MV();
                                    if (familiarRecommendTabViewModelMV4 != null) {
                                        boolValueOf2 = Boolean.valueOf(familiarRecommendTabViewModelMV4.c);
                                    }
                                    if (C098S.LIZIZ(boolValueOf2)) {
                                        FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV5 = familiarRecommendTabFragment2.MV();
                                        if (familiarRecommendTabViewModelMV5 != null) {
                                            familiarRecommendTabViewModelMV5.loadMore();
                                        }
                                        familiarRecommendTabFragment2.KV().showLoadMoreLoading();
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return Unit.INSTANCE;
                    }
                }
                throw new KotlinNothingValueException();
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment$registerObserve$1$1$2", f = "FamiliarRecommendTabFragment.kt", i = {}, l = {469}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment$registerObserve$1$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ FamiliarRecommendTabFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(FamiliarRecommendTabFragment familiarRecommendTabFragment, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = familiarRecommendTabFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                SharedFlow<List<Aweme>> sharedFlow;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV = this.this$0.MV();
                    if (familiarRecommendTabViewModelMV != null && (sharedFlow = familiarRecommendTabViewModelMV.h) != null) {
                        final FamiliarRecommendTabFragment familiarRecommendTabFragment = this.this$0;
                        FlowCollector<? super List<Aweme>> flowCollector = new FlowCollector() { // from class: X.0EtK
                            /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                                /*
                                    r5 = this;
                                    java.util.List r6 = (java.util.List) r6
                                    com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment r1 = r1
                                    r1.getClass()
                                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendUtils.LIZ
                                    X.10KP r0 = r1.KV()
                                    r0.resetLoadMoreState()
                                    boolean r0 = r6.isEmpty()
                                    r2 = 1
                                    r0 = r0 ^ 1
                                    r3 = 2131396311(0x7f0a86d7, float:1.841336E38)
                                    if (r0 == 0) goto L36
                                    com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = r1.MV()
                                    if (r0 == 0) goto L36
                                    X.10KP r4 = r1.KV()
                                    java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.i
                                    r4.LLLLZI(r0)
                                    android.view.View r0 = r1._$_findCachedViewById(r3)
                                    com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = (com.bytedance.ies.dmt.ui.widget.DmtStatusView) r0
                                    if (r0 == 0) goto L36
                                    r0.reset(r2)
                                L36:
                                    boolean r0 = r6.isEmpty()
                                    r4 = 0
                                    if (r0 == 0) goto L7e
                                    com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = r1.MV()
                                    if (r0 == 0) goto L7c
                                    X.0EZz r0 = r0.al1()
                                    boolean r0 = r0.LIZIZ
                                    r0 = r0 ^ 1
                                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                                L4f:
                                    boolean r0 = X.C098S.LIZIZ(r0)
                                    if (r0 == 0) goto L7e
                                    com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = r1.MV()
                                    if (r0 == 0) goto L7a
                                    boolean r0 = r0.c
                                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                                L61:
                                    boolean r0 = X.C098S.LIZIZ(r0)
                                    if (r0 == 0) goto L7e
                                    com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = r1.MV()
                                    if (r0 == 0) goto L70
                                    r0.loadMore()
                                L70:
                                    X.10KP r0 = r1.KV()
                                    r0.showLoadMoreLoading()
                                L77:
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                L7a:
                                    r0 = r4
                                    goto L61
                                L7c:
                                    r0 = r4
                                    goto L4f
                                L7e:
                                    com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = r1.MV()
                                    if (r0 == 0) goto L8a
                                    boolean r0 = r0.c
                                    java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
                                L8a:
                                    boolean r0 = X.C098S.LIZ(r4)
                                    if (r0 == 0) goto L77
                                    com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabViewModel r0 = r1.MV()
                                    if (r0 == 0) goto Lb6
                                    java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.i
                                    if (r0 == 0) goto Lb6
                                    boolean r0 = r0.isEmpty()
                                    if (r0 != 0) goto Lb6
                                    r0 = 0
                                La1:
                                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                                    boolean r0 = X.C098S.LIZIZ(r0)
                                    if (r0 == 0) goto Lb8
                                    X.10KP r0 = r1.KV()
                                    r0.resetLoadMoreState()
                                    r1.OV()
                                    goto L77
                                Lb6:
                                    r0 = 1
                                    goto La1
                                Lb8:
                                    X.10KP r0 = r1.KV()
                                    r0.LLLLLLLLLL()
                                    android.view.View r0 = r1._$_findCachedViewById(r3)
                                    com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = (com.bytedance.ies.dmt.ui.widget.DmtStatusView) r0
                                    r0.reset(r2)
                                    goto L77
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C383070EtK.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        };
                        this.label = 1;
                        if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return Unit.INSTANCE;
                    }
                }
                throw new KotlinNothingValueException();
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment$registerObserve$1$1$3", f = "FamiliarRecommendTabFragment.kt", i = {}, l = {474}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendTabFragment$registerObserve$1$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ FamiliarRecommendTabFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(FamiliarRecommendTabFragment familiarRecommendTabFragment, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = familiarRecommendTabFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                SharedFlow<C374020Eej> sharedFlow;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    FamiliarRecommendTabViewModel familiarRecommendTabViewModelMV = this.this$0.MV();
                    if (familiarRecommendTabViewModelMV != null && (sharedFlow = familiarRecommendTabViewModelMV.k) != null) {
                        final FamiliarRecommendTabFragment familiarRecommendTabFragment = this.this$0;
                        FlowCollector<? super C374020Eej> flowCollector = new FlowCollector() { // from class: X.0EtE
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj2, Continuation continuation) {
                                FamiliarRecommendTabFragment familiarRecommendTabFragment2 = familiarRecommendTabFragment;
                                if (!familiarRecommendTabFragment2.f12706m) {
                                    familiarRecommendTabFragment2.initStatusView();
                                }
                                familiarRecommendTabFragment2.B = true;
                                ((DmtStatusView) familiarRecommendTabFragment2._$_findCachedViewById(R.id.uje)).showError();
                                return Unit.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        return Unit.INSTANCE;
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
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C03791(this.this$0, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.this$0, null), 3, null);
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
            FamiliarRecommendTabFragment familiarRecommendTabFragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(familiarRecommendTabFragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.LIZIZ(familiarRecommendTabFragment, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
