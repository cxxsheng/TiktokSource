package com.ss.android.ugc.aweme.teen.profile.api.model;

import X.C086H;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes5.dex */
public final class TeenUserResponse extends BaseResponse {

    @SerializedName("log_pb")
    public final C086H a;

    @SerializedName("toast_back")
    public final int b;

    @SerializedName("user")
    public final TeenUserSelf c;

    public final TeenUserSelf LJJLIIIJLJLI() {
        return this.c;
    }

    public final int getAction() {
        return this.b;
    }

    public TeenUserResponse() {
        this(null, 0, null);
    }

    public TeenUserResponse(C086H c086h, int i, TeenUserSelf teenUserSelf) {
        this.a = c086h;
        this.b = i;
        this.c = teenUserSelf;
    }
}
