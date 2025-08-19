package com.ss.android.ugc.aweme.pangolin.api;

/* loaded from: classes12.dex */
public final class PangolinAdHostServiceDowngrade implements IPangolinAdHostService {
    public static volatile PangolinAdHostServiceDowngrade LIZ;

    public static PangolinAdHostServiceDowngrade LIZIZ() {
        if (LIZ == null) {
            synchronized (PangolinAdHostServiceDowngrade.class) {
                if (LIZ == null) {
                    LIZ = new PangolinAdHostServiceDowngrade();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pangolin.api.IPangolinAdHostService
    public final void LIZ() {
    }
}
