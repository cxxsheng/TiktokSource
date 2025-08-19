package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class SearchPullFeedbackOptions {

    @SerializedName("top_tab")
    public List<String> topTab = new ArrayList();

    @SerializedName("user_tab")
    public List<String> userTab = new ArrayList();

    @SerializedName("sound_tab")
    public List<String> soundTab = new ArrayList();

    @SerializedName("hashtag_tab")
    public List<String> hashtagTab = new ArrayList();

    @SerializedName("video_tab")
    public List<String> videoTab = new ArrayList();

    public List<String> getHashtagTab() {
        return this.hashtagTab;
    }

    public List<String> getSoundTab() {
        return this.soundTab;
    }

    public List<String> getTopTab() {
        return this.topTab;
    }

    public List<String> getUserTab() {
        return this.userTab;
    }

    public List<String> getVideoTab() {
        return this.videoTab;
    }
}
