package com.ss.android.ugc.flow.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VideoMessageParam {
    public final String album;
    public final String authorAvatar;
    public final String authorId;
    public final String authorName;
    public final Integer awemeType;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoMessageParam)) {
            return false;
        }
        VideoMessageParam videoMessageParam = (VideoMessageParam) obj;
        return Intrinsics.areEqual(this.album, videoMessageParam.album) && Intrinsics.areEqual(this.authorId, videoMessageParam.authorId) && Intrinsics.areEqual(this.authorName, videoMessageParam.authorName) && Intrinsics.areEqual(this.authorAvatar, videoMessageParam.authorAvatar) && Intrinsics.areEqual(this.awemeType, videoMessageParam.awemeType);
    }

    public final int hashCode() {
        String str = this.album;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authorId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.authorAvatar;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.awemeType;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoMessageParam(album=");
        sb.append(this.album);
        sb.append(", authorId=");
        sb.append(this.authorId);
        sb.append(", authorName=");
        sb.append(this.authorName);
        sb.append(", authorAvatar=");
        sb.append(this.authorAvatar);
        sb.append(", awemeType=");
        sb.append(this.awemeType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAlbum() {
        return this.album;
    }

    public final String getAuthorAvatar() {
        return this.authorAvatar;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public VideoMessageParam() {
        this("", "", "", "", 0);
    }

    public VideoMessageParam(String str, String str2, String str3, String str4, Integer num) {
        this.album = str;
        this.authorId = str2;
        this.authorName = str3;
        this.authorAvatar = str4;
        this.awemeType = num;
    }
}
