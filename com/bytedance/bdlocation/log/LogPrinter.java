package com.bytedance.bdlocation.log;

/* loaded from: classes41.dex */
public class LogPrinter implements Printer {
    public volatile boolean mEnable;

    @Override // com.bytedance.bdlocation.log.Printer
    public void d(String str, String str2, Throwable th) {
    }

    @Override // com.bytedance.bdlocation.log.Printer
    public void e(String str, String str2, Throwable th) {
    }

    @Override // com.bytedance.bdlocation.log.Printer
    public void i(String str, String str2, Throwable th) {
    }

    @Override // com.bytedance.bdlocation.log.Printer
    public void v(String str, String str2, Throwable th) {
    }

    @Override // com.bytedance.bdlocation.log.Printer
    public void w(String str, String str2, Throwable th) {
    }

    public void setEnable(boolean z) {
        this.mEnable = z;
    }
}
