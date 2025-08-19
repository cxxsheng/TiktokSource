package com.ss.android.ugc.aweme.challenge.ui;

import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$gotoRecord$1", f = "ChallengeDetailFragment.kt", i = {}, l = {1130}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ChallengeDetailFragment$gotoRecord$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $fromHeader;
    public final /* synthetic */ IExternalService $this_gotoRecord;
    public int label;
    public final /* synthetic */ ChallengeDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeDetailFragment$gotoRecord$1(ChallengeDetailFragment challengeDetailFragment, IExternalService iExternalService, boolean z, Continuation<? super ChallengeDetailFragment$gotoRecord$1> continuation) {
        super(1, continuation);
        this.this$0 = challengeDetailFragment;
        this.$this_gotoRecord = iExternalService;
        this.$fromHeader = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChallengeDetailFragment$gotoRecord$1(this.this$0, this.$this_gotoRecord, this.$fromHeader, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            ChallengeDetailFragment challengeDetailFragment = this.this$0;
            IExternalService iExternalService = this.$this_gotoRecord;
            boolean z = this.$fromHeader;
            this.label = 1;
            if (challengeDetailFragment.MV(iExternalService, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
