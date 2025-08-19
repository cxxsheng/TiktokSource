package com.bytedance.ies.ezlist.paging;

import X.AnonymousClass0910;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.DiffUtil;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.bytedance.ies.ezlist.paging.EzPagingDiffQueue$calculate$1", f = "EzPagingDiffQueue.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EzPagingDiffQueue$calculate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DiffUtil.Callback $diffCallback;
    public int label;
    public final /* synthetic */ AnonymousClass0910 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EzPagingDiffQueue$calculate$1(AnonymousClass0910 anonymousClass0910, DiffUtil.Callback callback, Continuation<? super EzPagingDiffQueue$calculate$1> continuation) {
        super(2, continuation);
        this.this$0 = anonymousClass0910;
        this.$diffCallback = callback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EzPagingDiffQueue$calculate$1(this.this$0, this.$diffCallback, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            EzPagingDiffQueue$calculate$1$diff$1 ezPagingDiffQueue$calculate$1$diff$1 = new EzPagingDiffQueue$calculate$1$diff$1(this.$diffCallback, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, ezPagingDiffQueue$calculate$1$diff$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Intrinsics.checkNotNullExpressionValue(obj, "withContext(...)");
        ((DiffUtil.DiffResult) obj).dispatchUpdatesTo(this.this$0.LIZ);
        AnonymousClass0910 anonymousClass0910 = this.this$0;
        anonymousClass0910.LIZJ = false;
        boolean zIsActive = CoroutineScopeKt.isActive(anonymousClass0910.LIZLLL);
        AnonymousClass0910 anonymousClass09102 = this.this$0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculate finish, isActive:");
        sb.append(zIsActive);
        StringBuilderCache.release(sb);
        anonymousClass09102.getClass();
        if (zIsActive) {
            this.this$0.LIZ();
        }
        return Unit.INSTANCE;
    }
}
