package com.ss.android.ugc.aweme.publish;

import X.C0KP3;
import X.C0KP4;
import X.C0KP5;
import X.C521100KOz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.AbsSaveTask$onExecute$1$1", f = "AbsSaveTask.kt", i = {}, l = {NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AbsSaveTask$onExecute$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0KP4<String>>, Object> {
    public final /* synthetic */ VideoPublishEditModel $model;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ AbsSaveTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsSaveTask$onExecute$1$1(AbsSaveTask absSaveTask, VideoPublishEditModel videoPublishEditModel, Continuation<? super AbsSaveTask$onExecute$1$1> continuation) {
        super(2, continuation);
        this.this$0 = absSaveTask;
        this.$model = videoPublishEditModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbsSaveTask$onExecute$1$1 absSaveTask$onExecute$1$1 = new AbsSaveTask$onExecute$1$1(this.this$0, this.$model, continuation);
        absSaveTask$onExecute$1$1.L$0 = obj;
        return absSaveTask$onExecute$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0KP4<String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object obj2;
        Object obj3;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    obj2 = this.L$1;
                    obj3 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                AbsSaveTask absSaveTask = this.this$0;
                VideoPublishEditModel videoPublishEditModel = this.$model;
                obj2 = AbsTask.n;
                obj3 = C0KP4.LIZ;
                this.L$0 = obj3;
                this.L$1 = obj2;
                this.label = 1;
                obj = absSaveTask.LJIIZILJ(videoPublishEditModel, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            obj2.getClass();
            Intrinsics.checkNotNullParameter(obj3, "<this>");
            objCreateFailure = new C0KP3(obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pu.AbsSaveTask$onExecute$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        AbsSaveTask absSaveTask2 = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            absSaveTask2.getClass();
            AbsTask.LIZJ("onSave failed with " + thM1869exceptionOrNullimpl);
            C521100KOz c521100KOz = AbsTask.n;
            C0KP5 c0kp5 = C0KP4.LIZ;
            String message = thM1869exceptionOrNullimpl.getMessage();
            c521100KOz.getClass();
            return C521100KOz.LIZ(c0kp5, message, thM1869exceptionOrNullimpl);
        }
        return objCreateFailure;
    }
}
