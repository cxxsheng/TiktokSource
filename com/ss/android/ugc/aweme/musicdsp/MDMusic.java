package com.ss.android.ugc.aweme.musicdsp;

import X.C2198211Ats;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;

/* loaded from: classes42.dex */
public final class MDMusic extends Music {
    public static final C2198211Ats Companion = new Object() { // from class: X.1Ats
    };

    @SerializedName("cover_color_hsv")
    public HSVStruct coverColorHsv;

    @SerializedName("music_status")
    public String musicStatus;

    @SerializedName("permission")
    public MusicPermission permission;

    public final HSVStruct getCoverColorHsv() {
        return this.coverColorHsv;
    }

    public final String getMusicStatus() {
        return this.musicStatus;
    }

    public final MusicPermission getPermission() {
        return this.permission;
    }

    public final void setCoverColorHsv(HSVStruct hSVStruct) {
        this.coverColorHsv = hSVStruct;
    }

    public final void setMusicStatus(String str) {
        this.musicStatus = str;
    }

    public final void setPermission(MusicPermission musicPermission) {
        this.permission = musicPermission;
    }
}
