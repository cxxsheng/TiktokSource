package com.ss.android.ugc.aweme.profile.tab3.core.common;

import X.C0LQB;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.settings.ProfileFirefoxLoadMoreUnavailableFix;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$1$1", f = "FireFoxCommonDataComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0LQB $callback;
    public final /* synthetic */ CoroutineContext $coroutineContext;
    public final /* synthetic */ Throwable $throwable;
    public int label;
    public final /* synthetic */ FireFoxCommonDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$1$1(CoroutineContext coroutineContext, Throwable th, C0LQB c0lqb, FireFoxCommonDataComponent fireFoxCommonDataComponent, Continuation<? super FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$1$1> continuation) {
        super(2, continuation);
        this.$coroutineContext = coroutineContext;
        this.$throwable = th;
        this.$callback = c0lqb;
        this.this$0 = fireFoxCommonDataComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$1$1(this.$coroutineContext, this.$throwable, this.$callback, this.this$0, continuation);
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadMore() error, coroutineContext: ");
            sb.append(this.$coroutineContext);
            sb.append(", throwable: ");
            sb.append(this.$throwable.getMessage());
            PandaLog.LIZIZ("FireFoxAwemeListFrag", StringBuilderCache.release(sb));
            Exception exc = null;
            if (ProfileFirefoxLoadMoreUnavailableFix.LIZ()) {
                C0LQB c0lqb = this.$callback;
                Throwable th = this.$throwable;
                if (th instanceof Exception) {
                    exc = (Exception) th;
                }
                c0lqb.LIZIZ(exc);
            } else {
                C0LQB c0lqb2 = this.$callback;
                Throwable th2 = this.$throwable;
                if (th2 instanceof Exception) {
                    exc = (Exception) th2;
                }
                c0lqb2.LIZ(exc);
            }
            this.this$0.LJIIJ(this.$throwable, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
