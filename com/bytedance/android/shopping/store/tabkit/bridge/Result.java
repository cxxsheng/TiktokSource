package com.bytedance.android.shopping.store.tabkit.bridge;

import X.C604050Nfs;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class Result implements Serializable {
    public static final C604050Nfs Companion = new Object() { // from class: X.0Nfs
    };

    @SerializedName("error_msg")
    public String errorMsg;

    @SerializedName("success")
    public boolean success;

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }
}
