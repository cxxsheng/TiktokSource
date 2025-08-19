package com.ss.android.ugc.aweme.choosemusic.list;

import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MusicListRequest implements Serializable {
    public ChooseMusicRequest chooseMusicRequest;
    public String enterFrom;
    public boolean isHot;
    public String musicClassId;
    public String musicClassName;

    public final ChooseMusicRequest getChooseMusicRequest() {
        return this.chooseMusicRequest;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getMusicClassId() {
        return this.musicClassId;
    }

    public final String getMusicClassName() {
        return this.musicClassName;
    }

    public final boolean isHot() {
        return this.isHot;
    }

    public final void setChooseMusicRequest(ChooseMusicRequest chooseMusicRequest) {
        this.chooseMusicRequest = chooseMusicRequest;
    }

    public final void setHot(boolean z) {
        this.isHot = z;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setMusicClassId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicClassId = str;
    }

    public final void setMusicClassName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicClassName = str;
    }

    public MusicListRequest(String musicClassId, String musicClassName, boolean z, String enterFrom, ChooseMusicRequest chooseMusicRequest) {
        Intrinsics.checkNotNullParameter(musicClassId, "musicClassId");
        Intrinsics.checkNotNullParameter(musicClassName, "musicClassName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.musicClassId = musicClassId;
        this.musicClassName = musicClassName;
        this.isHot = z;
        this.enterFrom = enterFrom;
        this.chooseMusicRequest = chooseMusicRequest;
    }
}
