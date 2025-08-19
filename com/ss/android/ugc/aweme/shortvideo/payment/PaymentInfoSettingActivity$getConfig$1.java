package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C1389190m94;
import X.C1389250m9A;
import X.C1389260m9B;
import X.C729790SdC;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$getConfig$1", f = "PaymentInfoSettingActivity.kt", i = {}, l = {639}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentInfoSettingActivity$getConfig$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PaymentInfoSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentInfoSettingActivity$getConfig$1(PaymentInfoSettingActivity paymentInfoSettingActivity, Continuation<? super PaymentInfoSettingActivity$getConfig$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentInfoSettingActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentInfoSettingActivity$getConfig$1(this.this$0, continuation);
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
            Lazy lazy = PaymentSettingAPI.LIZ;
            Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flow(new PaymentSettingAPI$getConfig$1(null)), new PaymentSettingAPI$getConfig$2(null));
            final PaymentInfoSettingActivity paymentInfoSettingActivity = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$getConfig$1.1

                @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$getConfig$1$1$1", f = "PaymentInfoSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$getConfig$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes24.dex */
                public static final class C03701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ C1389250m9A $value;
                    public int label;
                    public final /* synthetic */ PaymentInfoSettingActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03701(C1389250m9A c1389250m9A, PaymentInfoSettingActivity paymentInfoSettingActivity, Continuation<? super C03701> continuation) {
                        super(2, continuation);
                        this.$value = c1389250m9A;
                        this.this$0 = paymentInfoSettingActivity;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C03701(this.$value, this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        long jIntValue;
                        Integer numLIZIZ;
                        List<C729790SdC> listLIZ;
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            List<Long> listLIZLLL = this.$value.LIZLLL();
                            if (listLIZLLL != null) {
                                this.this$0.j4().i.postValue(listLIZLLL);
                            }
                            List<Integer> listLJ = this.$value.LJ();
                            if (listLJ != null) {
                                this.this$0.j4().n.postValue(listLJ);
                            }
                            this.this$0.j4().v = this.$value.LIZJ();
                            this.this$0.j4().w = this.$value.LIZIZ();
                            String strLIZ = this.$value.LIZ();
                            if (strLIZ != null) {
                                PaymentInfoSettingActivity paymentInfoSettingActivity = this.this$0;
                                AhaUtil.Companion.getClass();
                                C1389260m9B c1389260m9B = (C1389260m9B) Json.INSTANCE.fromJson(strLIZ, C1389260m9B.class);
                                if (paymentInfoSettingActivity.j4().x == -1 || paymentInfoSettingActivity.j4().r == TrialTimeType.CLOSE) {
                                    C1389190m94 c1389190m94J4 = paymentInfoSettingActivity.j4();
                                    if (c1389260m9B != null && (numLIZIZ = c1389260m9B.LIZIZ()) != null) {
                                        jIntValue = numLIZIZ.intValue();
                                    } else {
                                        jIntValue = 0;
                                    }
                                    c1389190m94J4.x = jIntValue;
                                }
                                if (paymentInfoSettingActivity.j4().y == -1 || paymentInfoSettingActivity.j4().r == TrialTimeType.CLOSE) {
                                    C729790SdC c729790SdC = null;
                                    if (c1389260m9B != null && (listLIZ = c1389260m9B.LIZ()) != null) {
                                        Iterator<T> it = listLIZ.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            T next = it.next();
                                            C729790SdC c729790SdC2 = (C729790SdC) next;
                                            int iLIZIZ = c729790SdC2.LIZIZ();
                                            int iLIZ = c729790SdC2.LIZ();
                                            long j = paymentInfoSettingActivity.j4().f3302t / 1000;
                                            if (iLIZIZ <= j && j <= iLIZ) {
                                                c729790SdC = next;
                                                break;
                                            }
                                        }
                                        if (c729790SdC != null) {
                                            paymentInfoSettingActivity.j4().y = r6.LIZLLL() * 1000;
                                        }
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                    Result result = (Result) obj2;
                    if (Result.m1873isSuccessimpl(result.m1875unboximpl())) {
                        Object objM1875unboximpl = result.m1875unboximpl();
                        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
                            objM1875unboximpl = null;
                        }
                        C1389250m9A c1389250m9A = (C1389250m9A) objM1875unboximpl;
                        if (c1389250m9A == null) {
                            return Unit.INSTANCE;
                        }
                        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C03701(c1389250m9A, paymentInfoSettingActivity, null), continuation);
                        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objWithContext;
                        }
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
