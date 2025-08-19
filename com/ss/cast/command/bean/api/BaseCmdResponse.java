package com.ss.cast.command.bean.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class BaseCmdResponse<T extends Cmd> extends BaseCmd<T> {

    @SerializedName("code")
    public int code;

    @SerializedName("msg")
    public String msg;

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    @Override // com.ss.cast.command.bean.api.BaseCmd
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseCmdResponse{code=");
        sb.append(this.code);
        sb.append(", msg='");
        sb.append(this.msg);
        sb.append('\'');
        sb.append(", body=");
        sb.append(this.body);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BaseCmdResponse(String str) {
        super(str);
        this.code = 0;
        this.msg = "";
    }

    public BaseCmdResponse(String str, int i, String str2) {
        super(str);
        this.code = i;
        this.msg = str2;
    }
}
