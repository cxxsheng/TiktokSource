package com.ss.android.ugc.aweme.shortvideo.rapidredpack;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class NewBaseResponse<DATA> {
    public DATA data;

    @SerializedName("err_no")
    public int errNo;

    @SerializedName("err_tips")
    public String errTips;

    public final DATA getData() {
        return this.data;
    }

    public final int getErrNo() {
        return this.errNo;
    }

    public final String getErrTips() {
        return this.errTips;
    }

    public final void setData(DATA data) {
        this.data = data;
    }

    public final void setErrNo(int i) {
        this.errNo = i;
    }

    public final void setErrTips(String str) {
        this.errTips = str;
    }
}
