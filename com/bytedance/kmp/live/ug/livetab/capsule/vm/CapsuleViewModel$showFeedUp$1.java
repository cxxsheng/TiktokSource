package com.bytedance.kmp.live.ug.livetab.capsule.vm;

import X.C372670EcY;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.live.ug.livetab.capsule.feedup.FeedFollowUpVisitData;
import com.bytedance.kmp.live.ug.livetab.capsule.vm.CapsuleViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.capsule.vm.CapsuleViewModel$showFeedUp$1", f = "CapsuleViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13, MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CapsuleViewModel$showFeedUp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CapsuleViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleViewModel$showFeedUp$1(CapsuleViewModel capsuleViewModel, Continuation<? super CapsuleViewModel$showFeedUp$1> continuation) {
        super(2, continuation);
        this.this$0 = capsuleViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CapsuleViewModel$showFeedUp$1(this.this$0, continuation);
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
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            C372670EcY c372670EcY = this.this$0.LJFF;
            this.label = 1;
            obj = c372670EcY.LIZ();
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final CapsuleViewModel capsuleViewModel = this.this$0;
        FlowCollector flowCollector = new FlowCollector() { // from class: X.0Ev2
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                C384150Ev4 value;
                String title;
                FeedFollowUpVisitData feedFollowUpVisitData = (FeedFollowUpVisitData) obj2;
                if (feedFollowUpVisitData != null) {
                    CapsuleViewModel capsuleViewModel2 = capsuleViewModel;
                    InterfaceC384160Ev5 interfaceC384160Ev5 = capsuleViewModel2.LIZ.LIZIZ;
                    if (interfaceC384160Ev5 != null && interfaceC384160Ev5.getFoldStatus()) {
                        MutableStateFlow<C384150Ev4> mutableStateFlow = capsuleViewModel2.LIZLLL;
                        do {
                            value = mutableStateFlow.getValue();
                            title = capsuleViewModel2.LIZLLL.getValue().LIZ;
                            Intrinsics.checkNotNullParameter(title, "title");
                        } while (!mutableStateFlow.compareAndSet(value, new C384150Ev4(title, feedFollowUpVisitData)));
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.label = 2;
        if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
