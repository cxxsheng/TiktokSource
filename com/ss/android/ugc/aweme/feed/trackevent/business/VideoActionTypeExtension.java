package com.ss.android.ugc.aweme.feed.trackevent.business;

import X.C032V;
import X.C03AZ;
import X.C03B7;
import X.C1068800doJ;
import X.C787702vg;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoActionTypeExtension implements TrackNodeExtension {
    public static volatile VideoActionTypeExtension a;

    public static VideoActionTypeExtension LJJIIJ() {
        if (a == null) {
            synchronized (VideoActionTypeExtension.class) {
                if (a == null) {
                    a = new VideoActionTypeExtension();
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
        Fragment fragment;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        String eventType = null;
        if (videoItemParams != null) {
            fragment = videoItemParams.fragment;
        } else {
            fragment = null;
        }
        C032V c032vLIZ = C03AZ.LIZ(fragment);
        if (c032vLIZ == null) {
            return;
        }
        VideoItemParams videoItemParams2 = viewHolder.getVideoItemParams();
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        }
        if (TextUtils.equals(eventType, "others_homepage") || TextUtils.equals(eventType, "personal_homepage")) {
            C1068800doJ.LIZ(params, "action_type", c032vLIZ.a, InterfaceC1992507kW.LIZ);
        }
    }
}
