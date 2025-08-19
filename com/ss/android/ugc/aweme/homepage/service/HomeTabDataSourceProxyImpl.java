package com.ss.android.ugc.aweme.homepage.service;

import X.C1BNK;
import X.C2208461BOv;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeTabDataSourceProxyImpl implements IHomeTabDataSourceProxy {
    public static volatile HomeTabDataSourceProxyImpl LIZ;

    public static HomeTabDataSourceProxyImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (HomeTabDataSourceProxyImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeTabDataSourceProxyImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final String LJFF() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        return C2208461BOv.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final List<String> LIZJ() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        return C2208461BOv.LIZIZ().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final List<String> LIZLLL() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        return C2208461BOv.LIZIZ().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final boolean LJ() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        for (Object obj : C2208461BOv.LIZIZ().LJFF()) {
            if (Intrinsics.areEqual(((C1BNK) obj).LIZLLL(), "homepage_nearby")) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final String B7(boolean z) {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        return C2208461BOv.LJ("root", z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.service.IHomeTabDataSourceProxy
    public final String LIZ(String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        return C2208461BOv.LIZLLL(parentTabId);
    }
}
