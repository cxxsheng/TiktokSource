package com.ss.cast.command.bean.api;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class Cmd {
    public String cmd;

    public String getCmd() {
        return this.cmd;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cmd{cmd='");
        sb.append(this.cmd);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Cmd(String str) {
        this.cmd = str;
    }
}
