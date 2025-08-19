package com.tt.miniapp.trust;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes43.dex */
public final class BdpDynamicAutoReleaseConfig {

    @SerializedName("release_card_when_not_show")
    public int releaseCardWhenNotShow = 1;

    @SerializedName("release_card_when_show")
    public int releaseCardWhenShow;

    public final int getReleaseCardWhenNotShow() {
        return this.releaseCardWhenNotShow;
    }

    public final int getReleaseCardWhenShow() {
        return this.releaseCardWhenShow;
    }

    public final void setReleaseCardWhenNotShow(int i) {
        this.releaseCardWhenNotShow = i;
    }

    public final void setReleaseCardWhenShow(int i) {
        this.releaseCardWhenShow = i;
    }
}
