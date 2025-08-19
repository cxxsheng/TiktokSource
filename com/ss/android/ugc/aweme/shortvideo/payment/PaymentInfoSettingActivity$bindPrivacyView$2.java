package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C748050TFw;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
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
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$bindPrivacyView$2", f = "PaymentInfoSettingActivity.kt", i = {}, l = {1576}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PaymentInfoSettingActivity$bindPrivacyView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DuxCheckBox $checkBox;
    public int label;
    public final /* synthetic */ PaymentInfoSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentInfoSettingActivity$bindPrivacyView$2(PaymentInfoSettingActivity paymentInfoSettingActivity, DuxCheckBox duxCheckBox, Continuation<? super PaymentInfoSettingActivity$bindPrivacyView$2> continuation) {
        super(2, continuation);
        this.this$0 = paymentInfoSettingActivity;
        this.$checkBox = duxCheckBox;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentInfoSettingActivity$bindPrivacyView$2(this.this$0, this.$checkBox, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$bindPrivacyView$2$1", f = "PaymentInfoSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$bindPrivacyView$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ DuxCheckBox $checkBox;
        public int label;
        public final /* synthetic */ PaymentInfoSettingActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DuxCheckBox duxCheckBox, PaymentInfoSettingActivity paymentInfoSettingActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$checkBox = duxCheckBox;
            this.this$0 = paymentInfoSettingActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$checkBox, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$checkBox.setChecked(this.this$0.c);
                PaymentInfoSettingActivity paymentInfoSettingActivity = this.this$0;
                if (paymentInfoSettingActivity.c) {
                    i = 0;
                } else {
                    i = 2;
                }
                paymentInfoSettingActivity.f = i;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            PaymentInfoSettingActivity paymentInfoSettingActivity = this.this$0;
            C748050TFw c748050TFw = C748050TFw.LIZ;
            Keva keva = C748050TFw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.this$0.g);
            sb.append("-PAYMENT_SETTING_CHECKED_BEFORE");
            paymentInfoSettingActivity.c = keva.getBoolean(StringBuilderCache.release(sb), false);
            if (this.this$0.j4().l) {
                this.this$0.c = true;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$checkBox, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
