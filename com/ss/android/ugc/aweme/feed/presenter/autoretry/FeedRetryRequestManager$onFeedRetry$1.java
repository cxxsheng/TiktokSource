package com.ss.android.ugc.aweme.feed.presenter.autoretry;

import X.AbstractC1020580cYX;
import X.InterfaceC1020820cYv;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.autoretry.FeedRetryRequestManager$onFeedRetry$1", f = "FeedRetryRequestManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class FeedRetryRequestManager$onFeedRetry$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeedRetryRequestManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedRetryRequestManager$onFeedRetry$1(FeedRetryRequestManager feedRetryRequestManager, Continuation<? super FeedRetryRequestManager$onFeedRetry$1> continuation) {
        super(2, continuation);
        this.this$0 = feedRetryRequestManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedRetryRequestManager$onFeedRetry$1(this.this$0, continuation);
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
            FeedRetryRequestManager feedRetryRequestManager = this.this$0;
            if (!feedRetryRequestManager.c) {
                return Unit.INSTANCE;
            }
            if (!feedRetryRequestManager.a.isLoading() && this.this$0.g != null) {
                if (this.this$0.i >= 1) {
                    FeedRetryRequestManager feedRetryRequestManager2 = this.this$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Same request have retried ");
                    sb.append(this.this$0.i);
                    sb.append(" times, drop it");
                    StringBuilderCache.release(sb);
                    feedRetryRequestManager2.getClass();
                    this.this$0.LIZIZ(true);
                    return Unit.INSTANCE;
                }
                AbstractC1020580cYX abstractC1020580cYX = this.this$0.g;
                Intrinsics.checkNotNull(abstractC1020580cYX);
                this.this$0.h = abstractC1020580cYX;
                this.this$0.LIZIZ(false);
                FeedRetryRequestManager feedRetryRequestManager3 = this.this$0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Start retry request:");
                sb2.append(abstractC1020580cYX);
                StringBuilderCache.release(sb2);
                feedRetryRequestManager3.getClass();
                this.this$0.i++;
                InterfaceC1020820cYv interfaceC1020820cYv = this.this$0.d;
                if (interfaceC1020820cYv != null) {
                    interfaceC1020820cYv.LJJII(abstractC1020580cYX);
                }
                FeedRetryRequestManager feedRetryRequestManager4 = this.this$0;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("feed retry request type :");
                sb3.append(abstractC1020580cYX.LIZJ);
                StringBuilderCache.release(sb3);
                feedRetryRequestManager4.getClass();
                this.this$0.l = true;
                this.this$0.k = Boxing.boxInt(abstractC1020580cYX.LIZJ);
                return Unit.INSTANCE;
            }
            FeedRetryRequestManager feedRetryRequestManager5 = this.this$0;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Can not recover: isLoading:");
            sb4.append(this.this$0.a.isLoading());
            sb4.append(", lastRequest:");
            sb4.append(this.this$0.g);
            StringBuilderCache.release(sb4);
            feedRetryRequestManager5.getClass();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
