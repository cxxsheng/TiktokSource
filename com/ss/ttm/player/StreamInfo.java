package com.ss.ttm.player;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public class StreamInfo {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final long LJIIIZ;
    public final int LJIIJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamInfo{mStreamType=");
        sb.append(this.LIZ);
        sb.append(", mStreamIndex=");
        sb.append(this.LIZIZ);
        sb.append(", mCodecName='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", mFrameRate=");
        sb.append(this.LIZLLL);
        sb.append(", mBitrate=");
        sb.append(this.LJ);
        sb.append(", mWidth=");
        sb.append(this.LJFF);
        sb.append(", mHeight=");
        sb.append(this.LJI);
        sb.append(", mSampleRate=");
        sb.append(this.LJII);
        sb.append(", mChannels=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mDuration=");
        sb.append(this.LJIIIZ);
        sb.append(", mRotation=");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public StreamInfo(int i, int i2, String str, int i3, int i4, int i5, int i6, int i7, int i8, long j, int i9) {
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = -1;
        this.LJII = -1;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1L;
        this.LJIIJ = -1;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
        this.LJIIIZ = j;
        this.LJIIJ = i9;
    }
}
