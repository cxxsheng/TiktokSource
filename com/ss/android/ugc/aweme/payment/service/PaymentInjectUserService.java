package com.ss.android.ugc.aweme.payment.service;

import X.C0VL0;
import android.content.Context;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.payment.inject.IPaymentInjectUserService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaymentInjectUserService implements IPaymentInjectUserService {
    public static volatile PaymentInjectUserService LIZ;

    public static PaymentInjectUserService LIZIZ() {
        if (LIZ == null) {
            synchronized (PaymentInjectUserService.class) {
                if (LIZ == null) {
                    LIZ = new PaymentInjectUserService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.inject.IPaymentInjectUserService
    public final boolean isLogin() {
        return AccountProxyService.get().userService().isLogin();
    }

    @Override // com.ss.android.ugc.aweme.payment.inject.IPaymentInjectUserService
    public final void LIZ(Context context, final Function0 complete) {
        Intrinsics.checkNotNullParameter(complete, "complete");
        final ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        iLoginServiceLoginService.LJJJJJ(new C0VL0() { // from class: X.0u6J
            @Override // X.C0VL0
            public final void onStart() {
            }

            @Override // X.C0VL0
            public final void onComplete() {
                complete.invoke();
                iLoginServiceLoginService.LJJIJIL(this);
            }
        });
        AccountProxyService.showLogin(context, "compilation_detail", "click");
    }
}
