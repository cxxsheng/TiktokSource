package com.ss.android.ugc.aweme.feed.performance;

import X.C173300em;
import X.C1EWD;
import android.view.SurfaceView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.ad.feed.IFeedFirstItemLoadingReportDelegate;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FeedStreamSegmentTrace {
    public static final /* synthetic */ int LJIIL = 0;
    public final Fragment LIZ;
    public final Aweme LIZIZ;
    public boolean LIZJ;
    public final HashMap<String, String> LIZLLL;
    public final HashMap<String, Long> LJ;
    public long LJFF;
    public Integer LJI;
    public String LJII;
    public long LJIIIIZZ;
    public LivePlayerView LJIIIZ;
    public final Lazy LJIIJ;
    public boolean LJIIJJI;

    public final void LIZIZ() {
        Room roomLIZ;
        String requestId;
        String string;
        IRenderView renderView;
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        JSONObject firstFrameBlockInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        String string2;
        String string3;
        IRenderView renderView2;
        String string4;
        String str;
        if (!this.LIZJ) {
            return;
        }
        this.LIZJ = false;
        Aweme aweme = this.LIZIZ;
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        HashMap<String, String> map = this.LIZLLL;
        String str2 = ProfileManager.VERSION;
        map.put("scene_type", ProfileManager.VERSION);
        this.LIZLLL.put("type", "type_preview");
        HashMap<String, String> map2 = this.LIZLLL;
        String str3 = this.LJII;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        map2.put("enter_from_merge", str3);
        this.LIZLLL.put("action_type", "click");
        this.LIZLLL.put("network_quality", String.valueOf(TTNetInit.getEffectiveConnectionType()));
        String str5 = "0";
        if (roomLIZ != null) {
            HashMap<String, String> map3 = this.LIZLLL;
            LiveMode streamType = roomLIZ.getStreamType();
            if (streamType == null || (string4 = Integer.valueOf(streamType.ordinal()).toString()) == null) {
                string4 = "";
            }
            map3.put("stream_type", string4);
            HashMap<String, String> map4 = this.LIZLLL;
            String strValueOf = String.valueOf(roomLIZ.getLiveRoomMode());
            if (strValueOf == null) {
                strValueOf = "";
            }
            map4.put("room_type", strValueOf);
            HashMap<String, String> map5 = this.LIZLLL;
            if (!roomLIZ.isMergeVSRoom()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map5.put("is_vs", str);
            HashMap<String, String> map6 = this.LIZLLL;
            String ownerUserIdString = roomLIZ.getOwnerUserIdString();
            if (ownerUserIdString == null) {
                ownerUserIdString = "";
            }
            map6.put("anchor_id", ownerUserIdString);
            HashMap<String, String> map7 = this.LIZLLL;
            String strValueOf2 = String.valueOf(roomLIZ.getId());
            if (strValueOf2 == null) {
                strValueOf2 = "";
            }
            map7.put("room_id", strValueOf2);
            this.LIZLLL.put("is_game_live", String.valueOf(roomLIZ.isGameRoom()));
            this.LIZLLL.put("game_tag_id", roomLIZ.getGameTagId().toString());
        }
        HashMap<String, String> map8 = this.LIZLLL;
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
            requestId = "";
        }
        map8.put("request_id", requestId);
        this.LIZLLL.put("enter_method", "live_cell");
        HashMap<String, String> map9 = this.LIZLLL;
        Integer num = this.LJI;
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        map9.put("position", string);
        HashMap<String, String> map10 = this.LIZLLL;
        LivePlayerView livePlayerView2 = this.LJIIIZ;
        if (livePlayerView2 != null) {
            renderView = livePlayerView2.getRenderView();
        } else {
            renderView = null;
        }
        if (!(renderView instanceof SurfaceView)) {
            str2 = "0";
        }
        map10.put("is_surfaceview", str2);
        LivePlayerView livePlayerView3 = this.LJIIIZ;
        if (livePlayerView3 != null && (renderView2 = livePlayerView3.getRenderView()) != null && (renderView2 instanceof SurfaceView)) {
            this.LIZLLL.put("surface_view_translationX", String.valueOf(renderView2.getSelfView().getTranslationX()));
            this.LIZLLL.put("surface_view_translationY", String.valueOf(renderView2.getSelfView().getTranslationY()));
        }
        this.LIZLLL.put("is_first_live_in_request", String.valueOf(((IFeedFirstItemLoadingReportDelegate) this.LJIIJ.getValue()).LJIIIZ(this.LIZIZ)));
        HashMap<String, String> map11 = this.LIZLLL;
        Aweme aweme3 = this.LIZIZ;
        if (aweme3 != null && (string3 = Integer.valueOf(aweme3.getPullType()).toString()) != null) {
            str4 = string3;
        }
        map11.put("pull_type", str4);
        this.LIZLLL.put("is_from_ad", String.valueOf(CommonAdDataBaseUtils.LJIIIZ(this.LIZIZ)));
        Aweme aweme4 = this.LIZIZ;
        if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (string2 = Integer.valueOf(awemeRawAdLIZIZ.getRit()).toString()) != null) {
            this.LIZLLL.put("rit", string2);
        }
        for (Map.Entry<String, Long> entry : this.LJ.entrySet()) {
            this.LIZLLL.put(entry.getKey(), String.valueOf(entry.getValue().longValue()));
        }
        if (!this.LJIIJJI && (livePlayerView = this.LJIIIZ) != null && (client = livePlayerView.getClient()) != null && (firstFrameBlockInfo = client.getFirstFrameBlockInfo()) != null) {
            LIZ("stream_start", firstFrameBlockInfo.optLong("start_play_time"));
            LIZ("stream_sdk_dns_analysis_end", firstFrameBlockInfo.optLong("sdk_dns_analysis_end"));
            LIZ("stream_player_dns_analysis_end", firstFrameBlockInfo.optLong("player_dns_analysis_end"));
            LIZ("stream_tcp_connect_end", firstFrameBlockInfo.optLong("tcp_connect_end"));
            LIZ("stream_tcp_first_package_end", firstFrameBlockInfo.optLong("tcp_first_package_end"));
            LIZ("stream_first_video_package_end", firstFrameBlockInfo.optLong("first_video_package_end"));
            LIZ("stream_first_video_frame_decode_end", firstFrameBlockInfo.optLong("first_video_frame_decode_end"));
            LIZ("stream_first_frame_render_end", firstFrameBlockInfo.optLong("first_frame_render_end"));
            this.LJIIJJI = true;
        }
        String strLIZJ = LIZJ("start_enter_room", "first_frame");
        if (Intrinsics.areEqual(strLIZJ, GeckoXAdapter.INVALID_BUCKET_ID)) {
            strLIZJ = "0";
        }
        this.LIZLLL.put("duration", strLIZJ);
        String strLIZJ2 = LIZJ("start_pull_stream", "first_frame");
        if (!Intrinsics.areEqual(strLIZJ2, GeckoXAdapter.INVALID_BUCKET_ID)) {
            str5 = strLIZJ2;
        }
        this.LIZLLL.put("duration_new", str5);
        this.LIZLLL.put("duration_play_container_build", LIZJ("start_enter_room", "play_container_build"));
        this.LIZLLL.put("duration_invoke", LIZJ("start_pull_stream", "stream_start"));
        this.LIZLLL.put("duration_stream_duration", LIZJ("stream_start", "stream_first_frame_render_end"));
        this.LIZLLL.put("duration_sdk_dns_analysis", LIZJ("stream_start", "stream_sdk_dns_analysis_end"));
        this.LIZLLL.put("duration_player_dns_analysis", LIZJ("stream_sdk_dns_analysis_end", "stream_player_dns_analysis_end"));
        this.LIZLLL.put("duration_tcp_connect", LIZJ("stream_player_dns_analysis_end", "stream_tcp_connect_end"));
        this.LIZLLL.put("duration_tcp_first_package", LIZJ("stream_tcp_connect_end", "stream_tcp_first_package_end"));
        this.LIZLLL.put("duration_first_video_package", LIZJ("stream_tcp_first_package_end", "stream_first_video_package_end"));
        this.LIZLLL.put("duration_first_video_decode", LIZJ("stream_first_video_package_end", "stream_first_video_frame_decode_end"));
        this.LIZLLL.get("duration_first_frame_render");
        LIZJ("stream_first_video_frame_decode_end", "stream_first_frame_render_end");
        this.LIZLLL.put("duration_callback", LIZJ("stream_first_frame_render_end", "first_frame"));
        C1EWD.LIZJ(3, "full-link-test", this.LIZLLL.toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_enter_room_duration", this.LIZLLL, "com.ss.android.ugc.aweme.feed.performance.FeedStreamSegmentTrace", "com.ss.android.ugc.aweme.feed.performance.FeedStreamSegmentTrace", "endTrace", "()V", "0");
        if (C173300em.LIZ) {
            this.LJIIIZ = null;
            this.LJIIJJI = false;
        }
    }

    public final void LIZ(String segmentName, long j) {
        Intrinsics.checkNotNullParameter(segmentName, "segmentName");
        if (j <= 0) {
            return;
        }
        this.LJ.put(segmentName, Long.valueOf(j));
    }

    public FeedStreamSegmentTrace(Fragment mFragment, Aweme aweme) {
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.LIZ = mFragment;
        this.LIZIZ = aweme;
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
        this.LJFF = -1L;
        this.LJI = 0;
        this.LJIIIIZZ = -1L;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(815));
    }

    public final String LIZJ(String str, String str2) {
        if (!this.LJ.containsKey(str) || !this.LJ.containsKey(str2)) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Long l = this.LJ.get(str);
        Long l2 = this.LJ.get(str2);
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        Intrinsics.checkNotNull(l2);
        if (jLongValue > l2.longValue()) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return String.valueOf(l2.longValue() - l.longValue());
    }

    public static void LIZLLL(FeedStreamSegmentTrace feedStreamSegmentTrace, boolean z, Integer num, String str, LivePlayerView livePlayerView) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (feedStreamSegmentTrace.LIZ.isResumed()) {
            feedStreamSegmentTrace.LJI = num;
            feedStreamSegmentTrace.LJII = str;
            feedStreamSegmentTrace.LIZJ = true;
            feedStreamSegmentTrace.LJFF = jCurrentTimeMillis;
            feedStreamSegmentTrace.LJIIIZ = livePlayerView;
            feedStreamSegmentTrace.LJIIJJI = false;
            if (!z) {
                feedStreamSegmentTrace.LJ.clear();
                feedStreamSegmentTrace.LIZLLL.clear();
                feedStreamSegmentTrace.LIZ("start_pull_stream", feedStreamSegmentTrace.LJIIIIZZ);
                feedStreamSegmentTrace.LIZ("start_enter_room", feedStreamSegmentTrace.LJFF);
                return;
            }
            feedStreamSegmentTrace.LIZ("start_pull_stream", feedStreamSegmentTrace.LJIIIIZZ);
            feedStreamSegmentTrace.LIZ("start_enter_room", feedStreamSegmentTrace.LJFF);
            feedStreamSegmentTrace.LIZIZ();
        }
    }
}
