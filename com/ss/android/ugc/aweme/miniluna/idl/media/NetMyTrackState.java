package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class NetMyTrackState {

    @SerializedName("is_collected")
    public Boolean isCollected;

    @SerializedName("is_hidden")
    public Boolean isHidden;

    public final Boolean isCollected() {
        return this.isCollected;
    }

    public final Boolean isHidden() {
        return this.isHidden;
    }

    public final void setCollected(Boolean bool) {
        this.isCollected = bool;
    }

    public final void setHidden(Boolean bool) {
        this.isHidden = bool;
    }
}
