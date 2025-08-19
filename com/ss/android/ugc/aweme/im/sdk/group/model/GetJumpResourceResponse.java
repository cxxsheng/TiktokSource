package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes17.dex */
public final class GetJumpResourceResponse extends BaseResponse {

    @SerializedName("jump_resource")
    public String a;

    @SerializedName("conversation_id")
    public String b;

    @SerializedName("ext")
    public Map<String, String> c;

    public final Map<String, String> LJJLIIIJLJLI() {
        return this.c;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.a;
    }
}
