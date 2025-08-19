package com.ss.android.ugc.aweme.familiar.canvas;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class UploadContext implements Serializable {
    public final String authorNickname;
    public final String musicName;
    public final String shareFrom;
    public final StorySourceType storySourceType;

    public final UploadContext copy(StorySourceType storySourceType, String str, String str2, String str3) {
        return new UploadContext(storySourceType, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadContext)) {
            return false;
        }
        UploadContext uploadContext = (UploadContext) obj;
        return Intrinsics.areEqual(this.storySourceType, uploadContext.storySourceType) && Intrinsics.areEqual(this.shareFrom, uploadContext.shareFrom) && Intrinsics.areEqual(this.authorNickname, uploadContext.authorNickname) && Intrinsics.areEqual(this.musicName, uploadContext.musicName);
    }

    public int hashCode() {
        StorySourceType storySourceType = this.storySourceType;
        int iHashCode = (storySourceType == null ? 0 : storySourceType.hashCode()) * 31;
        String str = this.shareFrom;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.authorNickname;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.musicName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadContext(storySourceType=");
        sb.append(this.storySourceType);
        sb.append(", shareFrom=");
        sb.append(this.shareFrom);
        sb.append(", authorNickname=");
        sb.append(this.authorNickname);
        sb.append(", musicName=");
        sb.append(this.musicName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorNickname() {
        return this.authorNickname;
    }

    public final String getMusicName() {
        return this.musicName;
    }

    public final String getShareFrom() {
        return this.shareFrom;
    }

    public final StorySourceType getStorySourceType() {
        return this.storySourceType;
    }

    public UploadContext() {
        this(null, null, null, null);
    }

    public UploadContext(StorySourceType storySourceType, String str, String str2, String str3) {
        this.storySourceType = storySourceType;
        this.shareFrom = str;
        this.authorNickname = str2;
        this.musicName = str3;
    }
}
