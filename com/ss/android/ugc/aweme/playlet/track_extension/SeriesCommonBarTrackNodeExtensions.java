package com.ss.android.ugc.aweme.playlet.track_extension;

import X.C03B7;
import X.C1068800doJ;
import X.C1695890u7k;
import X.C1695900u7l;
import X.C787702vg;
import X.InterfaceC1992507kW;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class SeriesCommonBarTrackNodeExtensions implements TrackNodeExtension {
    public static volatile SeriesCommonBarTrackNodeExtensions a;

    public static SeriesCommonBarTrackNodeExtensions LJJIIJ() {
        if (a == null) {
            synchronized (SeriesCommonBarTrackNodeExtensions.class) {
                if (a == null) {
                    a = new SeriesCommonBarTrackNodeExtensions();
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
        String trackParamsExtra;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (fragment instanceof SeriesVideoPlayDetailPageFragment) && (c1695900u7lLIZ = C1695890u7k.LIZ(fragment.getActivity())) != null && (playletVideoParam = c1695900u7lLIZ.a) != null && (trackParamsExtra = playletVideoParam.getTrackParamsExtra()) != null) {
            AhaUtil.Companion.getClass();
            JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(trackParamsExtra);
            if (jSONObjectString2JSONObject != null) {
                C1068800doJ.LIZ(params, "play_video_type", jSONObjectString2JSONObject.optString("play_video_type"), InterfaceC1992507kW.LIZ);
                params.LIZJ(jSONObjectString2JSONObject.optString("feed_group_id"), "feed_group_id", true, "default");
            }
        }
    }
}
