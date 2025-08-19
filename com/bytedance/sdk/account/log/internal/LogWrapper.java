package com.bytedance.sdk.account.log.internal;

import X.InterfaceC803840VYl;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public final class LogWrapper {
    public final InterfaceC803840VYl LIZ;
    public final boolean LIZIZ;

    public static final class StacktraceThrowable extends Throwable {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogWrapper(isBeforeInit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LogWrapper(InterfaceC803840VYl interfaceC803840VYl, boolean z) {
        this.LIZ = interfaceC803840VYl;
        this.LIZIZ = z;
    }

    public final void LIZ(int i, String str, String str2, Throwable th) {
        String str3;
        String strValueOf;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            str3 = "X";
                        } else {
                            str3 = "E";
                        }
                    } else {
                        str3 = "W";
                    }
                } else {
                    str3 = "I";
                }
            } else {
                str3 = "D";
            }
        } else {
            str3 = "V";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDAccountSDK/");
        sb.append(str3);
        sb.append('/');
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LIZIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("(LogCalledBeforeInit) ");
            sb2.append(str2);
            strValueOf = StringBuilderCache.release(sb2);
        } else {
            strValueOf = String.valueOf(str2);
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            this.LIZ.e(strRelease, strValueOf, th);
                            return;
                        }
                        return;
                    }
                    this.LIZ.w(strRelease, strValueOf, th);
                    return;
                }
                this.LIZ.i(strRelease, strValueOf);
                return;
            }
            this.LIZ.d(strRelease, strValueOf);
            return;
        }
        this.LIZ.v(strRelease, strValueOf);
    }
}
