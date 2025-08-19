package com.bytedance.ies.cutsame.prepare;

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
import org.json.JSONException;

@DebugMetadata(c = "com.bytedance.ies.cutsame.prepare.ReverseVideoHelper$startReverse$1", f = "ReverseVideoHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ReverseVideoHelper$startReverse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ List<C757760ThD> $data;
    public final /* synthetic */ Function1<Boolean, Unit> $isSuccess;
    public final /* synthetic */ Function0<Unit> $onSingleDone;
    public final /* synthetic */ Function1<Float, Unit> $onSingleProgress;
    public int label;
    public final /* synthetic */ ReverseVideoHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReverseVideoHelper$startReverse$1(List<C757760ThD> list, ReverseVideoHelper reverseVideoHelper, Context context, Function1<? super Boolean, Unit> function1, Function1<? super Float, Unit> function12, Function0<Unit> function0, Continuation<? super ReverseVideoHelper$startReverse$1> continuation) {
        super(2, continuation);
        this.$data = list;
        this.this$0 = reverseVideoHelper;
        this.$context = context;
        this.$isSuccess = function1;
        this.$onSingleProgress = function12;
        this.$onSingleDone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReverseVideoHelper$startReverse$1(this.$data, this.this$0, this.$context, this.$isSuccess, this.$onSingleProgress, this.$onSingleDone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$data.isEmpty()) {
                this.this$0.LIZ(this.$context, this.$data, 0, this.$isSuccess, this.$onSingleProgress, this.$onSingleDone);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
