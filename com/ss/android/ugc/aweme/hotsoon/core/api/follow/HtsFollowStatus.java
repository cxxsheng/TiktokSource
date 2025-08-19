package com.ss.android.ugc.aweme.hotsoon.core.api.follow;

import X.C21284518Bc;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public class HtsFollowStatus {

    @SerializedName("data")
    public C21284518Bc data;

    @SerializedName("status_code")
    public int statusCode = -1;

    public int getFollowStatus() {
        return this.data.LIZ;
    }
}
