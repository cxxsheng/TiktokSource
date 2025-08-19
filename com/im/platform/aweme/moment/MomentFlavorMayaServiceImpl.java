package com.im.platform.aweme.moment;

import X.C1853500yDx;
import com.ss.android.ugc.aweme.closefriends.experiment.DuoshanSkylightBubbleHide;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentFlavorMayaServiceImpl implements IMomentFlavorService {
    @Override // com.im.platform.aweme.moment.IMomentFlavorService
    public boolean isSkylightBubbleHide() {
        return ((Boolean) DuoshanSkylightBubbleHide.LIZ.getValue()).booleanValue();
    }

    @Override // com.im.platform.aweme.moment.IMomentFlavorService
    public String getCircleType(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return C1853500yDx.LIZIZ.getMobService().LIZIZ(uid);
    }
}
