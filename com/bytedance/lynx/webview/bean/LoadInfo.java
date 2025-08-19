package com.bytedance.lynx.webview.bean;

import X.C21701119pe;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class LoadInfo extends C21701119pe {
    public Type c;
    public String d;

    /* loaded from: classes13.dex */
    public enum Type {
        USING,
        READY
    }

    @Override // X.C21701119pe
    public final Object clone() {
        return super.clone();
    }

    @Override // X.C21701119pe
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadInfo{mType=");
        sb.append(this.c);
        sb.append(", mHostAbi='");
        sb.append(this.d);
        sb.append('\'');
        sb.append('}');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public LoadInfo(String str, String str2, String str3) {
        super(str, str2);
        this.d = "32";
        this.c = Type.READY;
        this.d = str3;
    }
}
