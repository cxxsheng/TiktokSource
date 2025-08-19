package com.ss.bytertc.ktv.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class MusicInfo {
    public int climaxEndTime;
    public int climaxStartTime;
    public int duration;
    public boolean enableScore;
    public LyricStatus lyricStatus;
    public String musicId;
    public String musicName;
    public String posterUrl;
    public String singer;
    public long updateTimestamp;
    public String vendorId;
    public String vendorName;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Music{musicId='");
        sb.append(this.musicId);
        sb.append('\'');
        sb.append(", musicName='");
        sb.append(this.musicName);
        sb.append('\'');
        sb.append(", singer='");
        sb.append(this.singer);
        sb.append('\'');
        sb.append(", vendorId='");
        sb.append(this.vendorId);
        sb.append('\'');
        sb.append(", vendorName='");
        sb.append(this.vendorName);
        sb.append('\'');
        sb.append(", updateTimestamp=");
        sb.append(this.updateTimestamp);
        sb.append(", posterUrl='");
        sb.append(this.posterUrl);
        sb.append('\'');
        sb.append(", lyricStatus=");
        sb.append(this.lyricStatus);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", enableScore=");
        sb.append(this.enableScore);
        sb.append(", climaxStartTime=");
        sb.append(this.climaxStartTime);
        sb.append(", climaxEndTime=");
        sb.append(this.climaxEndTime);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MusicInfo(String str, String str2, String str3, String str4, String str5, long j, String str6, LyricStatus lyricStatus, int i, boolean z, int i2, int i3) {
        this.musicId = str;
        this.musicName = str2;
        this.singer = str3;
        this.vendorId = str4;
        this.vendorName = str5;
        this.updateTimestamp = j;
        this.posterUrl = str6;
        this.lyricStatus = lyricStatus;
        this.duration = i;
        this.enableScore = z;
        this.climaxStartTime = i2;
        this.climaxEndTime = i3;
    }
}
