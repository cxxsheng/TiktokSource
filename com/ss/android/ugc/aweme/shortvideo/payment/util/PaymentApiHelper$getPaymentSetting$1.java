package com.ss.android.ugc.aweme.shortvideo.payment.util;

import androidx.core.view.MotionEventCompat;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingAPI;
import com.ss.android.ugc.aweme.shortvideo.payment.model.AuthorSettingData;
import com.ss.android.ugc.aweme.shortvideo.payment.model.QueryAuthorSettingsResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.Result;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentApiHelper$getPaymentSetting$1", f = "PaymentApiHelper.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_2}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentApiHelper$getPaymentSetting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $onFailure;
    public final /* synthetic */ Function1<AuthorSettingData, Unit> $onSuccess;
    public final /* synthetic */ String $settingKeys;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PaymentApiHelper$getPaymentSetting$1(String str, Function1<? super AuthorSettingData, Unit> function1, Function0<Unit> function0, Continuation<? super PaymentApiHelper$getPaymentSetting$1> continuation) {
        super(2, continuation);
        this.$settingKeys = str;
        this.$onSuccess = function1;
        this.$onFailure = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentApiHelper$getPaymentSetting$1(this.$settingKeys, this.$onSuccess, this.$onFailure, continuation);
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
            Flow flowLIZIZ = PaymentSettingAPI.LIZIZ(this.$settingKeys);
            final Function1<AuthorSettingData, Unit> function1 = this.$onSuccess;
            final Function0<Unit> function0 = this.$onFailure;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentApiHelper$getPaymentSetting$1.1

                @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentApiHelper$getPaymentSetting$1$1$1", f = "PaymentApiHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentApiHelper$getPaymentSetting$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C03731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ AuthorSettingData $data;
                    public final /* synthetic */ Function1<AuthorSettingData, Unit> $onSuccess;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C03731(Function1<? super AuthorSettingData, Unit> function1, AuthorSettingData authorSettingData, Continuation<? super C03731> continuation) {
                        super(2, continuation);
                        this.$onSuccess = function1;
                        this.$data = authorSettingData;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C03731(this.$onSuccess, this.$data, continuation);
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
                            this.$onSuccess.invoke(this.$data);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentApiHelper$getPaymentSetting$1$1$2", f = "PaymentApiHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentApiHelper$getPaymentSetting$1$1$2, reason: invalid class name */
                public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ Function0<Unit> $onFailure;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.$onFailure = function0;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass2(this.$onFailure, continuation);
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
                            this.$onFailure.invoke();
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
                        QueryAuthorSettingsResponse queryAuthorSettingsResponse = (QueryAuthorSettingsResponse) objM1875unboximpl;
                        if (queryAuthorSettingsResponse == null) {
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new PaymentApiHelper$getPaymentSetting$1$1$response$1$1(function1, null), continuation);
                            if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objWithContext;
                            }
                            return Unit.INSTANCE;
                        }
                        Object objWithContext2 = BuildersKt.withContext(Dispatchers.getMain(), new C03731(function1, (AuthorSettingData) GsonProtectorUtils.fromJson(GsonUtil.getGson(), queryAuthorSettingsResponse.getData(), AuthorSettingData.class), null), continuation);
                        if (objWithContext2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objWithContext2;
                        }
                        return Unit.INSTANCE;
                    }
                    Object objWithContext3 = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(function0, null), continuation);
                    if (objWithContext3 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objWithContext3;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowLIZIZ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
