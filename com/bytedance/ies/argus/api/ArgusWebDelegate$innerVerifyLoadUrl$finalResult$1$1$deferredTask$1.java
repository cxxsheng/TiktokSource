package com.bytedance.ies.argus.api;

import X.AbstractC1523920peN;
import X.C1523870peI;
import X.C1523900peL;
import X.C1524050pea;
import X.C1524190peo;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.aspect.ArgusWebDefaultDelegateKt;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.base.ArgusServiceManager;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.bean.AspectContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.argus.api.ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1", f = "ArgusWebDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AspectContext<C1523870peI, C1524050pea> $context;
    public final /* synthetic */ Ref.ObjectRef<String> $lastCheckSeclinkScene;
    public final /* synthetic */ C1523870peI $params;
    public final /* synthetic */ BaseEventCenter.VerifyHandler<C1523870peI, C1524050pea> $this_apply;
    public final /* synthetic */ WebView $webView;
    public int label;
    public final /* synthetic */ ArgusWebDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1(BaseEventCenter.VerifyHandler<C1523870peI, C1524050pea> verifyHandler, WebView webView, C1523870peI c1523870peI, ArgusWebDelegate argusWebDelegate, Ref.ObjectRef<String> objectRef, AspectContext<C1523870peI, C1524050pea> aspectContext, Continuation<? super ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1> continuation) {
        super(2, continuation);
        this.$this_apply = verifyHandler;
        this.$webView = webView;
        this.$params = c1523870peI;
        this.this$0 = argusWebDelegate;
        this.$lastCheckSeclinkScene = objectRef;
        this.$context = aspectContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1(this.$this_apply, this.$webView, this.$params, this.this$0, this.$lastCheckSeclinkScene, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLJI;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BaseEventCenter.VerifyHandler<C1523870peI, C1524050pea> verifyHandler = this.$this_apply;
            WebView webView = this.$webView;
            C1523870peI c1523870peI = this.$params;
            ArgusWebDelegate argusWebDelegate = this.this$0;
            Ref.ObjectRef<String> objectRef = this.$lastCheckSeclinkScene;
            AspectContext<C1523870peI, C1524050pea> aspectContext = this.$context;
            Lazy<ArgusServiceManager> lazy = ArgusServiceManager.LIZIZ;
            Iterator<AbstractC1523920peN> it = C1523900peL.LIZ().LIZ.iterator();
            while (it.hasNext()) {
                AbstractC1523920peN next = it.next();
                next.LIZ();
                AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext2 = verifyHandler.LIZIZ;
                AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.SERVICE_VERIFY;
                aspectContext2.LIZJ(traceType, AspectContext.Companion.TraceStage.START, "host_inject");
                next.LIZJ(webView, c1523870peI.LIZJ, verifyHandler.LIZIZ());
                if (verifyHandler.LIZIZ().LIZ == ArgusVerifyAction.REWRITE && argusWebDelegate.LIZIZ.LJIIIZ == null) {
                    String str = objectRef.element;
                    C1524050pea c1524050pea = verifyHandler.LIZIZ().LIZIZ;
                    if (c1524050pea != null) {
                        strLJI = c1524050pea.LJI();
                    } else {
                        strLJI = null;
                    }
                    if (!Intrinsics.areEqual(str, strLJI)) {
                        verifyHandler.LIZIZ().LIZ("extern_force_rewrite", ProfileManager.VERSION);
                        Function0<String> function0LIZIZ = ArgusWebDefaultDelegateKt.LIZIZ(argusWebDelegate, aspectContext);
                        if (function0LIZIZ != null) {
                            ((ArrayList) verifyHandler.LIZJ).add(BuildersKt__Builders_commonKt.async$default(verifyHandler.LJ.LIZ(), null, null, new ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$deferredTask$1$invokeSuspend$lambda$3$lambda$2$$inlined$setAsyncReportAwaitTask$1(null, function0LIZIZ, argusWebDelegate), 3, null));
                        }
                    }
                }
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
