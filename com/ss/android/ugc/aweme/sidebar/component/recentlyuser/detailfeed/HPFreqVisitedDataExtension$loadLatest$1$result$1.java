package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension$loadLatest$1$result$1", f = "HPFreqVisitedUnreadDataExtension.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class HPFreqVisitedDataExtension$loadLatest$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Aweme>>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ HPFreqVisitedDataExtension this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HPFreqVisitedDataExtension$loadLatest$1$result$1(HPFreqVisitedDataExtension hPFreqVisitedDataExtension, Continuation<? super HPFreqVisitedDataExtension$loadLatest$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = hPFreqVisitedDataExtension;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HPFreqVisitedDataExtension$loadLatest$1$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Aweme>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HPFreqVisitedDataExtension hPFreqVisitedDataExtension;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                hPFreqVisitedDataExtension = (HPFreqVisitedDataExtension) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            hPFreqVisitedDataExtension = this.this$0;
            this.L$0 = hPFreqVisitedDataExtension;
            this.label = 1;
            obj = hPFreqVisitedDataExtension.doLoadLatest(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return hPFreqVisitedDataExtension.buildFullLoadLatestData((List) obj);
    }
}
