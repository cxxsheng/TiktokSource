package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class OpenChooseMusicParam implements Serializable {
    public final String contentSource;
    public final String contentType;
    public final boolean isImageMusicOptEnable;
    public final boolean isManualControlLoopEnable;
    public final boolean isMusicLoop;
    public final boolean isRecommendClip;
    public final String musicEditedFrom;
    public final int musicStartTime;
    public final String notCutMusicId;

    public final OpenChooseMusicParam copy(boolean z, int i, boolean z2, String str, boolean z3, boolean z4, String str2, String str3, String str4) {
        return new OpenChooseMusicParam(z, i, z2, str, z3, z4, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenChooseMusicParam)) {
            return false;
        }
        OpenChooseMusicParam openChooseMusicParam = (OpenChooseMusicParam) obj;
        return this.isImageMusicOptEnable == openChooseMusicParam.isImageMusicOptEnable && this.musicStartTime == openChooseMusicParam.musicStartTime && this.isRecommendClip == openChooseMusicParam.isRecommendClip && Intrinsics.areEqual(this.musicEditedFrom, openChooseMusicParam.musicEditedFrom) && this.isMusicLoop == openChooseMusicParam.isMusicLoop && this.isManualControlLoopEnable == openChooseMusicParam.isManualControlLoopEnable && Intrinsics.areEqual(this.contentType, openChooseMusicParam.contentType) && Intrinsics.areEqual(this.contentSource, openChooseMusicParam.contentSource) && Intrinsics.areEqual(this.notCutMusicId, openChooseMusicParam.notCutMusicId);
    }

    public int hashCode() {
        int i = (((((this.isImageMusicOptEnable ? 1231 : 1237) * 31) + this.musicStartTime) * 31) + (this.isRecommendClip ? 1231 : 1237)) * 31;
        String str = this.musicEditedFrom;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.isMusicLoop ? 1231 : 1237)) * 31) + (this.isManualControlLoopEnable ? 1231 : 1237)) * 31;
        String str2 = this.contentType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contentSource;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.notCutMusicId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenChooseMusicParam(isImageMusicOptEnable=");
        sb.append(this.isImageMusicOptEnable);
        sb.append(", musicStartTime=");
        sb.append(this.musicStartTime);
        sb.append(", isRecommendClip=");
        sb.append(this.isRecommendClip);
        sb.append(", musicEditedFrom=");
        sb.append(this.musicEditedFrom);
        sb.append(", isMusicLoop=");
        sb.append(this.isMusicLoop);
        sb.append(", isManualControlLoopEnable=");
        sb.append(this.isManualControlLoopEnable);
        sb.append(", contentType=");
        sb.append(this.contentType);
        sb.append(", contentSource=");
        sb.append(this.contentSource);
        sb.append(", notCutMusicId=");
        sb.append(this.notCutMusicId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getMusicEditedFrom() {
        return this.musicEditedFrom;
    }

    public final int getMusicStartTime() {
        return this.musicStartTime;
    }

    public final String getNotCutMusicId() {
        return this.notCutMusicId;
    }

    public final boolean isImageMusicOptEnable() {
        return this.isImageMusicOptEnable;
    }

    public final boolean isManualControlLoopEnable() {
        return this.isManualControlLoopEnable;
    }

    public final boolean isMusicLoop() {
        return this.isMusicLoop;
    }

    public final boolean isRecommendClip() {
        return this.isRecommendClip;
    }

    public OpenChooseMusicParam() {
        this(false, 0, false, null, false, false, null, null, null);
    }

    public OpenChooseMusicParam(boolean z, int i, boolean z2, String str, boolean z3, boolean z4, String str2, String str3, String str4) {
        this.isImageMusicOptEnable = z;
        this.musicStartTime = i;
        this.isRecommendClip = z2;
        this.musicEditedFrom = str;
        this.isMusicLoop = z3;
        this.isManualControlLoopEnable = z4;
        this.contentType = str2;
        this.contentSource = str3;
        this.notCutMusicId = str4;
    }
}
