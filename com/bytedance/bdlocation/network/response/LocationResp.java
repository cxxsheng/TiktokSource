package com.bytedance.bdlocation.network.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes41.dex */
public class LocationResp {

    @SerializedName("data")
    public String data;

    @SerializedName("err_no")
    public int resultCode;

    @SerializedName("err_msg")
    public String resultMsg;

    @SerializedName("err_tip")
    public String resultTip;
    public String submitLogId;

    public String toMonitorString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationResp { resultCode = ");
        sb.append(this.resultCode);
        sb.append(", resultMsg = '");
        sb.append(this.resultMsg);
        sb.append('\'');
        sb.append(", resultTip = '");
        sb.append(this.resultTip);
        sb.append('\'');
        sb.append(", submitLogId = '");
        sb.append(this.submitLogId);
        sb.append('\'');
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationResp{resultCode=");
        sb.append(this.resultCode);
        sb.append(", resultMsg='");
        sb.append(this.resultMsg);
        sb.append('\'');
        sb.append(", resultTip='");
        sb.append(this.resultTip);
        sb.append('\'');
        sb.append(", data='");
        sb.append(this.data);
        sb.append('\'');
        sb.append(", submitLogId='");
        sb.append(this.submitLogId);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
