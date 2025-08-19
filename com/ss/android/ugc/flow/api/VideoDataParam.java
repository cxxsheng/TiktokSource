package com.ss.android.ugc.flow.api;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VideoDataParam {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoDataParam)) {
            return false;
        }
        VideoDataParam videoDataParam = (VideoDataParam) obj;
        return Intrinsics.areEqual(this.LIZ, videoDataParam.LIZ) && this.LIZIZ == videoDataParam.LIZIZ && Intrinsics.areEqual(this.LIZJ, videoDataParam.LIZJ) && Intrinsics.areEqual(this.LIZLLL, videoDataParam.LIZLLL) && Intrinsics.areEqual(this.LJ, videoDataParam.LJ) && Intrinsics.areEqual(this.LJFF, videoDataParam.LJFF) && Intrinsics.areEqual(this.LJI, videoDataParam.LJI) && this.LJII == videoDataParam.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (((((((((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoDataParam(itemId=");
        sb.append(this.LIZ);
        sb.append(", enterSession=");
        sb.append(this.LIZIZ);
        sb.append(", videoCover=");
        sb.append(this.LIZJ);
        sb.append(", videoAuthor=");
        sb.append(this.LIZLLL);
        sb.append(", videoTitle=");
        sb.append(this.LJ);
        sb.append(", authorId=");
        sb.append(this.LJFF);
        sb.append(", authorAvatar=");
        sb.append(this.LJI);
        sb.append(", duration=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorAvatar() {
        return this.LJI;
    }

    public final String getAuthorId() {
        return this.LJFF;
    }

    public final int getDuration() {
        return this.LJII;
    }

    public final long getEnterSession() {
        return this.LIZIZ;
    }

    public final String getItemId() {
        return this.LIZ;
    }

    public final String getVideoAuthor() {
        return this.LIZLLL;
    }

    public final String getVideoCover() {
        return this.LIZJ;
    }

    public final String getVideoTitle() {
        return this.LJ;
    }

    public VideoDataParam() {
        this(0, 0L, "", "", "", "", "", "");
    }

    public VideoDataParam(int i, long j, String str, String videoCover, String videoAuthor, String videoTitle, String authorId, String authorAvatar) {
        Intrinsics.checkNotNullParameter(videoCover, "videoCover");
        Intrinsics.checkNotNullParameter(videoAuthor, "videoAuthor");
        Intrinsics.checkNotNullParameter(videoTitle, "videoTitle");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(authorAvatar, "authorAvatar");
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = videoCover;
        this.LIZLLL = videoAuthor;
        this.LJ = videoTitle;
        this.LJFF = authorId;
        this.LJI = authorAvatar;
        this.LJII = i;
    }
}
