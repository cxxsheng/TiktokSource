package com.bytedance.ies.cutsame.prepare;

import X.C1098950eaw;
import X.C757760ThD;
import android.content.Context;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.cutsame.prepare.ResizeMediaHelper$startResize$1", f = "ResizeMediaHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ResizeMediaHelper$startResize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ List<C757760ThD> $list;
    public final /* synthetic */ Function1<PrepareFailureMessage, Unit> $onFail;
    public final /* synthetic */ Function0<Unit> $onSuccess;
    public final /* synthetic */ Function0<Unit> $singleDoneCallback;
    public final /* synthetic */ Function1<Float, Unit> $singleProgressCallback;
    public int label;
    public final /* synthetic */ C1098950eaw this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ResizeMediaHelper$startResize$1(C1098950eaw c1098950eaw, Context context, List<C757760ThD> list, Function1<? super Float, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, Function1<? super PrepareFailureMessage, Unit> function12, Continuation<? super ResizeMediaHelper$startResize$1> continuation) {
        super(2, continuation);
        this.this$0 = c1098950eaw;
        this.$context = context;
        this.$list = list;
        this.$singleProgressCallback = function1;
        this.$singleDoneCallback = function0;
        this.$onSuccess = function02;
        this.$onFail = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResizeMediaHelper$startResize$1(this.this$0, this.$context, this.$list, this.$singleProgressCallback, this.$singleDoneCallback, this.$onSuccess, this.$onFail, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LIZIZ(this.$context, this.$list, 0, this.$singleProgressCallback, this.$singleDoneCallback, this.$onSuccess, this.$onFail);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
