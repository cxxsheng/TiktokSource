package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C0TF3;
import X.C0TGO;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentChargePermissionResponse;
import com.ss.android.ugc.aweme.shortvideo.payment.util.PaymentApiHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.HashMap;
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
import kotlin.jvm.internal.ALambdaS110S0201000_18;
import kotlin.jvm.internal.ALambdaS96S0400000_18;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingPageRouter$getPermissionInfo$1", f = "PaymentSettingPageRouter.kt", i = {}, l = {290}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PaymentSettingPageRouter$getPermissionInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ HashMap<String, String> $mobParams;
    public final /* synthetic */ BaseShortVideoContext $model;
    public final /* synthetic */ int $videoType;
    public int label;
    public final /* synthetic */ C0TGO this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentSettingPageRouter$getPermissionInfo$1(int i, C0TGO c0tgo, BaseShortVideoContext baseShortVideoContext, HashMap<String, String> map, Continuation<? super PaymentSettingPageRouter$getPermissionInfo$1> continuation) {
        super(2, continuation);
        this.$videoType = i;
        this.this$0 = c0tgo;
        this.$model = baseShortVideoContext;
        this.$mobParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentSettingPageRouter$getPermissionInfo$1(this.$videoType, this.this$0, this.$model, this.$mobParams, continuation);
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
            Flow flowLIZJ = PaymentSettingAPI.LIZJ(this.$videoType);
            final C0TGO c0tgo = this.this$0;
            final int i2 = this.$videoType;
            final BaseShortVideoContext baseShortVideoContext = this.$model;
            final HashMap<String, String> map = this.$mobParams;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingPageRouter$getPermissionInfo$1.1

                @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingPageRouter$getPermissionInfo$1$1$1", f = "PaymentSettingPageRouter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingPageRouter$getPermissionInfo$1$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C03721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ PaymentChargePermissionResponse $response;
                    public final /* synthetic */ int $videoType;
                    public int label;
                    public final /* synthetic */ C0TGO this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03721(C0TGO c0tgo, int i, PaymentChargePermissionResponse paymentChargePermissionResponse, Continuation<? super C03721> continuation) {
                        super(2, continuation);
                        this.this$0 = c0tgo;
                        this.$videoType = i;
                        this.$response = paymentChargePermissionResponse;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C03721(this.this$0, this.$videoType, this.$response, continuation);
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
                            CreativeStyleToastFactory.LIZLLL(this.this$0.LIZ, "网络错误，请重试", CreativeStyleToastFactory.ToastScene.PUBLISH);
                            C0TF3 c0tf3 = this.this$0.LJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getPermissionInfo videoType =");
                            sb.append(this.$videoType);
                            sb.append(", net_error fail, status_code=");
                            sb.append(this.$response.status_code);
                            c0tf3.LIZ(StringBuilderCache.release(sb));
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingPageRouter$getPermissionInfo$1$1$4", f = "PaymentSettingPageRouter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingPageRouter$getPermissionInfo$1$1$4, reason: invalid class name */
                public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ Object $it;
                    public final /* synthetic */ int $videoType;
                    public int label;
                    public final /* synthetic */ C0TGO this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(C0TGO c0tgo, int i, Object obj, Continuation<? super AnonymousClass4> continuation) {
                        super(2, continuation);
                        this.this$0 = c0tgo;
                        this.$videoType = i;
                        this.$it = obj;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass4(this.this$0, this.$videoType, this.$it, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        String message;
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            CreativeStyleToastFactory.LIZLLL(this.this$0.LIZ, "网络错误，请重试", CreativeStyleToastFactory.ToastScene.PUBLISH);
                            C0TF3 c0tf3 = this.this$0.LJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getPermissionInfo videoType =");
                            sb.append(this.$videoType);
                            sb.append(", net_error fail, e=");
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(this.$it);
                            if (thM1869exceptionOrNullimpl != null) {
                                message = thM1869exceptionOrNullimpl.getMessage();
                            } else {
                                message = null;
                            }
                            sb.append(message);
                            c0tf3.LIZ(StringBuilderCache.release(sb));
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
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new PaymentSettingPageRouter$getPermissionInfo$1$1$response$1$1(c0tgo, i2, null), continuation);
                            if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objWithContext;
                            }
                            return Unit.INSTANCE;
                        }
                        if (paymentChargePermissionResponse.status_code != 0) {
                            Object objWithContext2 = BuildersKt.withContext(Dispatchers.getMain(), new C03721(c0tgo, i2, paymentChargePermissionResponse, null), continuation);
                            if (objWithContext2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objWithContext2;
                            }
                            return Unit.INSTANCE;
                        }
                        Keva keva = PaymentApiHelper.LIZ;
                        PaymentApiHelper.LIZ(new ALambdaS96S0400000_18(c0tgo, (C0TGO) paymentChargePermissionResponse, (PaymentChargePermissionResponse) baseShortVideoContext, (BaseShortVideoContext) map, (HashMap<String, String>) 4), new ALambdaS110S0201000_18(c0tgo, i2, paymentChargePermissionResponse, 0));
                        return Unit.INSTANCE;
                    }
                    Object objWithContext3 = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass4(c0tgo, i2, result.m1875unboximpl(), null), continuation);
                    if (objWithContext3 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objWithContext3;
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
