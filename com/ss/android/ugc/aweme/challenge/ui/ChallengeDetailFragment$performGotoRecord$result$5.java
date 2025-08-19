package com.ss.android.ugc.aweme.challenge.ui;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$performGotoRecord$result$5", f = "ChallengeDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ChallengeDetailFragment$performGotoRecord$result$5 extends SuspendLambda implements Function1<Continuation<? super RecordConfig.Builder>, Object> {
    public final /* synthetic */ FragmentActivity $ameActivity;
    public final /* synthetic */ Challenge $challenge;
    public final /* synthetic */ IExternalService $this_performGotoRecord;
    public int label;
    public final /* synthetic */ ChallengeDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChallengeDetailFragment$performGotoRecord$result$5(ChallengeDetailFragment challengeDetailFragment, IExternalService iExternalService, Challenge challenge, FragmentActivity fragmentActivity, Continuation<? super ChallengeDetailFragment$performGotoRecord$result$5> continuation) {
        super(1, continuation);
        this.this$0 = challengeDetailFragment;
        this.$this_performGotoRecord = iExternalService;
        this.$challenge = challenge;
        this.$ameActivity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChallengeDetailFragment$performGotoRecord$result$5(this.this$0, this.$this_performGotoRecord, this.$challenge, this.$ameActivity, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super RecordConfig.Builder> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.CV(this.$this_performGotoRecord, this.$challenge, this.$ameActivity);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
