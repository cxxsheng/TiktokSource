package com.ss.android.ugc.aweme.im.sdk.single;

import X.C378740EmL;
import X.C381040Eq3;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS79S0110000_8;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.single.IMUserLabelManager$fetchUserLabelInner$resultList$2$1", f = "IMUserLabelManager.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IMUserLabelManager$fetchUserLabelInner$resultList$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $secUids;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMUserLabelManager$fetchUserLabelInner$resultList$2$1(List<String> list, Continuation<? super IMUserLabelManager$fetchUserLabelInner$resultList$2$1> continuation) {
        super(2, continuation);
        this.$secUids = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IMUserLabelManager$fetchUserLabelInner$resultList$2$1(this.$secUids, continuation);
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
            IMContactAdaptDataLayer iMContactAdaptDataLayer = IMContactAdaptDataLayer.LIZ;
            C378740EmL c378740EmLLIZ = C381040Eq3.LIZ(new ALambdaS79S0110000_8((List) this.$secUids, (List<String>) true, true));
            this.label = 1;
            if (iMContactAdaptDataLayer.LIZJ(c378740EmLLIZ, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
