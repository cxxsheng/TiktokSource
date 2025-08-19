package com.ss.android.ugc.aweme.ttuploader.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes40.dex */
public final class UploadAuthKeyConfig extends BaseResponse {

    @SerializedName("video_config")
    public UploadVideoConfig a;

    @SerializedName("img_config")
    public UploadImageConfig b;

    public final UploadImageConfig LJJLIIIJLJLI() {
        return this.b;
    }
}
