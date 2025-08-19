package com.ss.android.ugc.aweme.playlet.track_extension;

import X.C03B7;
import X.C1068800doJ;
import X.C1695890u7k;
import X.C1695900u7l;
import X.C787702vg;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesXTabTrackNodeExtensions implements TrackNodeExtension {
    public static volatile SeriesXTabTrackNodeExtensions a;

    public static SeriesXTabTrackNodeExtensions LJJIIJ() {
        if (a == null) {
            synchronized (SeriesXTabTrackNodeExtensions.class) {
                if (a == null) {
                    a = new SeriesXTabTrackNodeExtensions();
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
        String enterSource;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (fragment instanceof SeriesVideoPlayDetailPageFragment) && (c1695900u7lLIZ = C1695890u7k.LIZ(fragment.getActivity())) != null && (playletVideoParam = c1695900u7lLIZ.a) != null && (enterSource = playletVideoParam.getEnterSource()) != null && playletVideoParam.isXTabPage() && !TextUtils.isEmpty(enterSource)) {
            C1068800doJ.LIZ(params, "enter_source", enterSource, InterfaceC1992507kW.LIZ);
        }
    }
}
