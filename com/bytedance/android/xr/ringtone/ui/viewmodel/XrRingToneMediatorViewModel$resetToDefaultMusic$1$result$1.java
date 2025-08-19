package com.bytedance.android.xr.ringtone.ui.viewmodel;

import X.C370510EXu;
import X.C533380KpB;
import com.bytedance.android.xr.ringtone.net.IXrRingToneApi;
import com.bytedance.android.xr.ringtone.net.data.response.XrRingToneBaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel$resetToDefaultMusic$1$result$1", f = "XrRingToneMediatorViewModel.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class XrRingToneMediatorViewModel$resetToDefaultMusic$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super XrRingToneBaseResponse>, Object> {
    public final /* synthetic */ C370510EXu $request;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneMediatorViewModel$resetToDefaultMusic$1$result$1(C370510EXu c370510EXu, Continuation<? super XrRingToneMediatorViewModel$resetToDefaultMusic$1$result$1> continuation) {
        super(2, continuation);
        this.$request = c370510EXu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrRingToneMediatorViewModel$resetToDefaultMusic$1$result$1(this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super XrRingToneBaseResponse> continuation) {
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
            IXrRingToneApi iXrRingToneApi = C533380KpB.LIZ;
            IXrRingToneApi iXrRingToneApi2 = C533380KpB.LIZ;
            C370510EXu c370510EXu = this.$request;
            this.label = 1;
            obj = iXrRingToneApi2.setRingTone(c370510EXu, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
