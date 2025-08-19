package com.ss.android.ugc.aweme.feed.feature.provider;

import X.C030A;
import X.C030B;
import X.InterfaceC803402yD;
import Y.AConsumerS89S0100000_1;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.service.IFeatureProviderService;
import java.util.Collection;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveFeatureProvider implements IFeatureProviderService {
    public static volatile LiveFeatureProvider LJ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public static LiveFeatureProvider LIZIZ() {
        if (LJ == null) {
            synchronized (LiveFeatureProvider.class) {
                if (LJ == null) {
                    LJ = new LiveFeatureProvider();
                }
            }
        }
        return LJ;
    }

    public LiveFeatureProvider() {
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS89S0100000_1(new ALambdaS885S0100000_1(this, 158), 9));
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeatureProviderService
    public final Collection<C030B> LIZ() {
        return C030A.LIZ(TuplesKt.to("session_duration", new InterfaceC803402yD() { // from class: X.03Gw
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                long jCurrentTimeMillis;
                long j;
                long j2;
                Long l;
                Integer num;
                Intrinsics.checkNotNullParameter(name, "name");
                if (c02fp != null && (num = c02fp.LIZ) != null && num.intValue() == 1) {
                    this.a.LIZLLL = System.currentTimeMillis();
                    j2 = 0;
                } else {
                    long j3 = this.a.LIZJ;
                    ILiveService liveService = TTLiveService.getLiveService();
                    long jLongValue = 2400000;
                    if (liveService != null && (l = (Long) liveService.getLiveSettingValue("live_last_app_background_duration_thresold", 2400000L)) != null) {
                        jLongValue = l.longValue();
                    }
                    if (j3 >= jLongValue) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        j = this.a.LIZIZ;
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        j = this.a.LIZLLL;
                    }
                    j2 = jCurrentTimeMillis - j;
                }
                return Long.valueOf(j2);
            }
        }));
    }
}
