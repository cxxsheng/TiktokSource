package com.im.platform.aweme.moment;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentFlavorDefaultServiceImpl implements IMomentFlavorService {
    public static volatile MomentFlavorDefaultServiceImpl LIZ;

    public static MomentFlavorDefaultServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (MomentFlavorDefaultServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MomentFlavorDefaultServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.im.platform.aweme.moment.IMomentFlavorService
    public final String getCircleType(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return null;
    }

    @Override // com.im.platform.aweme.moment.IMomentFlavorService
    public final boolean isSkylightBubbleHide() {
        return false;
    }
}
