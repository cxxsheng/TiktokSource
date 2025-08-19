package com.ss.android.ugc.aweme.common.track;

import X.C03AH;
import X.C03B7;
import X.C1071630dss;
import X.C1075420dyz;
import X.C928210a9Y;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FollowShotRecPlayedTrackExtension implements IExtendTrackExtension {
    public static volatile FollowShotRecPlayedTrackExtension LIZ;

    public static FollowShotRecPlayedTrackExtension LIZJ() {
        if (LIZ == null) {
            synchronized (FollowShotRecPlayedTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new FollowShotRecPlayedTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Set<String> set = C1075420dyz.LIZJ;
        if (!C1075420dyz.LIZJ.contains(eventName) && !C1075420dyz.LIZLLL.contains(eventName)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        String eventType;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C928210a9Y c928210a9Y = (C928210a9Y) contextGetter.get(C928210a9Y.class);
        if (c928210a9Y != null) {
            Aweme aweme = c928210a9Y.LIZ.getAweme();
            if (aweme == null) {
                return;
            }
            VideoItemParams videoItemParams = c928210a9Y.LIZ.getVideoItemParams();
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            C03B7.LJ(params, IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().getRecommendMobParams(aweme, eventType));
            return;
        }
        C1071630dss c1071630dss = (C1071630dss) contextGetter.get(C1071630dss.class);
        if (c1071630dss != null) {
            C03B7.LJ(params, IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().getRecommendMobParams(c1071630dss.LIZIZ.LIZ, c1071630dss.LIZ.LIZ.getEventType()));
            return;
        }
        C1075420dyz c1075420dyz = (C1075420dyz) contextGetter.get(C1075420dyz.class);
        if (c1075420dyz != null) {
            if (c1075420dyz.LIZ != null) {
                C03B7.LJ(params, IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().getRecommendMobParams(c1075420dyz.LIZ, c1075420dyz.LIZIZ));
            } else {
                if (!C1075420dyz.LIZLLL.contains(eventName)) {
                    return;
                }
                C03B7.LJ(params, IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).infoService().getRecommendMobParams());
            }
        }
    }
}
