package com.bytedance.android.livesdk.record.admin;

import X.C941030aUE;
import com.bytedance.android.livehostapi.business.depend.share.GetAllSortedFansGroupResponse;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface AdminRecordApiService {
    @GET("/webcast/social/im/get_all_sorted_fans_group/")
    Observable<C941030aUE<GetAllSortedFansGroupResponse>> getAllSortedFansGroup(@QueryMap HashMap<String, String> map);

    @GET("/webcast/thirdparty/preview_draft/")
    Observable<C941030aUE<PreviewDraftInfo>> getSecretPlayAddress(@Query("draft_id") String str);

    @GET("/webcast/social/im/notify_fans_group_guide/")
    Observable<C941030aUE<Object>> notifyEffect(@QueryMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/room/handle_admin_record/")
    Observable<C941030aUE<Object>> notifyItemOperation(@FieldMap HashMap<String, String> map);

    public static final class PreviewDraftInfo {

        @SerializedName("play_url")
        public final String playUrl;

        public final String getPlayUrl() {
            return this.playUrl;
        }

        public PreviewDraftInfo(String playUrl) {
            Intrinsics.checkNotNullParameter(playUrl, "playUrl");
            this.playUrl = playUrl;
        }
    }
}
