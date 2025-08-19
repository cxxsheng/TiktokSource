package com.ss.android.ugc.aweme.socialnotice.view.diyview;

import X.C19439110ug;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.socialnotice.view.diyview.FollowRequestView$dismiss$1", f = "FollowRequestView.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FollowRequestView$dismiss$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delay;
    public int label;
    public final /* synthetic */ C19439110ug this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowRequestView$dismiss$1(long j, C19439110ug c19439110ug, Continuation<? super FollowRequestView$dismiss$1> continuation) {
        super(2, continuation);
        this.$delay = j;
        this.this$0 = c19439110ug;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FollowRequestView$dismiss$1(this.$delay, this.this$0, continuation);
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
            long j = this.$delay;
            if (j > 0) {
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        Function0<Unit> function0 = this.this$0.j;
        if (function0 != null) {
            function0.invoke();
        }
        C19439110ug c19439110ug = this.this$0;
        if (c19439110ug.j == null) {
            c19439110ug.setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}
