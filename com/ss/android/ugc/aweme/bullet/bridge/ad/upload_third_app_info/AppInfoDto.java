package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AppInfoDto implements Serializable {

    @SerializedName("data")
    public final UploadThirdAppInfoRequestBody data;

    @SerializedName("local_retry_times")
    public final int localRetryTimes;

    public final AppInfoDto copy(int i, UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody) {
        return new AppInfoDto(i, uploadThirdAppInfoRequestBody);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppInfoDto)) {
            return false;
        }
        AppInfoDto appInfoDto = (AppInfoDto) obj;
        return this.localRetryTimes == appInfoDto.localRetryTimes && Intrinsics.areEqual(this.data, appInfoDto.data);
    }

    public int hashCode() {
        int i = this.localRetryTimes * 31;
        UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody = this.data;
        return i + (uploadThirdAppInfoRequestBody == null ? 0 : uploadThirdAppInfoRequestBody.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppInfoDto(localRetryTimes=");
        sb.append(this.localRetryTimes);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UploadThirdAppInfoRequestBody getData() {
        return this.data;
    }

    public final int getLocalRetryTimes() {
        return this.localRetryTimes;
    }

    public AppInfoDto() {
        this(0, null);
    }

    public AppInfoDto(int i, UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody) {
        this.localRetryTimes = i;
        this.data = uploadThirdAppInfoRequestBody;
    }
}
