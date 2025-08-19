package com.ss.android.ugc.aweme.dsp.common.api.bean;

import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public final class MusicPlaylistSortResponse extends BaseResponse {
    public SongListInfo songListInfo;

    public final SongListInfo getSongListInfo() {
        return this.songListInfo;
    }

    public final void setSongListInfo(SongListInfo songListInfo) {
        this.songListInfo = songListInfo;
    }
}
