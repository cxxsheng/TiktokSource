package com.ss.android.ugc.aweme.ai.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class AiStreamCommandData {

    @SerializedName("args")
    public AiStreamCommandArgs args;

    @SerializedName("cmd")
    public String cmd;

    @SerializedName("data")
    public Object data;

    public final AiStreamCommandArgs getArgs() {
        return this.args;
    }

    public final String getCmd() {
        return this.cmd;
    }

    public final Object getData() {
        return this.data;
    }

    public final void setArgs(AiStreamCommandArgs aiStreamCommandArgs) {
        this.args = aiStreamCommandArgs;
    }

    public final void setCmd(String str) {
        this.cmd = str;
    }

    public final void setData(Object obj) {
        this.data = obj;
    }
}
