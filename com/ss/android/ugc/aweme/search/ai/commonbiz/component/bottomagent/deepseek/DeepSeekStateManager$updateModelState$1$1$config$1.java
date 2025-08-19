package com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek;

import X.C01YH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.DeepSeekStateManager$updateModelState$1$1$config$1", f = "DeepSeekStateManager.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DeepSeekStateManager$updateModelState$1$1$config$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C01YH>, Object> {
    public final /* synthetic */ Boolean $enableEngineDeepModel;
    public final /* synthetic */ String $modelName;
    public final /* synthetic */ Boolean $useDeepSeekDeepModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepSeekStateManager$updateModelState$1$1$config$1(String str, Boolean bool, Boolean bool2, Continuation<? super DeepSeekStateManager$updateModelState$1$1$config$1> continuation) {
        super(2, continuation);
        this.$modelName = str;
        this.$enableEngineDeepModel = bool;
        this.$useDeepSeekDeepModel = bool2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeepSeekStateManager$updateModelState$1$1$config$1(this.$modelName, this.$enableEngineDeepModel, this.$useDeepSeekDeepModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C01YH> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                int appId = AppContextManager.INSTANCE.getAppId();
                String serverDeviceId = TeaAgent.getServerDeviceId();
                String str = this.$modelName;
                Boolean bool = this.$enableEngineDeepModel;
                Boolean bool2 = this.$useDeepSeekDeepModel;
                this.label = 1;
                obj = realApiLIZ.updateSearchAiEngineConfig(curUserId, appId, serverDeviceId, str, bool, bool2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (C01YH) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.bottomagent.deepseek.DeepSeekStateManager$updateModelState$1$1$config$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e);
            return null;
        }
    }
}
