package com.bytedance.android.monitorV2.entity;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes26.dex */
public class JSBError {
    public String bridgeName;
    public String errorActivity;
    public int errorCode;
    public String errorMessage;
    public String errorUrl;
    public String eventType;
    public int isSync;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSBError{isSync=");
        sb.append(this.isSync);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", eventType='");
        sb.append(this.eventType);
        sb.append('\'');
        sb.append(", errorMessage='");
        sb.append(this.errorMessage);
        sb.append('\'');
        sb.append(", bridgeName='");
        sb.append(this.bridgeName);
        sb.append('\'');
        sb.append(", errorUrl='");
        sb.append(this.errorUrl);
        sb.append('\'');
        sb.append(", errorActivity='");
        sb.append(this.errorActivity);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
