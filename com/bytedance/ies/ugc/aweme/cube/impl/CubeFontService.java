package com.bytedance.ies.ugc.aweme.cube.impl;

import com.bytedance.ies.ugc.aweme.cube.api.font.ICubeFontService;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class CubeFontService implements ICubeFontService {
    public static volatile CubeFontService LIZ;

    public static CubeFontService LIZ() {
        if (LIZ == null) {
            synchronized (CubeFontService.class) {
                if (LIZ == null) {
                    LIZ = new CubeFontService();
                }
            }
        }
        return LIZ;
    }

    public CubeFontService() {
        new ConcurrentHashMap();
    }
}
