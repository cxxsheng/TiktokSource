package com.ss.android.ugc.aweme.payment.service;

import X.C1695540u7B;
import X.C2237021CaH;
import X.C2237031CaI;
import X.C2237041CaJ;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.payment.experiment.LongVideoAdUISetting;
import com.ss.android.ugc.aweme.payment.inject.IPaymentInjectSettingService;
import com.ss.android.ugc.aweme.payment.util.RecordScreenTestSetting;
import com.ss.android.ugc.aweme.payment.util.TraceMonitorConfigSetting;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes28.dex */
public final class PaymentInjectSettingService implements IPaymentInjectSettingService {
    public static volatile PaymentInjectSettingService LIZ;

    public static PaymentInjectSettingService LJ() {
        if (LIZ == null) {
            synchronized (PaymentInjectSettingService.class) {
                if (LIZ == null) {
                    LIZ = new PaymentInjectSettingService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.inject.IPaymentInjectSettingService
    public final boolean LIZ() {
        return RecordScreenTestSetting.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.payment.inject.IPaymentInjectSettingService
    public final int LIZJ() {
        C1695540u7B c1695540u7BLIZ = LongVideoAdUISetting.LIZ();
        if (c1695540u7BLIZ != null) {
            return c1695540u7BLIZ.LJFF();
        }
        return 5;
    }

    public static IPaymentInjectSettingService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentInjectSettingService.class, false);
        if (serviceFromMap != null) {
            return (IPaymentInjectSettingService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.payment.inject.IPaymentInjectSettingService
    public final C2237021CaH LIZIZ() {
        TraceMonitorConfigSetting.LIZ.getClass();
        C2237021CaH c2237021CaH = (C2237021CaH) TraceMonitorConfigSetting.LIZJ.getValue();
        if (c2237021CaH == null) {
            return new C2237021CaH(true, new C2237031CaI(0, 0), new C2237041CaJ(3, 81920), 30, CollectionsKt__CollectionsKt.emptyList(), 1, 40960, true, true);
        }
        return c2237021CaH;
    }
}
