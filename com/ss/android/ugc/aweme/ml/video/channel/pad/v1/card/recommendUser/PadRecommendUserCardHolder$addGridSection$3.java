package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.recommendUser;

import X.C1700530uFE;
import X.C1700560uFH;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.recommendUser.PadRecommendUserCardHolder$addGridSection$3", f = "PadRecommendUserCardHolder.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PadRecommendUserCardHolder$addGridSection$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flow<C1700560uFH> $stateFlow;
    public int label;
    public final /* synthetic */ C1700530uFE this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadRecommendUserCardHolder$addGridSection$3(C1700530uFE c1700530uFE, Flow<C1700560uFH> flow, Continuation<? super PadRecommendUserCardHolder$addGridSection$3> continuation) {
        super(2, continuation);
        this.this$0 = c1700530uFE;
        this.$stateFlow = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadRecommendUserCardHolder$addGridSection$3(this.this$0, this.$stateFlow, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.recommendUser.PadRecommendUserCardHolder$addGridSection$3$1", f = "PadRecommendUserCardHolder.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.recommendUser.PadRecommendUserCardHolder$addGridSection$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Flow<C1700560uFH> $stateFlow;
        public int label;
        public final /* synthetic */ C1700530uFE this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow<C1700560uFH> flow, C1700530uFE c1700530uFE, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$stateFlow = flow;
            this.this$0 = c1700530uFE;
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
                Flow<C1700560uFH> flow = this.$stateFlow;
                final C1700530uFE c1700530uFE = this.this$0;
                FlowCollector<? super C1700560uFH> flowCollector = new FlowCollector() { // from class: X.0uFF
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) throws Throwable {
                        InterfaceC1700550uFG interfaceC1700550uFG;
                        User user;
                        User user2;
                        C1700560uFH c1700560uFH = (C1700560uFH) obj2;
                        C1700530uFE c1700530uFE2 = c1700530uFE;
                        boolean z = c1700560uFH.LIZ;
                        c1700530uFE2.r = z;
                        if (z) {
                            List<User> list = c1700560uFH.LIZIZ;
                            int iHashCode = 0;
                            if (list == null || (user2 = list.get(0)) == null || c1700530uFE.l != user2.hashCode()) {
                                C1700530uFE c1700530uFE3 = c1700530uFE;
                                List<User> list2 = c1700560uFH.LIZIZ;
                                if (list2 != null && (user = list2.get(0)) != null) {
                                    iHashCode = user.hashCode();
                                }
                                c1700530uFE3.l = iHashCode;
                                List<User> list3 = c1700560uFH.LIZIZ;
                                if (list3 != null && (interfaceC1700550uFG = c1700530uFE.k) != null) {
                                    interfaceC1700550uFG.LIZ(list3);
                                }
                                c1700530uFE.getClass();
                            }
                        }
                        c1700530uFE.j2(c1700560uFH.LIZ);
                        C1700530uFE c1700530uFE4 = c1700530uFE;
                        boolean z2 = c1700560uFH.LIZ;
                        if (c1700530uFE4.j.bl1() == MLVideoChannelType.PAD_LONG_VIDEO_FEED_DRAWER_PAGE) {
                            EventBusWrapper.post(new Object(z2) { // from class: X.02xx
                                public final boolean LIZ;

                                public final Object[] LIZ() {
                                    return new Object[]{Boolean.valueOf(this.LIZ)};
                                }

                                public final boolean equals(Object obj3) {
                                    if (this == obj3) {
                                        return true;
                                    }
                                    if (obj3 instanceof C801802xx) {
                                        return CheckNpe.checkEqual(((C801802xx) obj3).LIZ(), LIZ());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LIZ());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("RecommendUserLoaded:%s", LIZ());
                                }

                                {
                                    this.LIZ = z2;
                                }
                            });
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
            C1700530uFE c1700530uFE = this.this$0;
            Fragment fragment = c1700530uFE.i;
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$stateFlow, c1700530uFE, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.LIZIZ(fragment, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
