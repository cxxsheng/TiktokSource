package com.ss.android.ugc.aweme.friends.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class Params implements Serializable {

    @SerializedName("info")
    public String info;

    public final String getInfo() {
        return this.info;
    }

    public final void setInfo(String str) {
        this.info = str;
    }
}
