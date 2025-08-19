package com.ss.android.ugc.aweme.services.publish;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MobParam {
    public final String contentSource;
    public final String creationId;
    public final String enterFrom;
    public final String fileDurationMs;
    public final String originalResolution;
    public final String resolution;
    public final String shootEnterFrom;
    public final String shootWay;

    public final MobParam copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new MobParam(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MobParam)) {
            return false;
        }
        MobParam mobParam = (MobParam) obj;
        return Intrinsics.areEqual(this.enterFrom, mobParam.enterFrom) && Intrinsics.areEqual(this.shootWay, mobParam.shootWay) && Intrinsics.areEqual(this.creationId, mobParam.creationId) && Intrinsics.areEqual(this.contentSource, mobParam.contentSource) && Intrinsics.areEqual(this.fileDurationMs, mobParam.fileDurationMs) && Intrinsics.areEqual(this.resolution, mobParam.resolution) && Intrinsics.areEqual(this.originalResolution, mobParam.originalResolution) && Intrinsics.areEqual(this.shootEnterFrom, mobParam.shootEnterFrom);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shootWay;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.creationId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.contentSource;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.fileDurationMs;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.resolution;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.originalResolution;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.shootEnterFrom;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobParam(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", shootWay=");
        sb.append(this.shootWay);
        sb.append(", creationId=");
        sb.append(this.creationId);
        sb.append(", contentSource=");
        sb.append(this.contentSource);
        sb.append(", fileDurationMs=");
        sb.append(this.fileDurationMs);
        sb.append(", resolution=");
        sb.append(this.resolution);
        sb.append(", originalResolution=");
        sb.append(this.originalResolution);
        sb.append(", shootEnterFrom=");
        sb.append(this.shootEnterFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getFileDurationMs() {
        return this.fileDurationMs;
    }

    public final String getOriginalResolution() {
        return this.originalResolution;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public MobParam(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.enterFrom = str;
        this.shootWay = str2;
        this.creationId = str3;
        this.contentSource = str4;
        this.fileDurationMs = str5;
        this.resolution = str6;
        this.originalResolution = str7;
        this.shootEnterFrom = str8;
    }
}
