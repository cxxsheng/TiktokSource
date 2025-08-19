package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class PreloadConfig implements Serializable {

    @SerializedName("experience")
    public TabPreloadConfig experience;

    @SerializedName("live")
    public TabPreloadConfig live;

    @SerializedName("mix")
    public TabPreloadConfig mix;

    @SerializedName("music")
    public TabPreloadConfig music;

    @SerializedName("poi")
    public TabPreloadConfig poi;

    @SerializedName("user")
    public TabPreloadConfig user;

    public final TabPreloadConfig getExperience() {
        return this.experience;
    }

    public final TabPreloadConfig getLive() {
        return this.live;
    }

    public final TabPreloadConfig getMix() {
        return this.mix;
    }

    public final TabPreloadConfig getMusic() {
        return this.music;
    }

    public final TabPreloadConfig getPoi() {
        return this.poi;
    }

    public final TabPreloadConfig getUser() {
        return this.user;
    }

    public final void setExperience(TabPreloadConfig tabPreloadConfig) {
        this.experience = tabPreloadConfig;
    }

    public final void setLive(TabPreloadConfig tabPreloadConfig) {
        this.live = tabPreloadConfig;
    }

    public final void setMix(TabPreloadConfig tabPreloadConfig) {
        this.mix = tabPreloadConfig;
    }

    public final void setMusic(TabPreloadConfig tabPreloadConfig) {
        this.music = tabPreloadConfig;
    }

    public final void setPoi(TabPreloadConfig tabPreloadConfig) {
        this.poi = tabPreloadConfig;
    }

    public final void setUser(TabPreloadConfig tabPreloadConfig) {
        this.user = tabPreloadConfig;
    }
}
