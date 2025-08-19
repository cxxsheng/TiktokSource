package com.ss.android.ugc.pendant_base.impl;

import com.ss.android.ugc.pendant.IPendantRequestApi;

/* loaded from: classes12.dex */
public final class PendantRequestImpl implements IPendantRequestApi {
    public static volatile PendantRequestImpl LIZ;

    public static PendantRequestImpl LIZ() {
        if (LIZ == null) {
            synchronized (PendantRequestImpl.class) {
                if (LIZ == null) {
                    LIZ = new PendantRequestImpl();
                }
            }
        }
        return LIZ;
    }
}
