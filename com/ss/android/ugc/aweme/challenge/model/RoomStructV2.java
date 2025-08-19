package com.ss.android.ugc.aweme.challenge.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class RoomStructV2 implements Serializable {

    @SerializedName("rawdata")
    public String rawdata = "";

    public final String getRawdata() {
        return this.rawdata;
    }

    public final void setRawdata(String str) {
        this.rawdata = str;
    }
}
