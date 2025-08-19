package com.ss.cast.command.bean.api;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes38.dex */
public class EncryptCmd {
    public BaseCmd content;
    public int encrypt;

    public EncryptCmd() {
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

    public EncryptCmd(BaseCmd baseCmd) {
        this.content = baseCmd;
    }
}
