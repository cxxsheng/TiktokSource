package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ThirdMetaData implements Serializable {
    public String description;
    public String lvFunction;
    public String lvPrevious;
    public String musicId;
    public MusicInfo musicInfo;

    public final ThirdMetaData copy(String str, String str2, String str3, String str4, MusicInfo musicInfo) {
        return new ThirdMetaData(str, str2, str3, str4, musicInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThirdMetaData)) {
            return false;
        }
        ThirdMetaData thirdMetaData = (ThirdMetaData) obj;
        return Intrinsics.areEqual(this.description, thirdMetaData.description) && Intrinsics.areEqual(this.musicId, thirdMetaData.musicId) && Intrinsics.areEqual(this.lvPrevious, thirdMetaData.lvPrevious) && Intrinsics.areEqual(this.lvFunction, thirdMetaData.lvFunction) && Intrinsics.areEqual(this.musicInfo, thirdMetaData.musicInfo);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.musicId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lvPrevious;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lvFunction;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        MusicInfo musicInfo = this.musicInfo;
        return iHashCode4 + (musicInfo != null ? musicInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThirdMetaData(description=");
        sb.append(this.description);
        sb.append(", musicId=");
        sb.append(this.musicId);
        sb.append(", lvPrevious=");
        sb.append(this.lvPrevious);
        sb.append(", lvFunction=");
        sb.append(this.lvFunction);
        sb.append(", musicInfo=");
        sb.append(this.musicInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLvFunction() {
        return this.lvFunction;
    }

    public final String getLvPrevious() {
        return this.lvPrevious;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final MusicInfo getMusicInfo() {
        return this.musicInfo;
    }

    public ThirdMetaData() {
        this(null, null, null, null, null);
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setLvFunction(String str) {
        this.lvFunction = str;
    }

    public final void setLvPrevious(String str) {
        this.lvPrevious = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setMusicInfo(MusicInfo musicInfo) {
        this.musicInfo = musicInfo;
    }

    public ThirdMetaData(String str, String str2, String str3, String str4, MusicInfo musicInfo) {
        this.description = str;
        this.musicId = str2;
        this.lvPrevious = str3;
        this.lvFunction = str4;
        this.musicInfo = musicInfo;
    }
}
