package com.bytedance.android.livesdkapi.depend.model.report;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes13.dex */
public class ReportReason {

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public long reasonId;

    @SerializedName("reason_str")
    public String reasonStr;
}
