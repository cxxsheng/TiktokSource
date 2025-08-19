package com.ss.cast.command.bean.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes38.dex */
public class EncryptGenericsCmd<T extends Cmd> {
    public BaseCmd<T> content;
    public int encrypt;

    public EncryptGenericsCmd() {
    }

    public BaseCmd getContent() {
        return this.content;
    }

    public int getEncrypt() {
        return this.encrypt;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EncryptCmd{encrypt=");
        sb.append(this.encrypt);
        sb.append(", content='");
        sb.append(this.content);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setContent(BaseCmd baseCmd) {
        this.content = baseCmd;
    }

    public void setEncrypt(int i) {
        this.encrypt = i;
    }

    public EncryptGenericsCmd(BaseCmd baseCmd) {
        this.content = baseCmd;
    }
}
