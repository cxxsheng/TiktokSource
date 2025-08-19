package com.ss.android.ugc.aweme.face2face.v2;

import X.C2331208y3;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel;
import com.ss.android.ugc.aweme.face2face.v2.VideoReceivingState;
import com.ss.android.ugc.aweme.face2face.v2.api.InstantShareRepo;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$acceptShareVideo$1", f = "F2FUserViewModel.kt", i = {}, l = {567}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class F2FUserViewModel$acceptShareVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Throwable, Unit> $onError;
    public final /* synthetic */ String $shareId;
    public int label;
    public final /* synthetic */ F2FUserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public F2FUserViewModel$acceptShareVideo$1(String str, Function1<? super Throwable, Unit> function1, F2FUserViewModel f2FUserViewModel, Continuation<? super F2FUserViewModel$acceptShareVideo$1> continuation) {
        super(2, continuation);
        this.$shareId = str;
        this.$onError = function1;
        this.this$0 = f2FUserViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FUserViewModel$acceptShareVideo$1(this.$shareId, this.$onError, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$acceptShareVideo$1$1", f = "F2FUserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$acceptShareVideo$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super InstantShareResponse>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Throwable, Unit> $onError;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Throwable, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$onError = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super InstantShareResponse> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onError, continuation);
            anonymousClass1.L$0 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onError.invoke(this.L$0);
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
            InstantShareRepo instantShareRepo = InstantShareRepo.LIZ;
            C2331208y3 c2331208y3 = new C2331208y3(this.$shareId, 1);
            instantShareRepo.getClass();
            Flow flowM3542catch = FlowKt.m3542catch(InstantShareRepo.LIZLLL(c2331208y3), new AnonymousClass1(this.$onError, null));
            final F2FUserViewModel f2FUserViewModel = this.this$0;
            final String str = this.$shareId;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Lp8
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    if (f2FUserViewModel.u.get(str) == VideoReceivingState.RECEIVING) {
                        f2FUserViewModel.u.put(str, VideoReceivingState.RECEIVED);
                        F2FUserViewModel f2FUserViewModel2 = f2FUserViewModel;
                        f2FUserViewModel2.al1(f2FUserViewModel2.x, f2FUserViewModel2.u);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
