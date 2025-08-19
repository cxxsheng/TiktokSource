package com.bytedance.livesdk.profile.model;

import X.C931040aE7;
import X.C931100aED;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes16.dex */
public final class VSProgramAlbumResponse {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C931100aED albumExtra;

    @SerializedName("data")
    public C931040aE7 data;

    public final C931100aED getAlbumExtra() {
        return this.albumExtra;
    }

    public final C931040aE7 getData() {
        return this.data;
    }

    public final void setAlbumExtra(C931100aED c931100aED) {
        this.albumExtra = c931100aED;
    }

    public final void setData(C931040aE7 c931040aE7) {
        this.data = c931040aE7;
    }
}
