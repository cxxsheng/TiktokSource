package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class NetMyPlaylistState {

    @SerializedName("is_collected")
    public boolean isCollected;

    @SerializedName("is_public")
    public boolean isPublic;

    public final boolean isCollected() {
        return this.isCollected;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    public final void setCollected(boolean z) {
        this.isCollected = z;
    }

    public final void setPublic(boolean z) {
        this.isPublic = z;
    }
}
