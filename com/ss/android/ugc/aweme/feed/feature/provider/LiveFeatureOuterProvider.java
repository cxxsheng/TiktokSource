package com.ss.android.ugc.aweme.feed.feature.provider;

import X.C030B;
import X.C030D;
import X.InterfaceC803402yD;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.feed.experiment.LiveFeatureOuterProviderConfig;
import com.ss.android.ugc.aweme.feed.service.IFeatureProviderService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveFeatureOuterProvider implements IFeatureProviderService {
    public static volatile LiveFeatureOuterProvider LIZIZ;

    public static LiveFeatureOuterProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LiveFeatureOuterProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LiveFeatureOuterProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeatureProviderService
    public final Collection<C030B> LIZ() {
        ArrayList arrayList = new ArrayList();
        C030D[] c030dArr = LiveFeatureOuterProviderConfig.LIZ;
        for (final C030D c030d : (C030D[]) LiveFeatureOuterProviderConfig.LIZIZ.getValue()) {
            arrayList.add(new C030B(c030d.LIZJ(), new InterfaceC803402yD() { // from class: X.0Zgw
                @Override // X.InterfaceC803402yD
                public final Object LIZ(String name, C02FP c02fp) {
                    InterfaceC902890ZNk featureOuterService;
                    IFeatureService iFeatureServiceLIZ;
                    InterfaceC912590ZkM featureManager;
                    ConcurrentHashMap<String, Object> concurrentHashMapLJI;
                    Intrinsics.checkNotNullParameter(name, "name");
                    ILiveService liveService = TTLiveService.getLiveService();
                    if (liveService != null && (featureOuterService = liveService.getFeatureOuterService()) != null && (iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ()) != null && (featureManager = iFeatureServiceLIZ.getFeatureManager()) != null && (concurrentHashMapLJI = featureManager.LJI(false)) != null) {
                        return concurrentHashMapLJI.get(c030d.LIZ());
                    }
                    return null;
                }
            }));
        }
        return arrayList;
    }
}
