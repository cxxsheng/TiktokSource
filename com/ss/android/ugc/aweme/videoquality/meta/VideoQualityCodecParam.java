package com.ss.android.ugc.aweme.videoquality.meta;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class VideoQualityCodecParam {
    public final String hardWareEncode;
    public final String hwbps;
    public final String resolution;
    public final String softWareDecode;

    public final VideoQualityCodecParam copy(String str, String str2, String str3, String str4) {
        return new VideoQualityCodecParam(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoQualityCodecParam)) {
            return false;
        }
        VideoQualityCodecParam videoQualityCodecParam = (VideoQualityCodecParam) obj;
        return Intrinsics.areEqual(this.hwbps, videoQualityCodecParam.hwbps) && Intrinsics.areEqual(this.softWareDecode, videoQualityCodecParam.softWareDecode) && Intrinsics.areEqual(this.hardWareEncode, videoQualityCodecParam.hardWareEncode) && Intrinsics.areEqual(this.resolution, videoQualityCodecParam.resolution);
    }

    public int hashCode() {
        String str = this.hwbps;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.softWareDecode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.hardWareEncode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.resolution;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoQualityCodecParam(hwbps=");
        sb.append(this.hwbps);
        sb.append(", softWareDecode=");
        sb.append(this.softWareDecode);
        sb.append(", hardWareEncode=");
        sb.append(this.hardWareEncode);
        sb.append(", resolution=");
        sb.append(this.resolution);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHardWareEncode() {
        return this.hardWareEncode;
    }

    public final String getHwbps() {
        return this.hwbps;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final String getSoftWareDecode() {
        return this.softWareDecode;
    }

    public VideoQualityCodecParam() {
        this(null, null, null, null);
    }

    public VideoQualityCodecParam(String str, String str2, String str3, String str4) {
        this.hwbps = str;
        this.softWareDecode = str2;
        this.hardWareEncode = str3;
        this.resolution = str4;
    }
}
