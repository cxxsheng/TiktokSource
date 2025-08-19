package com.ss.android.ugc.aweme.pad_impl.business.im;

import com.ss.android.ugc.aweme.pad_api.business.im.IPadBusinessIMService;

/* loaded from: classes12.dex */
public final class PadBusinessIMServiceImpl implements IPadBusinessIMService {
    public static volatile PadBusinessIMServiceImpl LIZ;

    public static PadBusinessIMServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (PadBusinessIMServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessIMServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
