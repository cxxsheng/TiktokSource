package com.ss.android.ugc.aweme.shortvideo.ui;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.RecommendCoverTaskObserver$onStateChanged$1$2$1", f = "RecommendCoverTaskObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RecommendCoverTaskObserver$onStateChanged$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LifecycleOwner $owner;
    public final /* synthetic */ RecommendCoverBean $recommendCoverBean;
    public int label;
    public final /* synthetic */ RecommendCoverTaskObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendCoverTaskObserver$onStateChanged$1$2$1(RecommendCoverTaskObserver recommendCoverTaskObserver, RecommendCoverBean recommendCoverBean, LifecycleOwner lifecycleOwner, Continuation<? super RecommendCoverTaskObserver$onStateChanged$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = recommendCoverTaskObserver;
        this.$recommendCoverBean = recommendCoverBean;
        this.$owner = lifecycleOwner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendCoverTaskObserver$onStateChanged$1$2$1(this.this$0, this.$recommendCoverBean, this.$owner, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.c.invoke(this.$recommendCoverBean);
            this.this$0.LIZ(this.$owner);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
