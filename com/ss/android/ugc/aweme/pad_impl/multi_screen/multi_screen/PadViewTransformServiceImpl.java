package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen;

import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadViewTransformService;

/* loaded from: classes12.dex */
public final class PadViewTransformServiceImpl implements IPadViewTransformService {
    public static volatile PadViewTransformServiceImpl LIZ;

    public static PadViewTransformServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (PadViewTransformServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadViewTransformServiceImpl();
                }
            }
        }
        return LIZ;
    }
}
