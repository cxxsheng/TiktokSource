package com.ss.android.ugc.aweme.search.privacy;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class QueryPrivacySettingResponse implements Serializable {

    @SerializedName("data")
    public PrivacySettingModel data;

    @SerializedName("errcode")
    public int errcode;

    @SerializedName("message")
    public String message = "";

    public final PrivacySettingModel getData() {
        return this.data;
    }

    public final int getErrcode() {
        return this.errcode;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setData(PrivacySettingModel privacySettingModel) {
        this.data = privacySettingModel;
    }

    public final void setErrcode(int i) {
        this.errcode = i;
    }

    public final void setMessage(String str) {
        this.message = str;
    }
}
