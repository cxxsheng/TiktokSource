package com.ss.android.ugc.aweme.payment.repurchase;

import X.AnonymousClass0994;
import X.AnonymousClass0998;
import X.C099A;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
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
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM$orderBuyPanel$2", f = "RePurchaseVM.kt", i = {0}, l = {234, 244}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes45.dex */
public final class RePurchaseVM$orderBuyPanel$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $extraParam;
    public final /* synthetic */ Function1<String, Unit> $onFailed;
    public final /* synthetic */ AnonymousClass0994 $orderPriceInfo;
    public final /* synthetic */ List<C099A> $productList;
    public final /* synthetic */ AnonymousClass0998 $repurchaseInfo;
    public final /* synthetic */ Aweme $requestAweme;
    public final /* synthetic */ int $requestCount;
    public final /* synthetic */ int $requestHash;
    public final /* synthetic */ List<String> $selectedCouponInfo;
    public long J$0;
    public int label;
    public final /* synthetic */ RePurchaseVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RePurchaseVM$orderBuyPanel$2(List<C099A> list, AnonymousClass0994 anonymousClass0994, List<String> list2, String str, AnonymousClass0998 anonymousClass0998, RePurchaseVM rePurchaseVM, Aweme aweme, int i, int i2, Function1<? super String, Unit> function1, Continuation<? super RePurchaseVM$orderBuyPanel$2> continuation) {
        super(2, continuation);
        this.$productList = list;
        this.$orderPriceInfo = anonymousClass0994;
        this.$selectedCouponInfo = list2;
        this.$extraParam = str;
        this.$repurchaseInfo = anonymousClass0998;
        this.this$0 = rePurchaseVM;
        this.$requestAweme = aweme;
        this.$requestHash = i;
        this.$requestCount = i2;
        this.$onFailed = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RePurchaseVM$orderBuyPanel$2(this.$productList, this.$orderPriceInfo, this.$selectedCouponInfo, this.$extraParam, this.$repurchaseInfo, this.this$0, this.$requestAweme, this.$requestHash, this.$requestCount, this.$onFailed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final long jCurrentTimeMillis;
        Object objLJ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLJ);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            ResultKt.throwOnFailure(objLJ);
        } else {
            ResultKt.throwOnFailure(objLJ);
            jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = RePurchaseRequest.LIZ;
            List<C099A> list = this.$productList;
            AnonymousClass0994 anonymousClass0994 = this.$orderPriceInfo;
            List<String> list2 = this.$selectedCouponInfo;
            String str = this.$extraParam;
            String str2 = this.$repurchaseInfo.LJ;
            Integer numBoxInt = Boxing.boxInt(1);
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            objLJ = RePurchaseRequest.LJ(list, anonymousClass0994, list2, str, str2, numBoxInt);
            if (objLJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final Flow flow = (Flow) objLJ;
        final RePurchaseVM rePurchaseVM = this.this$0;
        final Aweme aweme = this.$requestAweme;
        final int i2 = this.$requestHash;
        final int i3 = this.$requestCount;
        final Function1<String, Unit> function1 = this.$onFailed;
        FlowCollector flowCollector = new FlowCollector() { // from class: X.0990
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                Object objAl1 = rePurchaseVM.al1(aweme, ((Result) obj2).m1875unboximpl(), flow, i2, i3, jCurrentTimeMillis, function1, continuation);
                if (objAl1 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objAl1;
                }
                return Unit.INSTANCE;
            }
        };
        this.label = 2;
        if (flow.collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
