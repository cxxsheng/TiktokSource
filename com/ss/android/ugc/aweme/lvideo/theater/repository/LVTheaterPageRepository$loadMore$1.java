package com.ss.android.ugc.aweme.lvideo.theater.repository;

import X.C09I3;
import X.C09I5;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadType;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendResp;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp;
import com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType;
import com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$loadMore$1", f = "LVTheaterPageRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LVTheaterPageRepository$loadMore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LVTheaterPageRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterPageRepository$loadMore$1(LVTheaterPageRepository lVTheaterPageRepository, Continuation<? super LVTheaterPageRepository$loadMore$1> continuation) {
        super(2, continuation);
        this.this$0 = lVTheaterPageRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTheaterPageRepository$loadMore$1 lVTheaterPageRepository$loadMore$1 = new LVTheaterPageRepository$loadMore$1(this.this$0, continuation);
        lVTheaterPageRepository$loadMore$1.L$0 = obj;
        return lVTheaterPageRepository$loadMore$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$loadMore$1$1", f = "LVTheaterPageRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$loadMore$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends BlockListResp>>, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ LVTheaterPageRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LVTheaterPageRepository lVTheaterPageRepository, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lVTheaterPageRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends BlockListResp>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super C09I5<BlockListResp>>) flowCollector, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super C09I5<BlockListResp>> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.LJIIIIZZ.setValue(LoadState.Loading);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$loadMore$1$4", f = "LVTheaterPageRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.repository.LVTheaterPageRepository$loadMore$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<FlowCollector<? super C09I5<? extends RecommendResp>>, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ LVTheaterPageRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(LVTheaterPageRepository lVTheaterPageRepository, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = lVTheaterPageRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super C09I5<? extends RecommendResp>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super C09I5<RecommendResp>>) flowCollector, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super C09I5<RecommendResp>> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.LJIIIIZZ.setValue(LoadState.Loading);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            LVTheaterPageRepository lVTheaterPageRepository = this.this$0;
            EntityRepository entityRepository = lVTheaterPageRepository.LIZJ;
            if (entityRepository.LIZLLL) {
                FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(FlowKt.onStart(entityRepository.LIZ(lVTheaterPageRepository.LJIILIIL, lVTheaterPageRepository.LJIILJJIL, lVTheaterPageRepository.LJIILL, LoadType.LOAD_MORE, lVTheaterPageRepository.LJIILLIIL), new AnonymousClass1(this.this$0, null)), new ALambdaS888S0100000_4(this.this$0, 565)), new ALambdaS888S0100000_4(this.this$0, 566)), coroutineScope);
            }
            LVTheaterPageRepository lVTheaterPageRepository2 = this.this$0;
            if (lVTheaterPageRepository2.LJIILJJIL == PageEntityType.Channel && !lVTheaterPageRepository2.LIZJ.LIZLLL) {
                C09I3 c09i3 = lVTheaterPageRepository2.LIZLLL;
                if (c09i3.LIZLLL && lVTheaterPageRepository2.LJIILL != 1) {
                    FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(FlowKt.onStart(c09i3.LIZ(LoadType.LOAD_MORE), new AnonymousClass4(this.this$0, null)), new ALambdaS888S0100000_4(this.this$0, 567)), new ALambdaS888S0100000_4(this.this$0, 568)), coroutineScope);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
