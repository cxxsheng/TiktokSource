package com.ss.android.ugc.aweme.playlet.track_extension;

import X.C03B7;
import X.C1068800doJ;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesOrMixFeedAdTrackNodeExtensions implements TrackNodeExtension {
    public static volatile SeriesOrMixFeedAdTrackNodeExtensions a;

    public static SeriesOrMixFeedAdTrackNodeExtensions LJJIIJ() {
        if (a == null) {
            synchronized (SeriesOrMixFeedAdTrackNodeExtensions.class) {
                if (a == null) {
                    a = new SeriesOrMixFeedAdTrackNodeExtensions();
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
        AwemeRawAd awemeRawAdLIZIZ;
        String str;
        List<BottomBarInfo> list;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (aweme.seriesInfo == null && aweme.getMixInfo() == null) {
            List<BottomBarInfo> list2 = aweme.commonBarInfo;
            if (list2 != null && !list2.isEmpty() && (list = aweme.commonBarInfo) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((BottomBarInfo) it.next()).id, "common_mix_bar")) {
                    }
                }
                return;
            }
            return;
        }
        if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            if (awemeRawAdLIZIZ.isHardAd()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            C1068800doJ.LIZ(params, "is_soft_ad", str, InterfaceC1992507kW.LIZ);
        }
    }
}
