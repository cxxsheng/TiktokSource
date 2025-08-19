package com.ss.android.ugc.aweme.longervideo.landscape.download;

import X.AnonymousClass0921;
import X.C19NP;
import X.InterfaceC23483091y;
import com.ss.android.ugc.aweme.longervideo.IXiGuaGuideService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class XiGuaGuideService implements IXiGuaGuideService {
    public static volatile XiGuaGuideService LIZIZ;

    public static XiGuaGuideService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (XiGuaGuideService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new XiGuaGuideService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.IXiGuaGuideService
    public final InterfaceC23483091y LIZ(AnonymousClass0921 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return new C19NP(builder);
    }
}
