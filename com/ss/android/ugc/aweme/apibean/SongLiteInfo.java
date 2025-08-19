package com.ss.android.ugc.aweme.apibean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SongLiteInfo {

    @SerializedName("song_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("author_name")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SongLiteInfo)) {
            return false;
        }
        SongLiteInfo songLiteInfo = (SongLiteInfo) obj;
        return Intrinsics.areEqual(this.LIZ, songLiteInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, songLiteInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, songLiteInfo.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SongLiteInfo(songId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", authorName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSongId() {
        return this.LIZ;
    }

    public final String getTitle() {
        return this.LIZIZ;
    }

    public SongLiteInfo(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
