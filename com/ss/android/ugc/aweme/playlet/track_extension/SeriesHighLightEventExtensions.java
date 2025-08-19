package com.ss.android.ugc.aweme.playlet.track_extension;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C8200032d;
import X.InterfaceC1659530tB6;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.ugc.aweme.SeriesHighlight;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesHighLightEventExtensions extends C032S {
    public static volatile SeriesHighLightEventExtensions LIZJ;
    public final Set<String> LIZ = SetsKt__SetsJVMKt.setOf("video_play");
    public C8200032d LIZIZ;

    public static SeriesHighLightEventExtensions LJ() {
        if (LIZJ == null) {
            synchronized (SeriesHighLightEventExtensions.class) {
                if (LIZJ == null) {
                    LIZJ = new SeriesHighLightEventExtensions();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        super.LIZJ(eventName, params, contextGetter);
        if (Intrinsics.areEqual(eventName, "video_play")) {
            this.LIZIZ = (C8200032d) contextGetter.get(C8200032d.class);
        }
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        SeriesHighlight seriesHighlight;
        long currentPosition;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C8200032d c8200032d = this.LIZIZ;
        if (c8200032d != null && (aweme2 = c8200032d.LIZ) != null) {
            aweme = aweme2;
        }
        if (TextUtils.equals(str, "homepage_hot") && aweme.isSeriesAweme() && (seriesHighlight = aweme.seriesHighlight) != null && ((int) seriesHighlight.startTimeMsec) != -1) {
            VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                currentPosition = videoInfoProvider.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            params.LIZJ(Long.valueOf(currentPosition), "start_point", false, "default");
        }
    }
}
