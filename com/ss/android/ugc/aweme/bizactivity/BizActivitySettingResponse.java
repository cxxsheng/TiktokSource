package com.ss.android.ugc.aweme.bizactivity;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes53.dex */
public class BizActivitySettingResponse extends BaseResponse {

    @SerializedName("evening_party_struct")
    public BizActivitySettingBean a;

    public static class BizActivitySettingBean extends BaseResponse {

        @SerializedName("h5_url")
        public String a;

        @SerializedName("room_id")
        public long b;

        @SerializedName("live_time_interval")
        public long c;

        @SerializedName("refresh_interval")
        public long d;

        @SerializedName("fold_image")
        public UrlModel e;

        @SerializedName("unfold_image")
        public UrlModel f;

        @SerializedName("display_image")
        public UrlModel g;

        @SerializedName("is_begin")
        public boolean h;

        @SerializedName("is_end")
        public boolean i;
    }
}
