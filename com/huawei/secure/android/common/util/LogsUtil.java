package com.huawei.secure.android.common.util;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class LogsUtil {
    public static final Pattern a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    public static class a extends Throwable {
        public String a;
        public Throwable b;
        public Throwable c;

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.a;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            Throwable th = this.b;
            if (th == this) {
                return null;
            }
            return th;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable th = this.c;
            if (th == null) {
                return "";
            }
            String name = th.getClass().getName();
            if (this.a != null) {
                String strConcat = name.concat(": ");
                if (this.a.startsWith(strConcat)) {
                    return this.a;
                }
                new StringBuilder();
                return O.C(strConcat, this.a);
            }
            return name;
        }

        public void a(Throwable th) {
            this.b = th;
        }

        public a(Throwable th) {
            this.c = th;
        }

        public void a(String str) {
            this.a = str;
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (i % 2 == 0) {
                charArray[i] = '*';
            }
        }
        return new String(charArray);
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i = 1;
        if (1 == length) {
            return String.valueOf('*');
        }
        StringBuilder sb = new StringBuilder(length);
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (a.matcher(String.valueOf(cCharAt)).matches()) {
                if (i % 2 == 0) {
                    cCharAt = '*';
                }
                i++;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static Throwable a(Throwable th) {
        if (th == null) {
            return null;
        }
        a aVar = new a(th);
        aVar.setStackTrace(th.getStackTrace());
        aVar.a(b(th.getMessage()));
        Throwable cause = th.getCause();
        a aVar2 = aVar;
        while (cause != null) {
            a aVar3 = new a(cause);
            aVar3.setStackTrace(cause.getStackTrace());
            aVar3.a(b(cause.getMessage()));
            aVar2.a(aVar3);
            cause = cause.getCause();
            aVar2 = aVar3;
        }
        return aVar;
    }

    public static void d(String str, String str2) {
        TextUtils.isEmpty(str2);
    }

    public static void e(String str, String str2) {
        TextUtils.isEmpty(str2);
    }

    public static void i(String str, String str2) {
        TextUtils.isEmpty(str2);
    }

    public static void w(String str, String str2) {
        TextUtils.isEmpty(str2);
    }

    public static String a(String str, boolean z) {
        StringBuilder sb = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            if (z) {
                sb.append(a(str));
            } else {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static String a(String str, String str2) {
        StringBuilder sb = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(a(str2));
        }
        return sb.toString();
    }

    public static void d(String str, String str2, boolean z) {
        TextUtils.isEmpty(str2);
    }

    public static void e(String str, String str2, boolean z) {
        TextUtils.isEmpty(str2);
    }

    public static void i(String str, String str2, Throwable th) {
        TextUtils.isEmpty(str2);
    }

    public static void w(String str, String str2, Throwable th) {
        TextUtils.isEmpty(str2);
    }

    public static void d(String str, String str2, Throwable th) {
        TextUtils.isEmpty(str2);
    }

    public static void e(String str, String str2, Throwable th) {
        TextUtils.isEmpty(str2);
    }

    public static void i(String str, String str2, boolean z) {
        TextUtils.isEmpty(str2);
    }

    public static void w(String str, String str2, boolean z) {
        TextUtils.isEmpty(str2);
    }

    public static void d(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            TextUtils.isEmpty(str3);
        }
    }

    public static void e(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            TextUtils.isEmpty(str3);
        }
    }

    public static void i(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            TextUtils.isEmpty(str3);
        }
    }

    public static void w(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            TextUtils.isEmpty(str3);
        }
    }

    public static void d(String str, String str2, Throwable th, boolean z) {
        TextUtils.isEmpty(str2);
    }

    public static void e(String str, String str2, Throwable th, boolean z) {
        TextUtils.isEmpty(str2);
    }

    public static void i(String str, String str2, Throwable th, boolean z) {
        TextUtils.isEmpty(str2);
    }

    public static void w(String str, String str2, Throwable th, boolean z) {
        TextUtils.isEmpty(str2);
    }

    public static void d(String str, String str2, String str3, Throwable th) {
        if (TextUtils.isEmpty(str2)) {
            TextUtils.isEmpty(str3);
        }
    }

    public static void e(String str, String str2, String str3, Throwable th) {
        if (TextUtils.isEmpty(str2)) {
            TextUtils.isEmpty(str3);
        }
    }

    public static void i(String str, String str2, String str3, Throwable th) {
        if (TextUtils.isEmpty(str2)) {
            TextUtils.isEmpty(str3);
        }
    }

    public static void w(String str, String str2, String str3, Throwable th) {
        if (TextUtils.isEmpty(str2)) {
            TextUtils.isEmpty(str3);
        }
    }
}
