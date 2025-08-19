package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C748050TFw;
import Y.ACListenerS4S0300000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.DateUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$checkGuideHintView$1", f = "PaymentInfoSettingActivity.kt", i = {0}, l = {708}, m = "invokeSuspend", n = {"showTimes"}, s = {"I$0"})
/* loaded from: classes45.dex */
public final class PaymentInfoSettingActivity$checkGuideHintView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $limitTimes;
    public int I$0;
    public int label;
    public final /* synthetic */ PaymentInfoSettingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentInfoSettingActivity$checkGuideHintView$1(PaymentInfoSettingActivity paymentInfoSettingActivity, int i, Continuation<? super PaymentInfoSettingActivity$checkGuideHintView$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentInfoSettingActivity;
        this.$limitTimes = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentInfoSettingActivity$checkGuideHintView$1(this.this$0, this.$limitTimes, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$checkGuideHintView$1$1", f = "PaymentInfoSettingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity$checkGuideHintView$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ PaymentInfoSettingActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PaymentInfoSettingActivity paymentInfoSettingActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = paymentInfoSettingActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                View viewFindViewById = this.this$0.findViewById(R.id.s77);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                View viewFindViewById2 = this.this$0.findViewById(R.id.s78);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                ViewExtensionsKt.LJIIIIZZ(viewFindViewById);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS4S0300000_2(viewFindViewById2, viewFindViewById, this.this$0, 149));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                i = this.I$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.j4().l) {
                return Unit.INSTANCE;
            }
            C748050TFw c748050TFw = C748050TFw.LIZ;
            Keva keva = C748050TFw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.this$0.g);
            sb.append("-PAYMENT_HINT_SHOW_TIMES");
            i = keva.getInt(StringBuilderCache.release(sb), 0);
            if (i < this.$limitTimes) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.this$0.g);
                sb2.append("-PAYMENT_HINTPAYMENT_HINT_SHOW_TIMESTAMP_SHOW_TIMES");
                if (DateUtils.LJFF(keva.getLong(StringBuilderCache.release(sb2), 0L))) {
                    Boxing.boxInt(0);
                } else {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                    this.I$0 = i;
                    this.label = 1;
                    if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                Boxing.boxInt(0);
            }
            return Unit.INSTANCE;
        }
        C748050TFw c748050TFw2 = C748050TFw.LIZ;
        Keva keva2 = C748050TFw.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.this$0.g);
        sb3.append("-PAYMENT_HINTPAYMENT_HINT_SHOW_TIMESTAMP_SHOW_TIMES");
        keva2.storeLong(StringBuilderCache.release(sb3), System.currentTimeMillis());
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.this$0.g);
        sb4.append("-PAYMENT_HINT_SHOW_TIMES");
        keva2.storeInt(StringBuilderCache.release(sb4), i + 1);
        return Unit.INSTANCE;
    }
}
