package com.ss.android.ugc.pendant;

import com.ss.android.ugc.pendant.atom.IPendantViewService;

/* loaded from: classes12.dex */
public final class PendantViewServiceImpl implements IPendantViewService {
    public static volatile PendantViewServiceImpl LIZ;

    public static PendantViewServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (PendantViewServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PendantViewServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.pendant.atom.IPendantViewService
    public final MFPendantComponent LIZ() {
        return new MFPendantComponent();
    }

    @Override // com.ss.android.ugc.pendant.atom.IPendantViewService
    public final MPFPendantComponent LIZIZ() {
        return new MPFPendantComponent();
    }
}
