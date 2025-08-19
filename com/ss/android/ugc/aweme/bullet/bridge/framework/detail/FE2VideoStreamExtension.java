package com.ss.android.ugc.aweme.bullet.bridge.framework.detail;

import X.C03B7;
import X.C1068800doJ;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FE2VideoStreamExtension implements TrackNodeExtension {
    public static volatile FE2VideoStreamExtension a;

    public static FE2VideoStreamExtension LJJIIJ() {
        if (a == null) {
            synchronized (FE2VideoStreamExtension.class) {
                if (a == null) {
                    a = new FE2VideoStreamExtension();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    public final void LJIILL(C03B7 params, Aweme aweme, IFeedViewHolder viewHolder) {
        String eventType;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        Integer numValueOf = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = viewHolder.getVideoItemParams();
        if (videoItemParams2 != null) {
            numValueOf = Integer.valueOf(videoItemParams2.LJIJ());
        }
        if (StringExtKt.isNotNullOrEmpty(eventType) && Intrinsics.areEqual(eventType, "search_middle_page") && numValueOf != null && numValueOf.intValue() == 0) {
            C1068800doJ.LIZ(params, "is_outer", ProfileManager.VERSION, InterfaceC1992507kW.LIZ);
            HashMap<String, String> map = viewHolder.getVideoItemParams().LJJ().extra;
            if (map != null && (str = map.get("search_dual_params")) != null) {
                C1068800doJ.LIZ(params, "search_dual_params", str, InterfaceC1992507kW.LIZ);
            }
        }
    }
}
