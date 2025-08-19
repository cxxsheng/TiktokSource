package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes51.dex */
public class TopicToast {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("schema")
    public String schema;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("toast_id")
    public String toastId;
}
