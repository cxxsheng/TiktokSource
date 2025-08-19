package com.bytedance.ies.bullet.kit.web;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes25.dex */
public final class WebLoadError extends Throwable {
    public final CharSequence description;
    public final int errorCode;
    public final CharSequence failingUrl;

    public final CharSequence getDescription() {
        return this.description;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final CharSequence getFailingUrl() {
        return this.failingUrl;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WebLoadError(int i, CharSequence charSequence, CharSequence charSequence2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebLoadError, errorCode: ");
        sb.append(i);
        sb.append(", desc: ");
        sb.append((Object) charSequence);
        sb.append(", failingUrl: ");
        sb.append((Object) charSequence2);
        super(StringBuilderCache.release(sb));
        this.errorCode = i;
        this.description = charSequence;
        this.failingUrl = charSequence2;
    }
}
