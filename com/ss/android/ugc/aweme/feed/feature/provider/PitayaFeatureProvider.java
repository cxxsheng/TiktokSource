package com.ss.android.ugc.aweme.feed.feature.provider;

import X.C030B;
import X.C030E;
import X.InterfaceC803402yD;
import com.ss.android.ugc.aweme.feed.experiment.PitayaFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.PitayaFeatureGetOpt;
import com.ss.android.ugc.aweme.feed.service.IFeatureProviderService;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PitayaFeatureProvider implements IFeatureProviderService {
    public static volatile PitayaFeatureProvider LIZIZ;

    public static PitayaFeatureProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (PitayaFeatureProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PitayaFeatureProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeatureProviderService
    public final Collection<C030B> LIZ() {
        C030E[] c030eArr = PitayaFeatureProviderConfig.LIZ;
        C030E[] c030eArr2 = (C030E[]) PitayaFeatureProviderConfig.LIZIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (final C030E c030e : c030eArr2) {
            arrayList.add(new C030B(c030e.LIZLLL(), new InterfaceC803402yD() { // from class: X.030F
                @Override // X.InterfaceC803402yD
                public final Object LIZ(String name, C02FP c02fp) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Lazy lazy = PitayaFeatureGetOpt.LIZ;
                    return PitayaFeatureGetOpt.LIZ(c030e.LIZ(), c030e.LIZIZ());
                }
            }));
        }
        return arrayList;
    }
}
