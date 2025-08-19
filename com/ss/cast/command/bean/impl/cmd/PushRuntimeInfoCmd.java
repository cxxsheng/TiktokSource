package com.ss.cast.command.bean.impl.cmd;

import com.byted.cast.common.bean.ErrorInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class PushRuntimeInfoCmd extends Cmd {
    public ErrorInfo error;

    public ErrorInfo getError() {
        return this.error;
    }

    @Override // com.ss.cast.command.bean.api.Cmd
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cmd{cmd='PushRuntimeInfoCmd', error=");
        sb.append(this.error);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setError(ErrorInfo errorInfo) {
        this.error = errorInfo;
    }

    public PushRuntimeInfoCmd(ErrorInfo errorInfo) {
        super("PushRuntimeInfo");
        this.error = errorInfo;
    }
}
