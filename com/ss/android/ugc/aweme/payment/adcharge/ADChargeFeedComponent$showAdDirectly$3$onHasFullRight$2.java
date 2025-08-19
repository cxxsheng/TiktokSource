package com.ss.android.ugc.aweme.payment.adcharge;

import X.C1694220u53;
import android.content.Context;
import com.ss.android.ugc.aweme.payment.monitor.PaymentMonitor;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$2", f = "ADChargeFeedComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, String> $mobParams;
    public final /* synthetic */ C1694220u53 $params;
    public int label;
    public final /* synthetic */ ADChargeFeedComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$2(ADChargeFeedComponent aDChargeFeedComponent, C1694220u53 c1694220u53, HashMap<String, String> map, Continuation<? super ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$2> continuation) {
        super(2, continuation);
        this.this$0 = aDChargeFeedComponent;
        this.$params = c1694220u53;
        this.$mobParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$2(this.this$0, this.$params, this.$mobParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Disposable disposable = PaymentMonitor.LIZ;
            Context context = this.this$0.getContext();
            if (context != null) {
                numBoxInt = Boxing.boxInt(context.hashCode());
            } else {
                numBoxInt = null;
            }
            PaymentMonitor.LJIJ(String.valueOf(numBoxInt), this.$params.LIZLLL, this.$mobParams);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
