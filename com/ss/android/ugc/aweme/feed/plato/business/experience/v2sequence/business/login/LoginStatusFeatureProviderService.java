package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.login;

import X.AbstractC8145030a;
import X.C03XH;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes12.dex */
public final class LoginStatusFeatureProviderService implements GlobalFeatureProviderService {
    public static volatile LoginStatusFeatureProviderService LIZIZ;

    public static LoginStatusFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LoginStatusFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LoginStatusFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        C03XH c03xh = C03XH.c;
        c03xh.getClass();
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(C03XH.d, c03xh));
    }
}
