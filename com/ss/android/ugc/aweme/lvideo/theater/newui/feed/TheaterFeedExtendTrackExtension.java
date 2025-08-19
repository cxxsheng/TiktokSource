package com.ss.android.ugc.aweme.lvideo.theater.newui.feed;

import X.C032S;
import X.C03AH;
import X.C03B7;
import X.InterfaceC1697150u9m;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class TheaterFeedExtendTrackExtension extends C032S {
    public static volatile TheaterFeedExtendTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "video_play", "video_play_finish", "play_time", "share_video", "favourite_video", "post_comment", "click_video_play", "video_pause", "video_play_pause", "click_comment_button", "post_comment_event", "enter_personal_detail", "follow", "dislike", "favourite_video", "show_playlet_entrance", "click_playlet_entrance", "playlet_video_button_click", "playlet_video_list_show", "video_play_check_point"});

    public static TheaterFeedExtendTrackExtension LJ() {
        if (LIZIZ == null) {
            synchronized (TheaterFeedExtendTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TheaterFeedExtendTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // X.C032S
    public final void LIZJ(String eventName, C03B7 params, C03AH contextGetter) {
        String strKey;
        IEntertainApiMobService iEntertainApiMobService;
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        super.LIZJ(eventName, params, contextGetter);
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null && (interfaceC1697150u9mLJIIIIZZ = iEntertainApiMobService.LJIIIIZZ()) != null) {
            strKey = interfaceC1697150u9mLJIIIIZZ.key();
        } else {
            strKey = null;
        }
        if (Intrinsics.areEqual(strKey, "theater_detaillist")) {
            params.LIZJ(TheaterFeedActivity.V1, "theater_detaillist_enter_method", false, "default");
            if (!TextUtils.isEmpty(TheaterFeedActivity.V1)) {
                params.LIZJ(TheaterFeedActivity.V1, "enter_method", false, "default");
            }
        }
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        String str2;
        String str3;
        String str4;
        String str5;
        AlbumInfoStruct albumInfoStruct;
        String str6;
        AlbumInfoStruct albumInfoStruct2;
        AlbumInfoStruct albumInfoStruct3;
        AlbumInfoStruct albumInfoStruct4;
        EpisodeInfoStructNew episodeInfoStructNew;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        if (Intrinsics.areEqual(str, "theater_detaillist")) {
            if (!TextUtils.isEmpty(TheaterFeedActivity.P1)) {
                params.LIZJ(TheaterFeedActivity.P1, "recommend_previous_page", false, "default");
            }
            if (TextUtils.equals(TheaterFeedActivity.L1, aweme.getAid())) {
                params.LIZJ(ProfileManager.VERSION, "is_outer", false, "default");
            }
            VideoItemParams videoItemParams = feedViewHolder.getVideoItemParams();
            if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
                params.LIZJ(feedParamLJJ.getPreviousPage(), "previous_page", false, "default");
            }
            if (!TextUtils.isEmpty(TheaterFeedActivity.b2)) {
                params.LIZJ(TheaterFeedActivity.b2, "enter_scene", false, "default");
            }
            if (!TextUtils.isEmpty(TheaterFeedActivity.g2)) {
                params.LIZJ(TheaterFeedActivity.g2, "dcm", false, "default");
            }
            if (!TextUtils.isEmpty(TheaterFeedActivity.T1)) {
                try {
                    Object objFromJson = new Gson().fromJson(TheaterFeedActivity.T1, new TypeToken<HashMap<String, String>>() { // from class: X.08Am
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                        params.LIZJ(entry.getValue(), (String) entry.getKey(), false, "default");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.f.the6", "apfeep", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            String str7 = "";
            if (lVideoBriefStruct == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || (str2 = episodeInfoStructNew.episodeId) == null) {
                str2 = "";
            }
            params.LIZJ(str2, "episode_id", false, "default");
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 == null || (albumInfoStruct4 = lVideoBriefStruct2.albumInfo) == null || (str3 = albumInfoStruct4.albumId) == null) {
                str3 = "";
            }
            params.LIZJ(str3, "album_id", false, "default");
            LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
            if (lVideoBriefStruct3 == null || (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) == null || (str4 = albumInfoStruct3.compassId) == null) {
                str4 = "";
            }
            params.LIZJ(str4, "ysz_cid", false, "default");
            LVideoBriefStruct lVideoBriefStruct4 = aweme.lvideoBrief;
            if (lVideoBriefStruct4 == null || (albumInfoStruct2 = lVideoBriefStruct4.albumInfo) == null || (str5 = albumInfoStruct2.title) == null) {
                str5 = "";
            }
            params.LIZJ(str5, "ysz_name", false, "default");
            LVideoBriefStruct lVideoBriefStruct5 = aweme.lvideoBrief;
            if (lVideoBriefStruct5 != null && (albumInfoStruct = lVideoBriefStruct5.albumInfo) != null && (str6 = albumInfoStruct.albumType) != null) {
                str7 = str6;
            }
            params.LIZJ(str7, "ysz_type", false, "default");
        }
    }
}
