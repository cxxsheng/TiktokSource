package com.ss.android.ugc.aweme.playable.feed.module;

import X.C21558619In;
import X.InterfaceC21559619Ix;
import android.os.Build;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter$pageLifecycleStatusObserver$1$1", f = "FeedPlayablePresenter.kt", i = {}, l = {1113}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class FeedPlayablePresenter$pageLifecycleStatusObserver$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeedPlayablePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayablePresenter$pageLifecycleStatusObserver$1$1(FeedPlayablePresenter feedPlayablePresenter, Continuation<? super FeedPlayablePresenter$pageLifecycleStatusObserver$1$1> continuation) {
        super(2, continuation);
        this.this$0 = feedPlayablePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPlayablePresenter$pageLifecycleStatusObserver$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC21559619Ix interfaceC21559619Ix;
        C21558619In c21558619In;
        InterfaceC21559619Ix interfaceC21559619Ix2;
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
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (Build.VERSION.SDK_INT < 26 && (c21558619In = this.this$0.a) != null && (interfaceC21559619Ix2 = c21558619In.g) != null) {
            interfaceC21559619Ix2.LJFF();
        }
        C21558619In c21558619In2 = this.this$0.a;
        if (c21558619In2 != null && (interfaceC21559619Ix = c21558619In2.g) != null) {
            interfaceC21559619Ix.LJIIIZ();
        }
        return Unit.INSTANCE;
    }
}
