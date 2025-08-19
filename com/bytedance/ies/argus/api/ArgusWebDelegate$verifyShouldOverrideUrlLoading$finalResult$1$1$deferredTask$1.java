package com.bytedance.ies.argus.api;

import X.AbstractC1523920peN;
import X.C1523870peI;
import X.C1523900peL;
import X.C1524050pea;
import X.C1524190peo;
import android.webkit.WebView;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.base.ArgusServiceManager;
import com.bytedance.ies.argus.bean.AspectContext;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.argus.api.ArgusWebDelegate$verifyShouldOverrideUrlLoading$finalResult$1$1$deferredTask$1", f = "ArgusWebDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class ArgusWebDelegate$verifyShouldOverrideUrlLoading$finalResult$1$1$deferredTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1523870peI $params;
    public final /* synthetic */ BaseEventCenter.VerifyHandler<C1523870peI, C1524050pea> $this_apply;
    public final /* synthetic */ WebView $webView;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArgusWebDelegate$verifyShouldOverrideUrlLoading$finalResult$1$1$deferredTask$1(BaseEventCenter.VerifyHandler<C1523870peI, C1524050pea> verifyHandler, WebView webView, C1523870peI c1523870peI, Continuation<? super ArgusWebDelegate$verifyShouldOverrideUrlLoading$finalResult$1$1$deferredTask$1> continuation) {
        super(2, continuation);
        this.$this_apply = verifyHandler;
        this.$webView = webView;
        this.$params = c1523870peI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArgusWebDelegate$verifyShouldOverrideUrlLoading$finalResult$1$1$deferredTask$1(this.$this_apply, this.$webView, this.$params, continuation);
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
            BaseEventCenter.VerifyHandler<C1523870peI, C1524050pea> verifyHandler = this.$this_apply;
            WebView webView = this.$webView;
            C1523870peI c1523870peI = this.$params;
            Lazy<ArgusServiceManager> lazy = ArgusServiceManager.LIZIZ;
            Iterator<AbstractC1523920peN> it = C1523900peL.LIZ().LIZ.iterator();
            while (it.hasNext()) {
                AbstractC1523920peN next = it.next();
                next.LIZ();
                AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandler.LIZIZ;
                AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.SERVICE_VERIFY;
                aspectContext.LIZJ(traceType, AspectContext.Companion.TraceStage.START, "host_inject");
                next.LIZLLL(webView, c1523870peI.LIZJ, verifyHandler.LIZIZ());
                verifyHandler.LIZIZ.LIZLLL("host_inject", verifyHandler.LIZIZ().toString(), new C1524190peo(2));
                verifyHandler.LIZIZ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, "host_inject");
                if (verifyHandler.LIZIZ().LIZIZ()) {
                    break;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
