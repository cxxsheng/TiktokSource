package com.bytedance.android.shopping.mall.feed;

import X.C587130Mtg;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;

@DebugMetadata(c = "com.bytedance.android.shopping.mall.feed.ECMallFeed$FeedLifecycleObserver$onCreate$2", f = "ECMallFeed.kt", i = {}, l = {3380}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ECMallFeed$FeedLifecycleObserver$onCreate$2 extends SuspendLambda implements Function1<Continuation<? super C587130Mtg>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ ECMallFeed this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMallFeed$FeedLifecycleObserver$onCreate$2(ECMallFeed eCMallFeed, Continuation<? super ECMallFeed$FeedLifecycleObserver$onCreate$2> continuation) {
        super(1, continuation);
        this.this$0 = eCMallFeed;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ECMallFeed$FeedLifecycleObserver$onCreate$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C587130Mtg> continuation) {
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
            ECMallFeed eCMallFeed = this.this$0;
            this.L$0 = eCMallFeed;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            eCMallFeed.getClass();
            ECMallFavoriteSectionHelper eCMallFavoriteSectionHelper = eCMallFeed.LJJJJLL;
            ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(safeContinuation, (Continuation<? super C587130Mtg>) 234);
            Lazy<List<String>> lazy = ECMallFavoriteSectionHelper.LJJII;
            eCMallFavoriteSectionHelper.LJIL(0, null, aLambdaS898S0100000_14, true);
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
