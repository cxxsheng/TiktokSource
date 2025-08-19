package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C429020GlF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.flow.ImAfterCompile$doComPile$1", f = "ImAfterCompile.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImAfterCompile$doComPile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $actionTag;
    public final /* synthetic */ C429020GlF $callback;
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ FlowPage $page;
    public int label;
    public final /* synthetic */ ImAfterCompile this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImAfterCompile$doComPile$1(ImAfterCompile imAfterCompile, CreationData creationData, C429020GlF c429020GlF, FlowPage flowPage, String str, Continuation<? super ImAfterCompile$doComPile$1> continuation) {
        super(2, continuation);
        this.this$0 = imAfterCompile;
        this.$creationData = creationData;
        this.$callback = c429020GlF;
        this.$page = flowPage;
        this.$actionTag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImAfterCompile$doComPile$1(this.this$0, this.$creationData, this.$callback, this.$page, this.$actionTag, continuation);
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
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                IMLog.i("mango/share, ImAfterCompile doComPile2");
                ImAfterCompile imAfterCompile = this.this$0;
                CreationData creationData = this.$creationData;
                C429020GlF c429020GlF = this.$callback;
                FlowPage flowPage = this.$page;
                String str = this.$actionTag;
                this.label = 1;
                if (imAfterCompile.LIZ(creationData, c429020GlF, flowPage, str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.flo.ImAfterCompile$doComPile$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.i("mango/share, ImAfterCompile doComPile3");
            IFlowResultCallback.DefaultImpls.onResult$default(this.$callback, this.$creationData.getEditReportModel().getShootWay(), this.$page, this.$actionTag, false, -1, null, null, 64, null);
        }
        return Unit.INSTANCE;
    }
}
