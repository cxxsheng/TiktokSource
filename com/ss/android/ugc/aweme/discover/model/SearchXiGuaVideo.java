package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public final class SearchXiGuaVideo implements Serializable {

    @SerializedName("position")
    public List<? extends Position> position;

    @SerializedName("video_info")
    public XiGuaVideo video;

    public final List<Position> getPosition() {
        return this.position;
    }

    public final XiGuaVideo getVideo() {
        return this.video;
    }

    public final void setPosition(List<? extends Position> list) {
        this.position = list;
    }

    public final void setVideo(XiGuaVideo xiGuaVideo) {
        this.video = xiGuaVideo;
    }
}
