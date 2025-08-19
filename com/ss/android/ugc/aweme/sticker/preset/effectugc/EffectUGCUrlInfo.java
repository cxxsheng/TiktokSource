package com.ss.android.ugc.aweme.sticker.preset.effectugc;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EffectUGCUrlInfo implements Serializable {

    @SerializedName("effect_id")
    public final String effectId;

    @SerializedName("file_url")
    public final FileUrlInfo fileUrl;

    @SerializedName("ugc_id")
    public final String ugcId;

    public final EffectUGCUrlInfo copy(String str, String str2, FileUrlInfo fileUrlInfo) {
        return new EffectUGCUrlInfo(str, str2, fileUrlInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectUGCUrlInfo)) {
            return false;
        }
        EffectUGCUrlInfo effectUGCUrlInfo = (EffectUGCUrlInfo) obj;
        return Intrinsics.areEqual(this.ugcId, effectUGCUrlInfo.ugcId) && Intrinsics.areEqual(this.effectId, effectUGCUrlInfo.effectId) && Intrinsics.areEqual(this.fileUrl, effectUGCUrlInfo.fileUrl);
    }

    public int hashCode() {
        String str = this.ugcId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.effectId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        FileUrlInfo fileUrlInfo = this.fileUrl;
        return iHashCode2 + (fileUrlInfo != null ? fileUrlInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectUGCUrlInfo(ugcId=");
        sb.append(this.ugcId);
        sb.append(", effectId=");
        sb.append(this.effectId);
        sb.append(", fileUrl=");
        sb.append(this.fileUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final FileUrlInfo getFileUrl() {
        return this.fileUrl;
    }

    public final String getUgcId() {
        return this.ugcId;
    }

    public EffectUGCUrlInfo() {
        this(null, null, null);
    }

    public EffectUGCUrlInfo(String str, String str2, FileUrlInfo fileUrlInfo) {
        this.ugcId = str;
        this.effectId = str2;
        this.fileUrl = fileUrlInfo;
    }
}
