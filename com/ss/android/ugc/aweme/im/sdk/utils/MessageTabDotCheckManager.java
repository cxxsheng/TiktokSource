package com.ss.android.ugc.aweme.im.sdk.utils;

import X.AbstractC19912112om;
import X.C1738720vEp;
import X.C19911912ok;
import X.C19912012ol;
import X.C19912212on;
import com.ss.android.ugc.aweme.dot.ITabDotCheckFetcher;
import com.ss.android.ugc.aweme.im.IMProxy;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes36.dex */
public final class MessageTabDotCheckManager implements ITabDotCheckFetcher {
    public static volatile MessageTabDotCheckManager LIZ;

    public static MessageTabDotCheckManager LIZJ() {
        if (LIZ == null) {
            synchronized (MessageTabDotCheckManager.class) {
                if (LIZ == null) {
                    LIZ = new MessageTabDotCheckManager();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.dot.ITabDotCheckFetcher
    public final void getTabId() {
    }

    @Override // com.ss.android.ugc.aweme.dot.ITabDotCheckFetcher
    public final Map<String, String> LIZ() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.dot.ITabDotCheckFetcher
    public final AbstractC19912112om LIZIZ() {
        C1738720vEp redPointReporterStatusInfo = IMProxy.get().getMiscService().getRedPointReporterStatusInfo();
        if (redPointReporterStatusInfo.LIZ) {
            if (redPointReporterStatusInfo.LIZIZ && redPointReporterStatusInfo.LIZJ) {
                return new C19911912ok(redPointReporterStatusInfo.LIZLLL);
            }
            return new C19912012ol(redPointReporterStatusInfo.LIZLLL);
        }
        return C19912212on.LIZ;
    }
}
