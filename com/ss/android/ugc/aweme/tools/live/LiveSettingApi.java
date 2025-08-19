package com.ss.android.ugc.aweme.tools.live;

import bolts.Task;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import retrofit2.http.GET;

/* loaded from: classes47.dex */
public final class LiveSettingApi {

    public interface API {
        @GET("/aweme/v1/live/podcast/")
        Task<LiveSettingResponse> getLivePodCast();
    }

    public class LiveSettingResponse extends BaseResponse {

        @SerializedName("can_be_live_podcast")
        public boolean a;

        public LiveSettingResponse(LiveSettingApi liveSettingApi) {
        }
    }
}
