package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public final class XrGameTerminateData {
    public final int terminate_type;

    public final XrGameTerminateData copy(int i) {
        return new XrGameTerminateData(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XrGameTerminateData) && this.terminate_type == ((XrGameTerminateData) obj).terminate_type;
    }

    public int hashCode() {
        return this.terminate_type;
    }

    public final int getTerminate_type() {
        return this.terminate_type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("terminate_type = ");
        sb.append(this.terminate_type);
        return StringBuilderCache.release(sb);
    }

    public XrGameTerminateData(int i) {
        this.terminate_type = i;
    }
}
