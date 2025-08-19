package com.ss.android.ugc.aweme.dsp.common.api.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;

/* loaded from: classes5.dex */
public final class MusicPlaylistVideoDownloadResponse extends MDBaseResponse {

    @SerializedName("schedule")
    public int b;

    @SerializedName("playlist_video_url")
    public UrlStruct c;

    @SerializedName("start_time")
    public int e;

    @SerializedName("task_id")
    public String a = "";

    @SerializedName("music_id")
    public String d = "";

    public final int LJJLIIIJLJLI() {
        return this.b;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final UrlStruct LJJLIIJ() {
        return this.c;
    }

    public final String getMusicId() {
        return this.d;
    }

    public final String getTaskId() {
        return this.a;
    }
}
