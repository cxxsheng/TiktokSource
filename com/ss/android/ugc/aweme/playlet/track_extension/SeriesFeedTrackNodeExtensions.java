package com.ss.android.ugc.aweme.playlet.track_extension;

import X.C03B7;
import X.C1068800doJ;
import X.C1695890u7k;
import X.C1695900u7l;
import X.C787702vg;
import X.InterfaceC1992507kW;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesFeedTrackNodeExtensions implements TrackNodeExtension {
    public static volatile SeriesFeedTrackNodeExtensions a;

    public static SeriesFeedTrackNodeExtensions LJJIIJ() {
        if (a == null) {
            synchronized (SeriesFeedTrackNodeExtensions.class) {
                if (a == null) {
                    a = new SeriesFeedTrackNodeExtensions();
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
        C1695900u7l c1695900u7lLIZ;
        PlayletVideoParam playletVideoParam;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (fragment instanceof SeriesVideoPlayDetailPageFragment) && (c1695900u7lLIZ = C1695890u7k.LIZ(fragment.getActivity())) != null && (playletVideoParam = c1695900u7lLIZ.a) != null) {
            if (StringExtKt.isNotNullOrEmpty(playletVideoParam.getSeriesFeedGroupId())) {
                C1068800doJ.LIZ(params, "feed_group_id", playletVideoParam.getSeriesFeedGroupId(), InterfaceC1992507kW.LIZ);
            }
            if (StringExtKt.isNotNullOrEmpty(playletVideoParam.getSeriesFromGroupId())) {
                C1068800doJ.LIZ(params, "from_group_id", playletVideoParam.getSeriesFromGroupId(), InterfaceC1992507kW.LIZ);
            }
            HashMap<String, String> playletCenterSourceLogParams = playletVideoParam.getPlayletCenterSourceLogParams();
            if (playletCenterSourceLogParams != null) {
                for (Map.Entry<String, String> entry : playletCenterSourceLogParams.entrySet()) {
                    String key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    C1068800doJ.LIZ(params, key, entry.getValue(), InterfaceC1992507kW.LIZ);
                }
            }
        }
    }
}
