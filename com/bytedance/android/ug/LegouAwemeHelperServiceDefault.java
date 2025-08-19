package com.bytedance.android.ug;

/* loaded from: classes12.dex */
public final class LegouAwemeHelperServiceDefault implements ILegouAwemeHelperService {
    public static volatile LegouAwemeHelperServiceDefault LIZ;

    public static LegouAwemeHelperServiceDefault LIZIZ() {
        if (LIZ == null) {
            synchronized (LegouAwemeHelperServiceDefault.class) {
                if (LIZ == null) {
                    LIZ = new LegouAwemeHelperServiceDefault();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ug.ILegouAwemeHelperService
    public final void LIZ() {
    }
}
