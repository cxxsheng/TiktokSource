package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.bean.episode;

import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public final class EpisodeInfo extends Episode {

    @SerializedName("progress")
    public int progress;

    public final int getProgress() {
        return this.progress;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }
}
