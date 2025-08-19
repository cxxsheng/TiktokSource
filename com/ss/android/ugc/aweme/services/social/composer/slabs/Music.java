package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;

/* loaded from: classes5.dex */
public class Music implements Slab, Serializable {
    public boolean asyncLoad;
    public String id;
    public boolean isImageBeat;
    public boolean isMute;
    public boolean loop;
    public com.ss.android.ugc.aweme.music.model.Music music;
    public ShootPlaylistAnchorConfig shootPlaylistAnchorConfig;
    public Integer start;
    public MusicType type;
    public boolean isEnable = true;
    public boolean isAuto = true;
    public boolean needLoad = true;

    public final boolean getAsyncLoad() {
        return this.asyncLoad;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final com.ss.android.ugc.aweme.music.model.Music getMusic() {
        return this.music;
    }

    public final boolean getNeedLoad() {
        return this.needLoad;
    }

    public final ShootPlaylistAnchorConfig getShootPlaylistAnchorConfig() {
        return this.shootPlaylistAnchorConfig;
    }

    public final Integer getStart() {
        return this.start;
    }

    public final MusicType getType() {
        return this.type;
    }

    public final boolean isAuto() {
        return this.isAuto;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final boolean isImageBeat() {
        return this.isImageBeat;
    }

    public final boolean isMute() {
        return this.isMute;
    }

    public final void setAsyncLoad(boolean z) {
        this.asyncLoad = z;
    }

    public final void setEnable(boolean z) {
        this.isEnable = z;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setImageBeat(boolean z) {
        this.isImageBeat = z;
    }

    public final void setLoop(boolean z) {
        this.loop = z;
    }

    public final void setMusic(com.ss.android.ugc.aweme.music.model.Music music) {
        this.music = music;
    }

    public final void setMute(boolean z) {
        this.isMute = z;
    }

    public final void setNeedLoad(boolean z) {
        this.needLoad = z;
    }

    public final void setShootPlaylistAnchorConfig(ShootPlaylistAnchorConfig shootPlaylistAnchorConfig) {
        this.shootPlaylistAnchorConfig = shootPlaylistAnchorConfig;
    }

    public final void setStart(Integer num) {
        this.start = num;
    }

    public final void setType(MusicType musicType) {
        this.type = musicType;
    }

    public final void setAuto(boolean z) {
        if (z) {
            this.id = null;
        }
        this.isAuto = z;
    }
}
