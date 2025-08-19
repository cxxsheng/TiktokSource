package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CommonSettingData {

    @SerializedName("appid")
    public final String LIZ;

    @SerializedName("enable_report_log")
    public final boolean LIZIZ;

    @SerializedName("report_log_delay")
    public final long LIZJ;

    @SerializedName("volume_report_interval")
    public final int LIZLLL;

    @SerializedName("enable_report_tech")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonSettingData)) {
            return false;
        }
        CommonSettingData commonSettingData = (CommonSettingData) obj;
        return Intrinsics.areEqual(this.LIZ, commonSettingData.LIZ) && this.LIZIZ == commonSettingData.LIZIZ && this.LIZJ == commonSettingData.LIZJ && this.LIZLLL == commonSettingData.LIZLLL && this.LJ == commonSettingData.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        return ((((((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonSettingData(appID=");
        sb.append(this.LIZ);
        sb.append(", enableReportLog=");
        sb.append(this.LIZIZ);
        sb.append(", reportLogDelay=");
        sb.append(this.LIZJ);
        sb.append(", volumeReportInterval=");
        sb.append(this.LIZLLL);
        sb.append(", enableReportTech=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final long getReportLogDelay() {
        return this.LIZJ;
    }

    public final int getVolumeReportInterval() {
        return this.LIZLLL;
    }

    public CommonSettingData() {
        this("douyin_im_input_stream", true, 1000L, CameraPositionSearchWaitTime.DEFAULT, true);
    }

    public CommonSettingData(String str, boolean z, long j, int i, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = z2;
    }
}
