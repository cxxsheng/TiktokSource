package com.ss.android.ugc.aweme.wavepublish.infini.autotest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class InfiniCreationAutoTestChecker$FinishAutoTestResult extends ModelChecker implements Serializable {

    @SerializedName("code")
    public Long code = 0L;

    @SerializedName("msg")
    public String msg = "";

    public final Long getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final void setCode(Long l) {
        this.code = l;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }
}
