package com.ss.android.ugc.aweme.mix.preload;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.model.MixInfo;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mix.preload.CompilationPreloadRequest$preload$1$1", f = "CompilationPreloadRequest.kt", i = {}, l = {52, 54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CompilationPreloadRequest$preload$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MixVideoParam $param;
    public int label;
    public final /* synthetic */ CompilationPreloadRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationPreloadRequest$preload$1$1(CompilationPreloadRequest compilationPreloadRequest, MixVideoParam mixVideoParam, Continuation<? super CompilationPreloadRequest$preload$1$1> continuation) {
        super(2, continuation);
        this.this$0 = compilationPreloadRequest;
        this.$param = mixVideoParam;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompilationPreloadRequest$preload$1$1(this.this$0, this.$param, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.pre1.CompilationPreloadRequest$preload$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("compilation preload failed");
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MixDetailApi api = this.this$0.getApi();
            String mixId = this.$param.getMixId();
            this.label = 1;
            obj = api.getSuspendMixInfo(mixId, false, "app", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        long refreshCursor = this.this$0.getRefreshCursor(this.$param, ((MixInfo) obj).mixInfo);
        MixDetailApi api2 = this.this$0.getApi();
        String mixId2 = this.$param.getMixId();
        int i2 = this.this$0.refreshCount;
        this.label = 2;
        if (api2.getSuspendMixListAweme(mixId2, refreshCursor, i2, 2, false, "app", this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
