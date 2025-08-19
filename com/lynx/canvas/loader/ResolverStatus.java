package com.lynx.canvas.loader;

/* loaded from: classes47.dex */
public enum ResolverStatus {
    PENDING("Pending"),
    RESOLVED("Resolved"),
    REJECTED("Rejected");

    public final String status;

    @Override // java.lang.Enum
    public String toString() {
        return this.status;
    }

    ResolverStatus(String str) {
        this.status = str;
    }
}
