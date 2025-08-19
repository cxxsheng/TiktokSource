package com.ss.android.vesdk;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public class VEException extends RuntimeException {
    public String msgDes;
    public int ret;

    public String getMsgDes() {
        return this.msgDes;
    }

    public int getRetCd() {
        return this.ret;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VEException(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VESDK exception ret: ");
        sb.append(i);
        sb.append("msg: ");
        sb.append(str);
        super(StringBuilderCache.release(sb));
        this.ret = i;
        this.msgDes = str;
    }
}
