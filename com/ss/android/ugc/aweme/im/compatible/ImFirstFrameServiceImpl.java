package com.ss.android.ugc.aweme.im.compatible;

import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ImFirstFrameServiceImpl implements IImFirstFrameService {
    public static volatile ImFirstFrameServiceImpl LIZ;

    public static ImFirstFrameServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ImFirstFrameServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ImFirstFrameServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.compatible.IImFirstFrameService
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot");
    }
}
