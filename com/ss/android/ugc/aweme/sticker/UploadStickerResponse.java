package com.ss.android.ugc.aweme.sticker;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;

/* loaded from: classes10.dex */
public final class UploadStickerResponse extends BaseNetResponse {

    @SerializedName("sticker_id")
    public long stickerId;

    public final long getStickerId() {
        return this.stickerId;
    }

    public final void setStickerId(long j) {
        this.stickerId = j;
    }
}
