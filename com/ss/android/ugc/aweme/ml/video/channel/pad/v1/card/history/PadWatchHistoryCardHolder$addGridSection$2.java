package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.history;

import X.C1687160ttf;
import X.C1687180tth;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.history.PadWatchHistoryCardHolder$addGridSection$2", f = "PadWatchHistoryCardHolder.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PadWatchHistoryCardHolder$addGridSection$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flow<C1687180tth> $stateFlow;
    public int label;
    public final /* synthetic */ C1687160ttf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadWatchHistoryCardHolder$addGridSection$2(C1687160ttf c1687160ttf, Flow<C1687180tth> flow, Continuation<? super PadWatchHistoryCardHolder$addGridSection$2> continuation) {
        super(2, continuation);
        this.this$0 = c1687160ttf;
        this.$stateFlow = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadWatchHistoryCardHolder$addGridSection$2(this.this$0, this.$stateFlow, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.history.PadWatchHistoryCardHolder$addGridSection$2$1", f = "PadWatchHistoryCardHolder.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.history.PadWatchHistoryCardHolder$addGridSection$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Flow<C1687180tth> $stateFlow;
        public int label;
        public final /* synthetic */ C1687160ttf this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow<C1687180tth> flow, C1687160ttf c1687160ttf, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$stateFlow = flow;
            this.this$0 = c1687160ttf;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$stateFlow, this.this$0, continuation);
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
                Flow<C1687180tth> flow = this.$stateFlow;
                final C1687160ttf c1687160ttf = this.this$0;
                FlowCollector<? super C1687180tth> flowCollector = new FlowCollector() { // from class: X.0ttg
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Aweme aweme;
                        Aweme aweme2;
                        C1687180tth c1687180tth = (C1687180tth) obj2;
                        if (c1687180tth.LIZ) {
                            List<Aweme> list = c1687180tth.LIZIZ;
                            int iHashCode = 0;
                            if (list == null || (aweme2 = list.get(0)) == null || c1687160ttf.j != aweme2.hashCode()) {
                                C1687160ttf c1687160ttf2 = c1687160ttf;
                                List<Aweme> list2 = c1687180tth.LIZIZ;
                                if (list2 != null && (aweme = list2.get(0)) != null) {
                                    iHashCode = aweme.hashCode();
                                }
                                c1687160ttf2.j = iHashCode;
                                List<Aweme> list3 = c1687180tth.LIZIZ;
                                if (list3 != null) {
                                    C1687160ttf c1687160ttf3 = c1687160ttf;
                                    c1687160ttf3.getClass();
                                    InterfaceC1700550uFG interfaceC1700550uFG = c1687160ttf3.k;
                                    if (interfaceC1700550uFG != null) {
                                        interfaceC1700550uFG.LIZ(list3);
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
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
            C1687160ttf c1687160ttf = this.this$0;
            Fragment fragment = c1687160ttf.h;
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$stateFlow, c1687160ttf, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.LIZIZ(fragment, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
