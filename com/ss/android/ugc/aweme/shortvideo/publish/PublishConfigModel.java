package com.ss.android.ugc.aweme.shortvideo.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes11.dex */
public final class PublishConfigModel extends BaseResponse {

    @SerializedName("vid_can_reuse")
    public boolean a;

    public final void LJJLIIIJLLLLLLLZ() {
        this.a = true;
    }

    public final boolean LJJLIIIJLJLI() {
        return this.a;
    }
}
