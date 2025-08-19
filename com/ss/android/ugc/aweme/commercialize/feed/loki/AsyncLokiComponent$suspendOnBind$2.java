package com.ss.android.ugc.aweme.commercialize.feed.loki;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnBind$2", f = "AsyncLokiComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class AsyncLokiComponent$suspendOnBind$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ AsyncLokiComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncLokiComponent$suspendOnBind$2(AsyncLokiComponent asyncLokiComponent, Continuation<? super AsyncLokiComponent$suspendOnBind$2> continuation) {
        super(2, continuation);
        this.this$0 = asyncLokiComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AsyncLokiComponent$suspendOnBind$2(this.this$0, continuation);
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
            AsyncLokiComponent asyncLokiComponent = this.this$0;
            asyncLokiComponent.I = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(asyncLokiComponent.a.getRootView(), R.id.p1t);
            AsyncLokiComponent asyncLokiComponent2 = this.this$0;
            asyncLokiComponent2.f9149J = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(asyncLokiComponent2.a.getRootView(), R.id.p1w);
            AsyncLokiComponent asyncLokiComponent3 = this.this$0;
            asyncLokiComponent3.K = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(asyncLokiComponent3.a.getRootView(), R.id.p1v);
            AsyncLokiComponent asyncLokiComponent4 = this.this$0;
            ViewGroup viewGroup = asyncLokiComponent4.K;
            if (viewGroup != null) {
                viewGroup.addOnLayoutChangeListener(asyncLokiComponent4.Q);
            }
            ViewGroup viewGroup2 = asyncLokiComponent4.f9149J;
            if (viewGroup2 != null) {
                viewGroup2.addOnLayoutChangeListener(asyncLokiComponent4.P);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
