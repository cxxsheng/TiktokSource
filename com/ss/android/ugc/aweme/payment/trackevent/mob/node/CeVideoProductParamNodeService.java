package com.ss.android.ugc.aweme.payment.trackevent.mob.node;

import X.C03O2;
import X.C1692920u2x;
import X.InterfaceC1697150u9m;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IMobNodeExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CeVideoProductParamNodeService implements IMobNodeExtension {
    public static volatile CeVideoProductParamNodeService LIZ;

    public static CeVideoProductParamNodeService LIZIZ() {
        if (LIZ == null) {
            synchronized (CeVideoProductParamNodeService.class) {
                if (LIZ == null) {
                    LIZ = new CeVideoProductParamNodeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.spi.IMobNodeExtension
    public final C03O2 LIZ(String eventName, InterfaceC1697150u9m interfaceC1697150u9m, Aweme aweme, Object obj) {
        String strKey;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (interfaceC1697150u9m == null || (strKey = interfaceC1697150u9m.key()) == null) {
            strKey = "";
        }
        return new C1692920u2x(aweme, strKey);
    }
}
