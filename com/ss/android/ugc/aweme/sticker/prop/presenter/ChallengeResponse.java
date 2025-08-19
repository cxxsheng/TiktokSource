package com.ss.android.ugc.aweme.sticker.prop.presenter;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class ChallengeResponse<T> implements Serializable {

    @SerializedName("data")
    public final T data;

    @SerializedName("err_no")
    public final int errorNo;

    @SerializedName("err_tips")
    public final String errorTips;

    public final T getData() {
        return this.data;
    }

    public final int getErrorNo() {
        return this.errorNo;
    }

    public final String getErrorTips() {
        return this.errorTips;
    }

    public ChallengeResponse() {
        this(-1, null, null);
    }

    public ChallengeResponse(int i, String str, T t2) {
        this.errorNo = i;
        this.errorTips = str;
        this.data = t2;
    }
}
