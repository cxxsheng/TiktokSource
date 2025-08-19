package com.ss.android.ugc.aweme.live.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes17.dex */
public class LiveCover extends BaseResponse {

    @SerializedName("room_cover")
    public UrlModel a;

    @SerializedName("room_cover_in_audit")
    public UrlModel b;

    @SerializedName("audit_status")
    public int c = -1;

    @SerializedName("days_interval_reminder")
    public int d;

    @SerializedName("last_modify_time")
    public long e;
}
