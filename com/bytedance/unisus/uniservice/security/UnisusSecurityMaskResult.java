package com.bytedance.unisus.uniservice.security;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public final class UnisusSecurityMaskResult {
    public final int duration;
    public String maskedText;
    public final long matchedCount;
    public final long textLength;

    public final int getDuration() {
        return this.duration;
    }

    public final String getMaskedText() {
        return this.maskedText;
    }

    public final long getMatchedCount() {
        return this.matchedCount;
    }

    public final long getTextLength() {
        return this.textLength;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mask(matchedCount=");
        sb.append(this.matchedCount);
        sb.append(", ");
        sb.append("textLength=");
        sb.append(this.textLength);
        sb.append(", ");
        sb.append("duration=");
        sb.append(this.duration);
        sb.append(", ");
        sb.append(this.maskedText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setMaskedText(String str) {
        this.maskedText = str;
    }

    public UnisusSecurityMaskResult(String str, long j, long j2, int i) {
        this.maskedText = str;
        this.matchedCount = j;
        this.textLength = j2;
        this.duration = i;
    }
}
