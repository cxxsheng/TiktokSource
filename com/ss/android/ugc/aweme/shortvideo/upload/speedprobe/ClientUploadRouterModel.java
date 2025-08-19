package com.ss.android.ugc.aweme.shortvideo.upload.speedprobe;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class ClientUploadRouterModel {

    @SerializedName("mode")
    public final int mode;

    @SerializedName("weight")
    public final int weight;

    public final int getMode() {
        return this.mode;
    }

    public final int getWeight() {
        return this.weight;
    }

    public ClientUploadRouterModel(int i, int i2) {
        this.mode = i;
        this.weight = i2;
    }
}
