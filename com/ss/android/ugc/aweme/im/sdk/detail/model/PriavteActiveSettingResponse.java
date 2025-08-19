package com.ss.android.ugc.aweme.im.sdk.detail.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes31.dex */
public final class PriavteActiveSettingResponse extends BaseResponse {

    @SerializedName("status_switch")
    public int a;

    @SerializedName("invisible_list")
    public List<String> b;

    @SerializedName("visible_list")
    public List<String> c;

    public final List<String> LJJLIIIJLJLI() {
        return this.b;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final List<String> LJJLIIJ() {
        return this.c;
    }
}
