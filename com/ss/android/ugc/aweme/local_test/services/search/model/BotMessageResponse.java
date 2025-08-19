package com.ss.android.ugc.aweme.local_test.services.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class BotMessageResponse implements Serializable {

    @SerializedName("code")
    public final int code;

    @SerializedName("msg")
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public BotMessageResponse() {
        this(0, null);
    }

    public final boolean isSuccess() {
        if (this.code == 0) {
            return true;
        }
        return false;
    }

    public BotMessageResponse(int i, String str) {
        this.code = i;
        this.msg = str;
    }
}
