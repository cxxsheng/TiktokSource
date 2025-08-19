package com.ss.android.ugc.aweme.discover.mixfeed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class DanmakuVideoInfo implements Serializable {

    @SerializedName("item_list")
    public List<? extends Aweme> danmakuVideos;

    public final List<Aweme> getDanmakuVideos() {
        return this.danmakuVideos;
    }

    public final void setDanmakuVideos(List<? extends Aweme> list) {
        this.danmakuVideos = list;
    }
}
