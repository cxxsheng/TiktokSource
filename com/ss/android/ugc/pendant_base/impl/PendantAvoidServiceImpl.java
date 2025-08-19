package com.ss.android.ugc.pendant_base.impl;

import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantAvoidService;

/* loaded from: classes12.dex */
public final class PendantAvoidServiceImpl implements IPendantAvoidService {
    public static volatile PendantAvoidServiceImpl LIZ;

    public static PendantAvoidServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (PendantAvoidServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PendantAvoidServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
