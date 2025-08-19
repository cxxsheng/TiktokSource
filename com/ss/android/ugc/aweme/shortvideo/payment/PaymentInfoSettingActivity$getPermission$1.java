package com.ss.android.ugc.aweme.shortvideo.payment;

import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PaymentTipsEnable;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$getPermission$1", f = "PaymentInfoSettingActivity.kt", i = {}, l = {1173}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentInfoSettingActivity$getPermission$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $fromInit;
    public final /* synthetic */ boolean $jump;
    public final /* synthetic */ int $type;
    public int label;
    public final /* synthetic */ PaymentInfoSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentInfoSettingActivity$getPermission$1(PaymentInfoSettingActivity paymentInfoSettingActivity, boolean z, int i, boolean z2, Continuation<? super PaymentInfoSettingActivity$getPermission$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentInfoSettingActivity;
        this.$fromInit = z;
        this.$type = i;
        this.$jump = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentInfoSettingActivity$getPermission$1(this.this$0, this.$fromInit, this.$type, this.$jump, continuation);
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
            Flow flowLIZJ = PaymentSettingAPI.LIZJ(0);
            final PaymentInfoSettingActivity paymentInfoSettingActivity = this.this$0;
            final boolean z = this.$fromInit;
            final int i2 = this.$type;
            final boolean z2 = this.$jump;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$getPermission$1.1

                @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$getPermission$1$1$1", f = "PaymentInfoSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$getPermission$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C03711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ boolean $fromInit;
                    public final /* synthetic */ boolean $jump;
                    public final /* synthetic */ PaymentChargePermissionResponse $response;
                    public final /* synthetic */ int $type;
                    public int label;
                    public final /* synthetic */ PaymentInfoSettingActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03711(boolean z, PaymentChargePermissionResponse paymentChargePermissionResponse, PaymentInfoSettingActivity paymentInfoSettingActivity, int i, boolean z2, Continuation<? super C03711> continuation) {
                        super(2, continuation);
                        this.$fromInit = z;
                        this.$response = paymentChargePermissionResponse;
                        this.this$0 = paymentInfoSettingActivity;
                        this.$type = i;
                        this.$jump = z2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C03711(this.$fromInit, this.$response, this.this$0, this.$type, this.$jump, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            if (this.$fromInit && PaymentTipsEnable.LIZ()) {
                                String helpSchema = this.$response.getHelpSchema();
                                if (helpSchema != null) {
                                    PaymentInfoSettingActivity paymentInfoSettingActivity = this.this$0;
                                    boolean z = this.$jump;
                                    if (helpSchema.length() != 0) {
                                        paymentInfoSettingActivity.n = helpSchema;
                                        if (z) {
                                            SmartRouter.buildRoute(paymentInfoSettingActivity, helpSchema).open();
                                        }
                                    }
                                }
                            } else {
                                this.this$0.n4(this.$response, this.$type);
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
                        PaymentChargePermissionResponse paymentChargePermissionResponse = (PaymentChargePermissionResponse) objM1875unboximpl;
                        if (paymentChargePermissionResponse == null) {
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new PaymentInfoSettingActivity$getPermission$1$1$response$1$1(paymentInfoSettingActivity, null), continuation);
                            if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objWithContext;
                            }
                            return Unit.INSTANCE;
                        }
                        paymentInfoSettingActivity.j = paymentChargePermissionResponse;
                        Object objWithContext2 = BuildersKt.withContext(Dispatchers.getMain(), new C03711(z, paymentChargePermissionResponse, paymentInfoSettingActivity, i2, z2, null), continuation);
                        if (objWithContext2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objWithContext2;
                        }
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowLIZJ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
