package com.ss.android.ugc.aweme.tools.infini.erase.model;

import X.C1375880lnb;
import X.C1375900lnd;
import X.C1375910lne;
import X.C1375920lnf;
import X.C1375940lnh;
import X.C1375960lnj;
import X.C1375970lnk;
import X.C1532070prW;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EraseOperateNodeKt {
    public static C1375940lnh LIZJ(int i, C1375920lnf c1375920lnf, C1375900lnd c1375900lnd, C1375910lne c1375910lne) {
        return LIZIZ(i, c1375920lnf, c1375900lnd, c1375910lne, new C1375960lnj(new C1375970lnk(c1375920lnf.LJIIJ, 2), 11));
    }

    public static final C1375940lnh LIZ(int i, C1375920lnf sourceInfo, C1375900lnd c1375900lnd, C1375910lne c1375910lne, C1375960lnj selectRegion) {
        String str;
        C1375900lnd c1375900lndLIZ;
        String str2;
        C1375910lne c1375910lneLIZ;
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(selectRegion, "selectRegion");
        C1532070prW.LIZIZ(new ALambdaS554S0200000_29(sourceInfo, selectRegion, 90));
        String strLIZIZ = C1375880lnb.LIZIZ(sourceInfo);
        if (c1375900lnd != null) {
            str = c1375900lnd.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(strLIZIZ, str)) {
            c1375900lndLIZ = null;
        } else {
            c1375900lndLIZ = C1375900lnd.LIZ(c1375900lnd, null, false, null, 31);
        }
        String strLIZ = C1375880lnb.LIZ(sourceInfo);
        if (c1375910lne != null) {
            str2 = c1375910lne.LIZ;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(strLIZ, str2)) {
            c1375910lneLIZ = null;
        } else {
            c1375910lneLIZ = C1375910lne.LIZ(c1375910lne);
        }
        return new C1375940lnh(UUID.randomUUID().toString(), true, i, C1375920lnf.LIZ(sourceInfo, null, null, 2047), c1375900lndLIZ, c1375910lneLIZ, selectRegion);
    }

    public static final C1375940lnh LIZIZ(int i, C1375920lnf sourceInfo, C1375900lnd c1375900lnd, C1375910lne c1375910lne, C1375960lnj selectRegion) {
        String str;
        C1375900lnd c1375900lndLIZ;
        String str2;
        C1375910lne c1375910lneLIZ;
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(selectRegion, "selectRegion");
        String strLIZIZ = C1375880lnb.LIZIZ(sourceInfo);
        if (c1375900lnd != null) {
            str = c1375900lnd.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(strLIZIZ, str)) {
            c1375900lndLIZ = null;
        } else {
            c1375900lndLIZ = C1375900lnd.LIZ(c1375900lnd, null, false, null, 31);
        }
        String strLIZ = C1375880lnb.LIZ(sourceInfo);
        if (c1375910lne != null) {
            str2 = c1375910lne.LIZ;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(strLIZ, str2)) {
            c1375910lneLIZ = null;
        } else {
            c1375910lneLIZ = C1375910lne.LIZ(c1375910lne);
        }
        return new C1375940lnh(UUID.randomUUID().toString(), false, i, C1375920lnf.LIZ(sourceInfo, null, null, 2047), c1375900lndLIZ, c1375910lneLIZ, selectRegion);
    }
}
