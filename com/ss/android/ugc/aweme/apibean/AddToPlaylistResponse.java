package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes42.dex */
public final class AddToPlaylistResponse extends BaseResponse {

    @SerializedName("exist_music_ids")
    public List<String> a;
    public SongListInfo b;

    public final List<String> LJJLIIIJLJLI() {
        return this.a;
    }

    public final void LJJLIIIJLLLLLLLZ(List<String> list) {
        this.a = list;
    }
}
