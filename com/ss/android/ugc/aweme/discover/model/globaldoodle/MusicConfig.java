package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes47.dex */
public final class MusicConfig implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("music_bar_display_threshold")
    public int musicBarDisplayThreshold = -1;

    public static final class Companion {
    }

    public final int getMusicBarDisplayThreshold() {
        return this.musicBarDisplayThreshold;
    }

    public final void setMusicBarDisplayThreshold(int i) {
        this.musicBarDisplayThreshold = i;
    }
}
