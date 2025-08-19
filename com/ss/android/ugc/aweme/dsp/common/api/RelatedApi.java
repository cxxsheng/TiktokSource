package com.ss.android.ugc.aweme.dsp.common.api;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.FeedResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaPlayed;
import io.reactivex.Observable;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public interface RelatedApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<RelatedApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(214));
    }

    @POST("/luna/media/related")
    Observable<FeedResponse> getRelatedFeedResponse(@Body RelatedMediaParams relatedMediaParams);

    public static final class RelatedMediaParams {

        @SerializedName("artist_ids")
        public final Collection<String> artistIds;

        @SerializedName("first_req_time")
        public final long firstReqTime;

        @SerializedName("media_list")
        public final Collection<NetMedia> mediaList;

        @SerializedName("played_media")
        public final Collection<NetMediaPlayed> playedMedia;

        @SerializedName("req_count")
        public final int reqCount;

        @SerializedName("scene_name")
        public final String sceneName;

        public final Collection<String> getArtistIds() {
            return this.artistIds;
        }

        public final long getFirstReqTime() {
            return this.firstReqTime;
        }

        public final Collection<NetMedia> getMediaList() {
            return this.mediaList;
        }

        public final Collection<NetMediaPlayed> getPlayedMedia() {
            return this.playedMedia;
        }

        public final int getReqCount() {
            return this.reqCount;
        }

        public final String getSceneName() {
            return this.sceneName;
        }

        public RelatedMediaParams(Collection<NetMedia> collection, Collection<String> collection2, String str, Collection<NetMediaPlayed> collection3, int i, long j) {
            this.mediaList = collection;
            this.artistIds = collection2;
            this.sceneName = str;
            this.playedMedia = collection3;
            this.reqCount = i;
            this.firstReqTime = j;
        }
    }
}
