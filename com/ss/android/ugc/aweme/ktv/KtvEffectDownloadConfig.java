package com.ss.android.ugc.aweme.ktv;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class KtvEffectDownloadConfig implements Serializable {

    @SerializedName("lyricStyleId")
    public final String lyricStyleId;

    @SerializedName("mvVideoTemplateId")
    public final String mvVideoTemplateId;

    @SerializedName("soundEffectId")
    public final String soundEffectId;

    public final KtvEffectDownloadConfig copy(String str, String str2, String str3) {
        return new KtvEffectDownloadConfig(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvEffectDownloadConfig)) {
            return false;
        }
        KtvEffectDownloadConfig ktvEffectDownloadConfig = (KtvEffectDownloadConfig) obj;
        return Intrinsics.areEqual(this.mvVideoTemplateId, ktvEffectDownloadConfig.mvVideoTemplateId) && Intrinsics.areEqual(this.lyricStyleId, ktvEffectDownloadConfig.lyricStyleId) && Intrinsics.areEqual(this.soundEffectId, ktvEffectDownloadConfig.soundEffectId);
    }

    public int hashCode() {
        String str = this.mvVideoTemplateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lyricStyleId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.soundEffectId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvEffectDownloadConfig(mvVideoTemplateId=");
        sb.append(this.mvVideoTemplateId);
        sb.append(", lyricStyleId=");
        sb.append(this.lyricStyleId);
        sb.append(", soundEffectId=");
        sb.append(this.soundEffectId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLyricStyleId() {
        return this.lyricStyleId;
    }

    public final String getMvVideoTemplateId() {
        return this.mvVideoTemplateId;
    }

    public final String getSoundEffectId() {
        return this.soundEffectId;
    }

    public KtvEffectDownloadConfig() {
        this("1123406", "1093800", "1093186");
    }

    public KtvEffectDownloadConfig(String str, String str2, String str3) {
        this.mvVideoTemplateId = str;
        this.lyricStyleId = str2;
        this.soundEffectId = str3;
    }
}
