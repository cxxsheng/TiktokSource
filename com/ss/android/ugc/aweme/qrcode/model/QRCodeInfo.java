package com.ss.android.ugc.aweme.qrcode.model;

import X.C548720LXf;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes38.dex */
public class QRCodeInfo extends BaseResponse {

    @SerializedName("qrcode_url")
    public UrlModel a;

    @SerializedName("object_user_info")
    public C548720LXf b;

    @SerializedName("expire_at_sec")
    public long c;

    @SerializedName("event_extra")
    public String d;
    public transient long e;

    public final String LJJLIIIJLJLI() {
        return this.d;
    }

    public final long LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final C548720LXf LJJLIIJ() {
        return this.b;
    }

    public final UrlModel LJJLJ() {
        return this.a;
    }
}
