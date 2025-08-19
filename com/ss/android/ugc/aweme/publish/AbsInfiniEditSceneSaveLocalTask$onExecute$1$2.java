package com.ss.android.ugc.aweme.publish;

import X.C0KP3;
import X.C0KP4;
import X.C0KP5;
import X.C521100KOz;
import X.C745420T5t;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Result;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.AbsInfiniEditSceneSaveLocalTask$onExecute$1$2", f = "AbsInfiniEditSceneSaveLocalTask.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AbsInfiniEditSceneSaveLocalTask$onExecute$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0KP4<String>>, Object> {
    public final /* synthetic */ CreationData $model;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AbsInfiniEditSceneSaveLocalTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsInfiniEditSceneSaveLocalTask$onExecute$1$2(AbsInfiniEditSceneSaveLocalTask absInfiniEditSceneSaveLocalTask, CreationData creationData, Continuation<? super AbsInfiniEditSceneSaveLocalTask$onExecute$1$2> continuation) {
        super(2, continuation);
        this.this$0 = absInfiniEditSceneSaveLocalTask;
        this.$model = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbsInfiniEditSceneSaveLocalTask$onExecute$1$2 absInfiniEditSceneSaveLocalTask$onExecute$1$2 = new AbsInfiniEditSceneSaveLocalTask$onExecute$1$2(this.this$0, this.$model, continuation);
        absInfiniEditSceneSaveLocalTask$onExecute$1$2.L$0 = obj;
        return absInfiniEditSceneSaveLocalTask$onExecute$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0KP4<String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        AbsInfiniEditSceneSaveLocalTask absInfiniEditSceneSaveLocalTask;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    absInfiniEditSceneSaveLocalTask = (AbsInfiniEditSceneSaveLocalTask) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                absInfiniEditSceneSaveLocalTask = this.this$0;
                CreationData creationData = this.$model;
                this.L$0 = absInfiniEditSceneSaveLocalTask;
                this.label = 1;
                obj = absInfiniEditSceneSaveLocalTask.LJIILL(creationData, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            C745420T5t c745420T5t = absInfiniEditSceneSaveLocalTask.f11929t;
            c745420T5t.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c745420T5t.LJI = str;
            C521100KOz c521100KOz = AbsTask.n;
            C0KP5 c0kp5 = C0KP4.LIZ;
            c521100KOz.getClass();
            Intrinsics.checkNotNullParameter(c0kp5, "<this>");
            objCreateFailure = new C0KP3(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.AbsInfiniEditSceneSaveLocalTask$onExecute$1$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        AbsInfiniEditSceneSaveLocalTask absInfiniEditSceneSaveLocalTask2 = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            absInfiniEditSceneSaveLocalTask2.getClass();
            AbsTask.LIZJ("infini save local task onSave failed with " + thM1869exceptionOrNullimpl);
            C745420T5t c745420T5t2 = absInfiniEditSceneSaveLocalTask2.f11929t;
            c745420T5t2.LJFF = false;
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "unknown";
            }
            c745420T5t2.LJI = message;
            C521100KOz c521100KOz2 = AbsTask.n;
            C0KP5 c0kp52 = C0KP4.LIZ;
            String message2 = thM1869exceptionOrNullimpl.getMessage();
            c521100KOz2.getClass();
            return C521100KOz.LIZ(c0kp52, message2, thM1869exceptionOrNullimpl);
        }
        return objCreateFailure;
    }
}
