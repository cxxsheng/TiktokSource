package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetSocketAddress;

/* loaded from: classes3.dex */
public final class cd {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public String f286a;

    public int a() {
        return this.a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1300a() {
        return this.f286a;
    }

    public String toString() {
        if (this.a > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.f286a);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(this.a);
            return StringBuilderCache.release(sb);
        }
        return this.f286a;
    }

    public cd(String str, int i) {
        this.f286a = str;
        this.a = i;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static InetSocketAddress m1299a(String str, int i) throws NumberFormatException {
        cd cdVarA = a(str, i);
        return new InetSocketAddress(cdVarA.m1300a(), cdVarA.a());
    }

    public static cd a(String str, int i) throws NumberFormatException {
        int iLastIndexOf = str.lastIndexOf(Constants.COLON_SEPARATOR);
        if (iLastIndexOf != -1) {
            String strSubstring = str.substring(0, iLastIndexOf);
            try {
                int i2 = Integer.parseInt(str.substring(iLastIndexOf + 1));
                if (i2 > 0) {
                    i = i2;
                }
            } catch (NumberFormatException unused) {
            }
            str = strSubstring;
        }
        return new cd(str, i);
    }
}
