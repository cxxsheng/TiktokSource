package com.ss.android.ugc.aweme.services.clonex;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ResultData {
    public final String avatarId;
    public final String avatarPicPath;
    public final int avatarVersion;
    public final String emotionIcon;
    public final String emotionText;
    public final boolean isFirstCreate;
    public final Long submitReturnTime;

    public final ResultData copy(String avatarId, int i, String avatarPicPath, String str, String str2, boolean z, Long l) {
        Intrinsics.checkNotNullParameter(avatarId, "avatarId");
        Intrinsics.checkNotNullParameter(avatarPicPath, "avatarPicPath");
        return new ResultData(avatarId, i, avatarPicPath, str, str2, z, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResultData)) {
            return false;
        }
        ResultData resultData = (ResultData) obj;
        return Intrinsics.areEqual(this.avatarId, resultData.avatarId) && this.avatarVersion == resultData.avatarVersion && Intrinsics.areEqual(this.avatarPicPath, resultData.avatarPicPath) && Intrinsics.areEqual(this.emotionIcon, resultData.emotionIcon) && Intrinsics.areEqual(this.emotionText, resultData.emotionText) && this.isFirstCreate == resultData.isFirstCreate && Intrinsics.areEqual(this.submitReturnTime, resultData.submitReturnTime);
    }

    public int hashCode() {
        int iHashCode = ((((this.avatarId.hashCode() * 31) + this.avatarVersion) * 31) + this.avatarPicPath.hashCode()) * 31;
        String str = this.emotionIcon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.emotionText;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isFirstCreate ? 1231 : 1237)) * 31;
        Long l = this.submitReturnTime;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResultData(avatarId=");
        sb.append(this.avatarId);
        sb.append(", avatarVersion=");
        sb.append(this.avatarVersion);
        sb.append(", avatarPicPath=");
        sb.append(this.avatarPicPath);
        sb.append(", emotionIcon=");
        sb.append(this.emotionIcon);
        sb.append(", emotionText=");
        sb.append(this.emotionText);
        sb.append(", isFirstCreate=");
        sb.append(this.isFirstCreate);
        sb.append(", submitReturnTime=");
        sb.append(this.submitReturnTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvatarId() {
        return this.avatarId;
    }

    public final String getAvatarPicPath() {
        return this.avatarPicPath;
    }

    public final int getAvatarVersion() {
        return this.avatarVersion;
    }

    public final String getEmotionIcon() {
        return this.emotionIcon;
    }

    public final String getEmotionText() {
        return this.emotionText;
    }

    public final Long getSubmitReturnTime() {
        return this.submitReturnTime;
    }

    public final boolean isFirstCreate() {
        return this.isFirstCreate;
    }

    public ResultData() {
        this("", 0, "", null, null, false, null);
    }

    public ResultData(String avatarId, int i, String avatarPicPath, String str, String str2, boolean z, Long l) {
        Intrinsics.checkNotNullParameter(avatarId, "avatarId");
        Intrinsics.checkNotNullParameter(avatarPicPath, "avatarPicPath");
        this.avatarId = avatarId;
        this.avatarVersion = i;
        this.avatarPicPath = avatarPicPath;
        this.emotionIcon = str;
        this.emotionText = str2;
        this.isFirstCreate = z;
        this.submitReturnTime = l;
    }
}
