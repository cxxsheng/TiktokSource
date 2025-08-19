package com.bytedance.android.xr.ringtone.net.data.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;

/* loaded from: classes5.dex */
public final class XrRingToneRecommendResponse extends XrRingToneBaseResponse {

    @SerializedName("music_list")
    public List<? extends Music> c;

    @SerializedName("has_more")
    public final boolean d;

    @SerializedName("cursor")
    public final int e = -1;

    @SerializedName("music_type")
    public final int f = -1;

    public final int getCursor() {
        return this.e;
    }

    public final boolean getHasMore() {
        return this.d;
    }

    public final List<Music> getMusicList() {
        return this.c;
    }
}
