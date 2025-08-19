package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class PreBindConfig implements Serializable {

    @SerializedName("experience")
    public TabPreBindConfig experience;

    @SerializedName("live")
    public TabPreBindConfig live;

    @SerializedName("mix")
    public TabPreBindConfig mix;

    @SerializedName("music")
    public TabPreBindConfig music;

    @SerializedName("poi")
    public TabPreBindConfig poi;

    @SerializedName("user")
    public TabPreBindConfig user;

    public final TabPreBindConfig getExperience() {
        return this.experience;
    }

    public final TabPreBindConfig getLive() {
        return this.live;
    }

    public final TabPreBindConfig getMix() {
        return this.mix;
    }

    public final TabPreBindConfig getMusic() {
        return this.music;
    }

    public final TabPreBindConfig getPoi() {
        return this.poi;
    }

    public final TabPreBindConfig getUser() {
        return this.user;
    }

    public final void setExperience(TabPreBindConfig tabPreBindConfig) {
        this.experience = tabPreBindConfig;
    }

    public final void setLive(TabPreBindConfig tabPreBindConfig) {
        this.live = tabPreBindConfig;
    }

    public final void setMix(TabPreBindConfig tabPreBindConfig) {
        this.mix = tabPreBindConfig;
    }

    public final void setMusic(TabPreBindConfig tabPreBindConfig) {
        this.music = tabPreBindConfig;
    }

    public final void setPoi(TabPreBindConfig tabPreBindConfig) {
        this.poi = tabPreBindConfig;
    }

    public final void setUser(TabPreBindConfig tabPreBindConfig) {
        this.user = tabPreBindConfig;
    }
}
