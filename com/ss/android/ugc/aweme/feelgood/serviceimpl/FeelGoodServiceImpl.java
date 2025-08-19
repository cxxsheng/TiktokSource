package com.ss.android.ugc.aweme.feelgood.serviceimpl;

import X.C1214360hb5;
import X.C818840VxX;
import X.InterfaceC1214190hao;
import Y.ACallableS5S2100000_22;
import Y.AConsumerS113S0100000_26;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feelgood.service.FeelGoodService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS151S1100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeelGoodServiceImpl implements FeelGoodService {
    public static volatile FeelGoodServiceImpl LIZ;

    public static FeelGoodServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (FeelGoodServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeelGoodServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feelgood.service.FeelGoodService
    public final void LIZ() {
    }

    public FeelGoodServiceImpl() {
        C1214360hb5 c1214360hb5 = C818840VxX.LIZ;
        c1214360hb5.LIZ = new InterfaceC1214190hao() { // from class: X.0han
            @Override // X.InterfaceC1214190hao
            public final void LIZ(String url, Map headers, String body, C1214430hbC callback) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(body, "body");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Single.fromCallable(new ACallableS5S2100000_22(body, headers, url, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS113S0100000_26(new ALambdaS151S1100000_26(url, callback, 4), 24), new AConsumerS113S0100000_26(AFLambdaS356S0000000_4.get$arr$(326), 24));
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ADFeelGoodManager_setNetWorkService_mainHandler");
        c1214360hb5.LJ = transmitHandler;
    }

    public static FeelGoodService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(FeelGoodService.class, false);
        if (serviceFromMap != null) {
            return (FeelGoodService) serviceFromMap;
        }
        return LIZJ();
    }
}
