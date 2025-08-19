package com.bytedance.android.shopping.mall.homepage.tools;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.mall.homepage.tools.ECRequestManager$executeRequest$job$1", f = "ECRequestManager.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ECRequestManager$executeRequest$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletableDeferred<Object> $newDeferred;
    public final /* synthetic */ Function1<Continuation<Object>, Object> $request;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ECRequestManager$executeRequest$job$1(Function1<? super Continuation<Object>, ? extends Object> function1, CompletableDeferred<Object> completableDeferred, Continuation<? super ECRequestManager$executeRequest$job$1> continuation) {
        super(2, continuation);
        this.$request = function1;
        this.$newDeferred = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECRequestManager$executeRequest$job$1(this.$request, this.$newDeferred, continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<Object>, Object> function1 = this.$request;
                this.label = 1;
                obj = function1.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$newDeferred.complete(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.t.ECRequestManager$executeRequest$job$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            this.$newDeferred.completeExceptionally(e);
        }
        return Unit.INSTANCE;
    }
}
