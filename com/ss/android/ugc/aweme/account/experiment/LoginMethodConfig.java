package com.ss.android.ugc.aweme.account.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes13.dex */
public final class LoginMethodConfig implements Serializable {

    @SerializedName("fail")
    public String fail;

    @SerializedName("manual")
    public String manual;

    @SerializedName("name")
    public String name;

    public final String getFail() {
        return this.fail;
    }

    public final String getManual() {
        return this.manual;
    }

    public final String getName() {
        return this.name;
    }

    public final void setFail(String str) {
        this.fail = str;
    }

    public final void setManual(String str) {
        this.manual = str;
    }

    public final void setName(String str) {
        this.name = str;
    }
}
