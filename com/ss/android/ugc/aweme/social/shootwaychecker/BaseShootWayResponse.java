package com.ss.android.ugc.aweme.social.shootwaychecker;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import java.io.Serializable;

/* loaded from: classes17.dex */
public class BaseShootWayResponse extends ModelChecker implements Serializable {

    @SerializedName("code")
    public Integer code = 0;

    @SerializedName("msg")
    public String msg = "";

    public final Integer getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }
}
