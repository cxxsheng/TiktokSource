package com.bytedance.bdp.appbase.base.log;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes4.dex */
public class BdpAppContextLogger {
    public String LIZ = "";
    public final String LIZIZ;

    public String getLastErrorLog() {
        return this.LIZ;
    }

    public String getShortId() {
        return this.LIZIZ;
    }

    public BdpAppContextLogger(String str) {
        this.LIZIZ = str.length() > 6 ? str.substring(0, 6) : str;
    }

    public void i(String str, String str2) {
        BdpLogger.i(str, this.LIZIZ, str2);
    }

    public void e(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        this.LIZ = StringBuilderCache.release(sb);
        BdpLogger.e(str, this.LIZIZ, str2);
    }

    public void i(String str, String str2, String str3) {
        BdpLogger.i(str, this.LIZIZ, str3, str2);
    }

    public void e(String str, String str2, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        this.LIZ = StringBuilderCache.release(sb);
        BdpLogger.e(str, this.LIZIZ, str2, th);
    }

    public void e(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        this.LIZ = StringBuilderCache.release(sb);
        BdpLogger.e(str, this.LIZIZ, str3, str2);
    }

    public void e(String str, String str2, Throwable th, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        this.LIZ = StringBuilderCache.release(sb);
        BdpLogger.e(str, this.LIZIZ, str3, str2, th);
    }
}
