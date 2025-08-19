package com.ss.android.ugc.aweme.simkit.model.builder;

import X.C13ZW;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.playerkit.model.MediaType;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes36.dex */
public class PlayerOptionsBuilder {
    public long duration;
    public String logLabel;
    public String meta;
    public C13ZW playerOptions = new C13ZW();
    public SimDataBuilder simDataBuilder;
    public List<JsonElement> videoThumbs;

    public SimDataBuilder setUpToBuilder() {
        this.simDataBuilder.set(this);
        return this.simDataBuilder;
    }

    public PlayerOptionsBuilder setDuration(long j) {
        this.duration = j;
        return this;
    }

    public PlayerOptionsBuilder setLogLabel(String str) {
        this.logLabel = str;
        return this;
    }

    public PlayerOptionsBuilder setMeta(String str) {
        this.meta = str;
        return this;
    }

    public PlayerOptionsBuilder setVideoThumbs(List<JsonElement> list) {
        this.videoThumbs = list;
        return this;
    }

    public PlayerOptionsBuilder setDecryptionKey(String str) {
        this.playerOptions.LJJJ = str;
        return this;
    }

    public PlayerOptionsBuilder setEncodedKey(String str) {
        this.playerOptions.LJJIZ = str;
        return this;
    }

    public PlayerOptionsBuilder setLoop(boolean z) {
        this.playerOptions.LIZIZ = z;
        return this;
    }

    public PlayerOptionsBuilder setLoopEndTime(int i) {
        this.playerOptions.LJIIZILJ = i;
        return this;
    }

    public PlayerOptionsBuilder setLoopStartTime(int i) {
        this.playerOptions.LJIILLIIL = i;
        return this;
    }

    public PlayerOptionsBuilder setMute(boolean z) {
        this.playerOptions.LJJIJL = z;
        return this;
    }

    public PlayerOptionsBuilder setNeedCookie(boolean z) {
        this.playerOptions.LJIJI = z;
        return this;
    }

    public PlayerOptionsBuilder setPerfEventParams(HashMap<String, Object> map) {
        this.playerOptions.LJIIJ = map;
        return this;
    }

    public PlayerOptionsBuilder setPreRenderListener(OnPreRenderListener onPreRenderListener) {
        this.playerOptions.LIZ = onPreRenderListener;
        return this;
    }

    public PlayerOptionsBuilder setSpeed(float f) {
        this.playerOptions.LIZJ = f;
        return this;
    }

    public PlayerOptionsBuilder setStartTime(int i) {
        this.playerOptions.LJIILL = i;
        return this;
    }

    public PlayerOptionsBuilder setSubTag(String str) {
        this.playerOptions.LJJI = str;
        return this;
    }

    public PlayerOptionsBuilder setTag(String str) {
        this.playerOptions.LJJ = str;
        return this;
    }

    public PlayerOptionsBuilder setUseSuperResolution(boolean z) {
        this.playerOptions.LJJIIJ = z;
        return this;
    }

    public PlayerOptionsBuilder(SimDataBuilder simDataBuilder) {
        this.simDataBuilder = simDataBuilder;
    }

    public PlayerOptionsBuilder setMediaType(MediaType mediaType) {
        boolean z;
        C13ZW c13zw = this.playerOptions;
        boolean z2 = true;
        if (mediaType == MediaType.VIDEO) {
            z = true;
        } else {
            z = false;
        }
        c13zw.LJIIL = z;
        if (mediaType != MediaType.AUDIO) {
            z2 = false;
        }
        c13zw.LJIIJJI = z2;
        return this;
    }
}
