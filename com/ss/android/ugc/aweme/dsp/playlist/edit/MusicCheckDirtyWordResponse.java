package com.ss.android.ugc.aweme.dsp.playlist.edit;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes5.dex */
public final class MusicCheckDirtyWordResponse extends BaseResponse {

    @SerializedName("is_passed")
    public boolean a;

    public final boolean LJJLIIIJLJLI() {
        return this.a;
    }

    public final void LJJLIIIJLLLLLLLZ(boolean z) {
        this.a = z;
    }
}
