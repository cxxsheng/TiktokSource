package com.ss.android.ugc.aweme.playlet.tab;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.C1068800doJ;
import X.C1695870u7i;
import X.C1697090u9g;
import X.C8200032d;
import X.InterfaceC1992507kW;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.ugc.aweme.SeriesHighlight;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletFeedExtendTrackExtension extends C032S {
    public static volatile PlayletFeedExtendTrackExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "video_play", "video_play_finish", "play_time", "share_video", "favourite_video", "post_comment", "click_video_play", "video_pause", "video_play_pause", "click_comment_button", "post_comment_event", "enter_personal_detail", "follow", "dislike", "favourite_video", "show_playlet_entrance", "click_playlet_entrance", "playlet_video_button_click", "playlet_video_list_show"});
    public C8200032d LIZIZ;

    public static PlayletFeedExtendTrackExtension LJ() {
        if (LIZJ == null) {
            synchronized (PlayletFeedExtendTrackExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new PlayletFeedExtendTrackExtension();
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
        if (Intrinsics.areEqual(eventName, "play_time") || Intrinsics.areEqual(eventName, "video_play")) {
            this.LIZIZ = (C8200032d) contextGetter.get(C8200032d.class);
        }
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        Aweme aweme2;
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C8200032d c8200032d = this.LIZIZ;
        if (c8200032d == null || (aweme2 = c8200032d.LIZ) == null) {
            aweme2 = aweme;
        }
        MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LIZJ;
        if (mutableLiveData != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && str != null && str.equals("homepage_playlet_stream")) {
            for (Map.Entry<String, String> entry : PlayletTabLogger.LIZ().entrySet()) {
                C1068800doJ.LIZ(params, entry.getKey(), entry.getValue(), InterfaceC1992507kW.LIZ);
            }
        }
        if (aweme2.isSeriesAweme()) {
            if (C1695870u7i.LIZ(aweme2)) {
                String aid = aweme2.getAid();
                String str3 = "";
                if (aid == null) {
                    aid = "";
                }
                C1068800doJ.LIZ(params, "highlight_id", aid, InterfaceC1992507kW.LIZ);
                SeriesHighlight seriesHighlight = aweme2.seriesHighlight;
                if (seriesHighlight != null && (str2 = seriesHighlight.parentItemId) != null) {
                    str3 = str2;
                }
                C1068800doJ.LIZ(params, "ce_item_id", str3, InterfaceC1992507kW.LIZ);
                C1068800doJ.LIZ(params, "current_group_type", "highlight", InterfaceC1992507kW.LIZ);
            } else {
                C1068800doJ.LIZ(params, "current_group_type", LiveAudienceAvatarConfig.DEFAULT, InterfaceC1992507kW.LIZ);
            }
        }
        if (aweme2.isSeriesAweme()) {
            if (PlayletPerfExp.LIZ().LJII()) {
                String strLJIIIZ = C1697090u9g.LJIIIZ(str, "from_ce_item_id");
                if (strLJIIIZ != null) {
                    params.LIZJ(strLJIIIZ, "from_ce_item_id", false, "default");
                }
                String strLJIIIZ2 = C1697090u9g.LJIIIZ(str, "from_group_type");
                if (strLJIIIZ2 != null) {
                    params.LIZJ(strLJIIIZ2, "from_group_type", false, "default");
                    return;
                }
                return;
            }
            MobTracker.INSTANCE.getClass();
            Map mapLJII = MobTracker.LJII(aweme2, str, false);
            if (mapLJII == null) {
                return;
            }
            String str4 = (String) mapLJII.get("from_ce_item_id");
            if (str4 != null) {
                C1068800doJ.LIZ(params, "from_ce_item_id", str4, InterfaceC1992507kW.LIZ);
            }
            String str5 = (String) mapLJII.get("from_group_type");
            if (str5 == null) {
                return;
            }
            C1068800doJ.LIZ(params, "from_group_type", str5, InterfaceC1992507kW.LIZ);
        }
    }
}
