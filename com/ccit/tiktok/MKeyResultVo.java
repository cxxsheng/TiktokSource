package com.ccit.tiktok;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public class MKeyResultVo {
    public int resultCode;
    public String resultDesc;

    public int getResultCode() {
        return this.resultCode;
    }

    public String getResultDesc() {
        return this.resultDesc;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MKeyResultVo{resultCode=");
        sb.append(this.resultCode);
        sb.append(", resultDesc='");
        sb.append(this.resultDesc);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setResultCode(int i) {
        this.resultCode = i;
    }

    public void setResultDesc(String str) {
        this.resultDesc = str;
    }
}
