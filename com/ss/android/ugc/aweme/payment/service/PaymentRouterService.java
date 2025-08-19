package com.ss.android.ugc.aweme.payment.service;

import X.C1694440u5P;
import android.content.Context;
import com.bytedance.router.AbsOpenResultCallback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaymentRouterService;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaymentRouterService implements IPaymentRouterService {
    public static volatile PaymentRouterService LIZ;

    public static PaymentRouterService LIZJ() {
        if (LIZ == null) {
            synchronized (PaymentRouterService.class) {
                if (LIZ == null) {
                    LIZ = new PaymentRouterService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentRouterService
    public final void LIZ(Context context, String str, HashMap<String, String> map, HashMap<String, String> monitorExtra, Aweme aweme, AbsOpenResultCallback absOpenResultCallback, String str2) {
        Intrinsics.checkNotNullParameter(monitorExtra, "monitorExtra");
        C1694440u5P.LIZJ(context, str, map, monitorExtra, aweme, absOpenResultCallback, str2);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentRouterService
    public final String LIZIZ(Context context, AbsOpenResultCallback absOpenResultCallback, Aweme aweme, String str, String str2, HashMap map, HashMap monitorExtra, Map map2) {
        Intrinsics.checkNotNullParameter(monitorExtra, "monitorExtra");
        return C1694440u5P.LIZ(context, aweme, str, str2, map, monitorExtra, map2);
    }
}
