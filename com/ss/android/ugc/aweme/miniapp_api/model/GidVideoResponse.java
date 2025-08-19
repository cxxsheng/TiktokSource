package com.ss.android.ugc.aweme.miniapp_api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes30.dex */
public final class GidVideoResponse {

    @SerializedName("data")
    public Data data;

    @SerializedName("err_no")
    public int errCode;

    @SerializedName("message")
    public String msg;

    public static final class Data {

        @SerializedName("gid")
        public String gid;

        public String getGid() {
            return this.gid;
        }

        public void setGid(String str) {
            this.gid = str;
        }
    }

    public Data getData() {
        return this.data;
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setErrCode(int i) {
        this.errCode = i;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
