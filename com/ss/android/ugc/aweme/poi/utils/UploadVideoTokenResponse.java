package com.ss.android.ugc.aweme.poi.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class UploadVideoTokenResponse implements Serializable {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("video_config")
    public final LifeRateUploadVideoConfigStruct videoConfig;

    public final UploadVideoTokenResponse copy(int i, String str, LifeRateUploadVideoConfigStruct lifeRateUploadVideoConfigStruct) {
        return new UploadVideoTokenResponse(i, str, lifeRateUploadVideoConfigStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadVideoTokenResponse)) {
            return false;
        }
        UploadVideoTokenResponse uploadVideoTokenResponse = (UploadVideoTokenResponse) obj;
        return this.statusCode == uploadVideoTokenResponse.statusCode && Intrinsics.areEqual(this.statusMsg, uploadVideoTokenResponse.statusMsg) && Intrinsics.areEqual(this.videoConfig, uploadVideoTokenResponse.videoConfig);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        LifeRateUploadVideoConfigStruct lifeRateUploadVideoConfigStruct = this.videoConfig;
        return iHashCode + (lifeRateUploadVideoConfigStruct != null ? lifeRateUploadVideoConfigStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadVideoTokenResponse(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", videoConfig=");
        sb.append(this.videoConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final LifeRateUploadVideoConfigStruct getVideoConfig() {
        return this.videoConfig;
    }

    public UploadVideoTokenResponse() {
        this(0, null, null);
    }

    public UploadVideoTokenResponse(int i, String str, LifeRateUploadVideoConfigStruct lifeRateUploadVideoConfigStruct) {
        this.statusCode = i;
        this.statusMsg = str;
        this.videoConfig = lifeRateUploadVideoConfigStruct;
    }
}
