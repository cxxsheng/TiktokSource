package com.ss.android.ugc.aweme.im.sdk.model;

import X.C505190Jko;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes53.dex */
public final class ReadSwitchStateListResp extends BaseResponse {

    @SerializedName("current_user_switch")
    public final int a;

    @SerializedName("msg_ids_resp")
    public final List<C505190Jko> b;

    public final int LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<C505190Jko> LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public ReadSwitchStateListResp(int i, List<C505190Jko> list) {
        this.a = i;
        this.b = list;
    }
}
