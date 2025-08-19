package com.ss.android.ugc.aweme.im;

import X.C0MHA;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes6.dex */
public final class ShootTogetherResponse extends BaseResponse {

    @SerializedName("play_id")
    public final Long a;

    @SerializedName("msg_id")
    public final Long b;

    @SerializedName("client_msg_id")
    public final String c;

    @SerializedName("dismiss_shoot_page")
    public final Boolean d;

    @SerializedName("time")
    public final C0MHA e;

    public final Long LJJLIIIJLJLI() {
        return this.b;
    }

    public final C0MHA LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final Boolean getDismissShootPage() {
        return this.d;
    }
}
