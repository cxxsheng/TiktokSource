package com.ss.android.ugc.aweme.miniluna.api;

import X.C2190761Ahr;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.GetTrackListResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.GetTrackResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.GetVideoResponse;
import io.reactivex.Observable;

/* loaded from: classes42.dex */
public interface TrackAndVideoApi {
    @POST("/luna/ug/track/info")
    Observable<GetTrackListResponse> getTrackListResponse(@Body C2190761Ahr c2190761Ahr);

    @POST("/luna/track_v2")
    Observable<GetTrackResponse> getTrackResponse(@Body GetTracksParam getTracksParam);

    @POST("/luna/video_v2")
    Observable<GetVideoResponse> getVideoResponse(@Body GetVideosParam getVideosParam);

    public static final class GetTracksParam {

        @SerializedName("media_type")
        public final String mediaType;

        @SerializedName("queue_type")
        public final String queueType;

        @SerializedName("need_show_diversion_anchor")
        public final String showCoverLunaAnchorScene;

        @SerializedName("track_id")
        public final String trackId;

        public final String getMediaType() {
            return this.mediaType;
        }

        public final String getQueueType() {
            return this.queueType;
        }

        public final String getShowCoverLunaAnchorScene() {
            return this.showCoverLunaAnchorScene;
        }

        public final String getTrackId() {
            return this.trackId;
        }

        public GetTracksParam(String str, String str2, String str3, String str4) {
            this.trackId = str;
            this.mediaType = str2;
            this.queueType = str3;
            this.showCoverLunaAnchorScene = str4;
        }
    }

    public static final class GetVideosParam {

        @SerializedName("type")
        public final String type;

        @SerializedName("video_id")
        public final String videoId;

        public final String getType() {
            return this.type;
        }

        public final String getVideoId() {
            return this.videoId;
        }

        public GetVideosParam(String str, String str2) {
            this.videoId = str;
            this.type = str2;
        }
    }
}
