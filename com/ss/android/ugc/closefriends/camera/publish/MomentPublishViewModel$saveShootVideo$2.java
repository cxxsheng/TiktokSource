package com.ss.android.ugc.closefriends.camera.publish;

import X.C1770950w4o;
import android.content.Context;
import com.ss.android.ugc.closefriends.camera.utils.CloseUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel$saveShootVideo$2", f = "MomentPublishViewModel.kt", i = {}, l = {746}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MomentPublishViewModel$saveShootVideo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C1770950w4o $fileHandler;
    public final /* synthetic */ Function1<Boolean, Unit> $onSave;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MomentPublishViewModel$saveShootVideo$2(C1770950w4o c1770950w4o, Function1<? super Boolean, Unit> function1, Context context, Continuation<? super MomentPublishViewModel$saveShootVideo$2> continuation) {
        super(2, continuation);
        this.$fileHandler = c1770950w4o;
        this.$onSave = function1;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentPublishViewModel$saveShootVideo$2(this.$fileHandler, this.$onSave, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            Flow<String> flowLIZIZ = this.$fileHandler.LIZIZ();
            this.label = 1;
            obj = FlowKt.firstOrNull(flowLIZIZ, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        if (str == null) {
            Function1<Boolean, Unit> function1 = this.$onSave;
            if (function1 != null) {
                function1.invoke(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }
        CloseUtils.LJII(this.$context, str, true, this.$onSave);
        return Unit.INSTANCE;
    }
}
