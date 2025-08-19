package com.ss.android.ugc.aweme.longvideo.service;

import com.ss.android.ugc.aweme.longvideo.api.service.ILongVideoService;

/* loaded from: classes12.dex */
public final class LongVideoServiceImpl implements ILongVideoService {
    public static volatile LongVideoServiceImpl LIZ;

    public static LongVideoServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (LongVideoServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LongVideoServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
