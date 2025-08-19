package com.bytedance.user.engagement.common.log;

/* loaded from: classes3.dex */
public class DefaultLogger implements ILogger {
    public boolean debuggable;

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public void d(String str) {
    }

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public void d(String str, String str2) {
    }

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public void e(String str) {
    }

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public void e(String str, String str2) {
    }

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public void e(String str, String str2, Throwable th) {
    }

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public void i(String str) {
    }

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public void i(String str, String str2) {
    }

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public void i(String str, String str2, Throwable th) {
    }

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public void v(String str, String str2) {
    }

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public void w(String str, String str2) {
    }

    @Override // com.bytedance.user.engagement.common.log.ILogger
    public boolean debug() {
        return this.debuggable;
    }

    public void setDebug(boolean z) {
        this.debuggable = z;
    }
}
