package com.ss.android.ugc.aweme.longvideonew.service;

import com.ss.android.ugc.aweme.longvideonew.api.service.ILongVideoNewService;

/* loaded from: classes12.dex */
public final class LongVideoNewServiceImpl implements ILongVideoNewService {
    public static volatile LongVideoNewServiceImpl LIZ;

    public static LongVideoNewServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (LongVideoNewServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LongVideoNewServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
