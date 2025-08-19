package com.ss.android.ugc.aweme.contact.api.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class FetchUserMobileKeyResponse extends BaseResponse implements Serializable {

    @SerializedName("mkey")
    public String mkey;

    public final String getMkey() {
        return this.mkey;
    }

    public final void setMkey(String str) {
        this.mkey = str;
    }
}
