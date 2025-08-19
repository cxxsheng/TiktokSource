package com.ss.android.ugc.aweme.profile.tab3.core;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$1$1", f = "FireFoxAwemeListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CoroutineContext $coroutineContext;
    public final /* synthetic */ Throwable $throwable;
    public int label;
    public final /* synthetic */ FireFoxAwemeListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$1$1(CoroutineContext coroutineContext, Throwable th, FireFoxAwemeListFragment fireFoxAwemeListFragment, Continuation<? super FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$1$1> continuation) {
        super(2, continuation);
        this.$coroutineContext = coroutineContext;
        this.$throwable = th;
        this.this$0 = fireFoxAwemeListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$1$1(this.$coroutineContext, this.$throwable, this.this$0, continuation);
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
                FireFoxAwemeListFragment fireFoxAwemeListFragment = this.this$0;
                Throwable th = this.$throwable;
                if (th instanceof Exception) {
                    exc = (Exception) th;
                }
                fireFoxAwemeListFragment.showLoadMoreError(exc);
            } else {
                FireFoxAwemeListFragment fireFoxAwemeListFragment2 = this.this$0;
                Throwable th2 = this.$throwable;
                if (th2 instanceof Exception) {
                    exc = (Exception) th2;
                }
                fireFoxAwemeListFragment2.showLoadError(exc);
            }
            this.this$0.RV(this.$throwable, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
