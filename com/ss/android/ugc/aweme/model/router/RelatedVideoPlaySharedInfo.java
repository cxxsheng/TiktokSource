package com.ss.android.ugc.aweme.model.router;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RelatedVideoPlaySharedInfo implements Serializable {
    public transient boolean a;
    public transient boolean b;
    public transient List<RelatedVideoPlaySharedInfo> d;

    @SerializedName("ignore_first_video_play")
    public boolean ignoreFirstVideoPlay;

    @SerializedName("aid")
    public String aid = "";

    @SerializedName("is_paused")
    public Boolean isPaused = Boolean.FALSE;

    @SerializedName("speed")
    public Float speed = Float.valueOf(1.0f);

    @SerializedName("position")
    public Long position = 0L;
    public transient String c = "";

    public final String getAid() {
        return this.aid;
    }

    public final String getHighlightItemId() {
        return this.c;
    }

    public final List<RelatedVideoPlaySharedInfo> getHistoryPlayList() {
        return this.d;
    }

    public final boolean getIgnoreFirstVideoPlay() {
        return this.ignoreFirstVideoPlay;
    }

    public final Long getPosition() {
        return this.position;
    }

    public final boolean getSingleEpisodeRepeated() {
        return this.b;
    }

    public final Float getSpeed() {
        return this.speed;
    }

    public final Boolean isPaused() {
        return this.isPaused;
    }

    public final boolean isTryoutShowing() {
        return this.a;
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setHistoryPlayList(List<RelatedVideoPlaySharedInfo> list) {
        this.d = list;
    }

    public final void setIgnoreFirstVideoPlay(boolean z) {
        this.ignoreFirstVideoPlay = z;
    }

    public final void setPaused(Boolean bool) {
        this.isPaused = bool;
    }

    public final void setPosition(Long l) {
        this.position = l;
    }

    public final void setSingleEpisodeRepeated(boolean z) {
        this.b = z;
    }

    public final void setSpeed(Float f) {
        this.speed = f;
    }

    public final void setTryoutShowing(boolean z) {
        this.a = z;
    }

    public final void setHighlightItemId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }
}
