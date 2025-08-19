package com.ss.android.ugc.aweme.legou.biz.api.material;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LegouLoginBtmServiceDefaultImpl implements ILegouLoginBtmService {
    public static volatile LegouLoginBtmServiceDefaultImpl LIZ;

    public static LegouLoginBtmServiceDefaultImpl LJ() {
        if (LIZ == null) {
            synchronized (LegouLoginBtmServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new LegouLoginBtmServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.material.ILegouLoginBtmService
    public final void LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.material.ILegouLoginBtmService
    public final void LIZIZ(Fragment fragment, String btm) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(btm, "btm");
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.material.ILegouLoginBtmService
    public final void LIZJ(Fragment fragment, String btm) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(btm, "btm");
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.material.ILegouLoginBtmService
    public final void LIZLLL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
