package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class MusicSearchModel {
    public String album;
    public String allRate;
    public int duration;
    public String musicId;
    public String name;
    public String path;
    public String picBig;
    public String picHuge;
    public String picPremium;
    public String picSmall;
    public String singer;
    public String songId;
    public int source;
    public int sourcePlatform;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicModel{, songId='");
        sb.append(this.songId);
        sb.append('\'');
        sb.append(", path='");
        sb.append(this.path);
        sb.append('\'');
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", singer='");
        sb.append(this.singer);
        sb.append('\'');
        sb.append(", picPremium='");
        sb.append(this.picPremium);
        sb.append('\'');
        sb.append(", picHuge='");
        sb.append(this.picHuge);
        sb.append('\'');
        sb.append(", picBig='");
        sb.append(this.picBig);
        sb.append('\'');
        sb.append(", picSmall='");
        sb.append(this.picSmall);
        sb.append('\'');
        sb.append(", album='");
        sb.append(this.album);
        sb.append('\'');
        sb.append(", musicId='");
        sb.append(this.musicId);
        sb.append('\'');
        sb.append(", allRate='");
        sb.append(this.allRate);
        sb.append('\'');
        sb.append(", sourcePlatform=");
        sb.append(this.sourcePlatform);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
