package com.ss.android.ugc.aweme.payment.ability;

import X.C1695330u6q;
import X.C1695380u6v;
import X.C1CZL;
import X.C1CZN;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.IPaymentInnerService;
import com.ss.android.ugc.aweme.payment.model.DeliveryResponse;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.push.BuildConfig;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PaymentPaidUnlockAbilityProvider implements IPaymentAbilityProvider {
    public static PaymentPaidUnlockAbilityProvider LIZJ() {
        return new PaymentPaidUnlockAbilityProvider();
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final Pair<Class<? extends C1CZL>, C1CZL> LIZ() {
        return new Pair<>(C1CZN.class, new C1CZN() { // from class: X.1CZa
            public C1695330u6q LIZ;
            public C909680Zff LIZIZ;
            public IPaymentInnerService LIZJ;
            public InterfaceC2236631CZe LIZLLL;

            @Override // X.C1CZL
            public final void LIZ() {
            }

            @Override // X.C1CZL
            public final void LJFF() {
            }

            @Override // X.C1CZL
            public final void LJII() {
            }

            @Override // X.C1CZL
            public final void LJIIL(float f, long j) {
            }

            @Override // X.C1CZL
            public final void onShow() {
            }

            @Override // X.C1CZL
            public final void onHide() {
                ALog.i(LJIJJLI(), "onHide");
            }

            @Override // X.C1CZL
            public final void release() {
                ALog.i(LJIJJLI(), BuildConfig.BUILD_TYPE);
            }

            {
                Integer num;
                C1695330u6q c1695330u6q = this.LIZ;
                if (c1695330u6q != null && (num = c1695330u6q.LIZLLL) != null) {
                    num.intValue();
                }
                QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "PaymentPaidUnlockAbility_<init>_handler");
            }

            public final String LJIJJLI() {
                String str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PaymentPaidUnlockAbility[");
                sb.append(hashCode());
                sb.append("][");
                C1695330u6q c1695330u6q = this.LIZ;
                Integer num = null;
                if (c1695330u6q != null) {
                    str = c1695330u6q.LIZ;
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append("][");
                C1695330u6q c1695330u6q2 = this.LIZ;
                if (c1695330u6q2 != null) {
                    num = c1695330u6q2.LIZLLL;
                }
                sb.append(num);
                sb.append(']');
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1CZN
            public final void LIZJ(C1695330u6q paymentData) {
                Intrinsics.checkNotNullParameter(paymentData, "paymentData");
                ALog.i(LJIJJLI(), "updateNewData");
                C909680Zff c909680Zff = this.LIZIZ;
                if (c909680Zff != null) {
                    C909680Zff.LIZIZ(c909680Zff, new C1CZW());
                }
                InterfaceC2236631CZe interfaceC2236631CZe = this.LIZLLL;
                if (interfaceC2236631CZe != null) {
                    interfaceC2236631CZe.LJIILJJIL(paymentData);
                }
            }

            @Override // X.C1CZL
            public final void LJIIJ(C1CZZ paymentDataProvider) {
                Integer num;
                C1695420u6z c1695420u6z;
                Integer num2;
                Intrinsics.checkNotNullParameter(paymentDataProvider, "paymentDataProvider");
                this.LIZ = paymentDataProvider.LIZ;
                paymentDataProvider.LIZIZ.get();
                this.LIZIZ = paymentDataProvider.LIZJ;
                this.LIZLLL = paymentDataProvider.LJ;
                this.LIZJ = paymentDataProvider.LIZLLL;
                C1695330u6q c1695330u6q = this.LIZ;
                if (c1695330u6q != null && (c1695420u6z = c1695330u6q.LJI) != null && (num2 = c1695420u6z.LIZJ) != null) {
                    num2.intValue();
                }
                C1695330u6q c1695330u6q2 = this.LIZ;
                if (c1695330u6q2 != null && (num = c1695330u6q2.LIZLLL) != null) {
                    num.intValue();
                }
            }

            @Override // X.C1CZN
            public final void LJ(DeliveryResponse deliveryResponse) {
                InterfaceC2236631CZe interfaceC2236631CZe;
                Intrinsics.checkNotNullParameter(deliveryResponse, "deliveryResponse");
                if (deliveryResponse.LIZ == DeliveryResponse.PayStatus.SUCCESS.getType()) {
                    String strLJIJJLI = LJIJJLI();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pay_code = ");
                    sb.append(this);
                    ALog.i(strLJIJJLI, StringBuilderCache.release(sb));
                    C909680Zff c909680Zff = this.LIZIZ;
                    if (c909680Zff != null) {
                        C909680Zff.LIZIZ(c909680Zff, new C1CZW());
                    }
                    C1695330u6q c1695330u6q = this.LIZ;
                    if (c1695330u6q != null && (interfaceC2236631CZe = this.LIZLLL) != null) {
                        interfaceC2236631CZe.LJIILJJIL(c1695330u6q);
                        return;
                    }
                    return;
                }
                String strLJIJJLI2 = LJIJJLI();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pay_code = ");
                sb2.append(this);
                ALog.i(strLJIJJLI2, StringBuilderCache.release(sb2));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final boolean LIZIZ(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        C1695380u6v c1695380u6v = paymentData.LJII;
        if (c1695380u6v == null || c1695380u6v.LIZ) {
            return false;
        }
        return true;
    }
}
