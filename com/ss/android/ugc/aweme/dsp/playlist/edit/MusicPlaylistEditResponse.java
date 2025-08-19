package com.ss.android.ugc.aweme.dsp.playlist.edit;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public final class MusicPlaylistEditResponse extends BaseResponse {

    @SerializedName("status_info")
    public SongListStatusInfo a;

    public final SongListStatusInfo LJJLIIIJLJLI() {
        return this.a;
    }

    public final void LJJLIIIJLLLLLLLZ(SongListStatusInfo songListStatusInfo) {
        this.a = songListStatusInfo;
    }
}
