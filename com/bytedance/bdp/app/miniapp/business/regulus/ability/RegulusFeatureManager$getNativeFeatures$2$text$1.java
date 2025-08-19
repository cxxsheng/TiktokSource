package com.bytedance.bdp.app.miniapp.business.regulus.ability;

import android.webkit.ValueCallback;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandSinglePage;
import kotlin.Result;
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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.bdp.app.miniapp.business.regulus.ability.RegulusFeatureManager$getNativeFeatures$2$text$1", f = "RegulusFeatureManager.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class RegulusFeatureManager$getNativeFeatures$2$text$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ MiniAppContext $appContext;
    public final /* synthetic */ AppbrandSinglePage $currentPage;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegulusFeatureManager$getNativeFeatures$2$text$1(MiniAppContext miniAppContext, AppbrandSinglePage appbrandSinglePage, Continuation<? super RegulusFeatureManager$getNativeFeatures$2$text$1> continuation) {
        super(2, continuation);
        this.$appContext = miniAppContext;
        this.$currentPage = appbrandSinglePage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegulusFeatureManager$getNativeFeatures$2$text$1(this.$appContext, this.$currentPage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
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
            RegulusFeatureManager regulusFeatureManager = RegulusFeatureManager.LIZ;
            MiniAppContext miniAppContext = this.$appContext;
            AppbrandSinglePage appbrandSinglePage = this.$currentPage;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            ((FeatureCenterService) BdpManager.getInst().getService(FeatureCenterService.class)).getScriptFeature(miniAppContext, appbrandSinglePage, "var jsonResult = { \"full_text\" : document.getElementsByTagName(\"*\")[0].getElementsByTagName(\"body\")[0].innerText }\njsonResult\n", new ValueCallback() { // from class: X.0216
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj2) {
                    Continuation<String> continuation = safeContinuation;
                    Result.m1866constructorimpl(obj2);
                    continuation.resumeWith(obj2);
                }
            }, true);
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
