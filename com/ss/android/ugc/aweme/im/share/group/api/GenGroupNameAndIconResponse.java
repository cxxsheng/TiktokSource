package com.ss.android.ugc.aweme.im.share.group.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes5.dex */
public final class GenGroupNameAndIconResponse extends BaseResponse {

    @SerializedName("group_name")
    public final String a;

    @SerializedName("group_icon")
    public final String b;

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public GenGroupNameAndIconResponse() {
        this(null, null);
    }

    public GenGroupNameAndIconResponse(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
