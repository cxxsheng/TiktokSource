package com.bytedance.oscar.channel;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class BindUser {

    @SerializedName("operation")
    public String operation = "";

    @SerializedName("user")
    public String user = "";

    public final String getOperation() {
        return this.operation;
    }

    public final String getUser() {
        return this.user;
    }

    public final void setOperation(String str) {
        this.operation = str;
    }

    public final void setUser(String str) {
        this.user = str;
    }
}
