package com.bytedance.locallife.aweme.groupon.basic.mob;

import X.C03AH;
import X.C03B7;
import X.C03CW;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NearbyVideoPlayMobLifeInfoExtendTrackExtension implements IExtendTrackExtension {
    public static volatile NearbyVideoPlayMobLifeInfoExtendTrackExtension LIZ;

    public static NearbyVideoPlayMobLifeInfoExtendTrackExtension LIZJ() {
        if (LIZ == null) {
            synchronized (NearbyVideoPlayMobLifeInfoExtendTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new NearbyVideoPlayMobLifeInfoExtendTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "video_play");
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        Aweme aweme;
        NearbyVideoAttribute nearbyVideoAttribute;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C03CW c03cw = (C03CW) contextGetter.get(C03CW.class);
        if (c03cw != null && (aweme = c03cw.LIZ) != null && (nearbyVideoAttribute = aweme.nearbyVideoAttribute) != null) {
            params.LIZJ(Integer.valueOf(nearbyVideoAttribute.isLocalLifeVideo), "is_local_life_video", false, "default");
            params.LIZJ(Integer.valueOf(nearbyVideoAttribute.hasSpuService), "has_spu_service", false, "default");
            params.LIZJ(Integer.valueOf(nearbyVideoAttribute.isLocalLifeExtVideo), "is_local_life_ext_video", false, "default");
        }
    }
}
