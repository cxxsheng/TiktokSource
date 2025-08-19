package com.bytedance.android.shopping.anchorv3.guessulike.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class GuessULikeExtraInfo implements Serializable {

    @SerializedName("logid")
    public final String logId;

    @SerializedName("now")
    public final String now;

    public final String getLogId() {
        return this.logId;
    }

    public final String getNow() {
        return this.now;
    }
}
