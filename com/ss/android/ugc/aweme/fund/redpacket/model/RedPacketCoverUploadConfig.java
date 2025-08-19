package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes13.dex */
public final class RedPacketCoverUploadConfig implements Serializable {

    @SerializedName("image_conf")
    public RedPacketCoverUploadKeys imageConfig;

    @SerializedName("status_code")
    public String statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("video_conf")
    public RedPacketCoverUploadKeys videoConfig;

    public final RedPacketCoverUploadKeys getImageConfig() {
        return this.imageConfig;
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final RedPacketCoverUploadKeys getVideoConfig() {
        return this.videoConfig;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketCoverUploadConfig(videoConfig=");
        sb.append(this.videoConfig);
        sb.append(", imageConfig=");
        sb.append(this.imageConfig);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setImageConfig(RedPacketCoverUploadKeys redPacketCoverUploadKeys) {
        this.imageConfig = redPacketCoverUploadKeys;
    }

    public final void setStatusCode(String str) {
        this.statusCode = str;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setVideoConfig(RedPacketCoverUploadKeys redPacketCoverUploadKeys) {
        this.videoConfig = redPacketCoverUploadKeys;
    }
}
