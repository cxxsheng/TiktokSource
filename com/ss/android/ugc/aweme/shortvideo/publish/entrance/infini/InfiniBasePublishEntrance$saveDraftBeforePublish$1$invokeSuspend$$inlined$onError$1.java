package com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini;

import X.InterfaceC679930Qey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.infini.InfiniBasePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1", f = "InfiniBasePublishEntrance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniBasePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Throwable $it;
    public final /* synthetic */ InterfaceC679930Qey $progressDialog$inlined;
    public final /* synthetic */ Function1 $saveDraftCallback$inlined;
    public int label;
    public final /* synthetic */ InfiniBasePublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniBasePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1(Throwable th, Continuation continuation, InterfaceC679930Qey interfaceC679930Qey, Function1 function1, InfiniBasePublishEntrance infiniBasePublishEntrance) {
        super(2, continuation);
        this.$it = th;
        this.$progressDialog$inlined = interfaceC679930Qey;
        this.$saveDraftCallback$inlined = function1;
        this.this$0 = infiniBasePublishEntrance;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniBasePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1(this.$it, continuation, this.$progressDialog$inlined, this.$saveDraftCallback$inlined, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC679930Qey interfaceC679930Qey = this.$progressDialog$inlined;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
            try {
                objCreateFailure = CreationDataDraftExtKt.LIZLLL(null, this.this$0.LIZIZ, "publish_default");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pu.ent.inf.InfiniBasePublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                this.$saveDraftCallback$inlined.invoke(objCreateFailure);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
