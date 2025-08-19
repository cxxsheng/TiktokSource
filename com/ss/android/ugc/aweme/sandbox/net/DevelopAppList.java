package com.ss.android.ugc.aweme.sandbox.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.sandbox.data.DevelopApp;
import java.util.List;

/* loaded from: classes40.dex */
public class DevelopAppList extends BaseResponse {

    @SerializedName("code")
    public int code;

    @SerializedName("data")
    public List<DevelopApp> data;

    @SerializedName("msg")
    public String msg;

    public int getCode() {
        return this.code;
    }

    public List<DevelopApp> getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setData(List<DevelopApp> list) {
        this.data = list;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
