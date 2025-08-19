package com.huawei.secure.android.common.util;

/* loaded from: classes47.dex */
public class a {
    public String a;
    public Character b;
    public Character c;
    public int d = 0;
    public int e = 0;

    public int b() {
        return this.d;
    }

    public void c() {
        this.c = this.b;
        this.e = this.d;
    }

    public Character e() {
        Character chD = d();
        if (chD == null || !b(chD)) {
            return null;
        }
        return chD;
    }

    public Character f() {
        Character chD = d();
        if (chD == null || !c(chD)) {
            return null;
        }
        return chD;
    }

    public void i() {
        this.b = this.c;
        this.d = this.e;
    }

    public boolean a() {
        if (this.b != null) {
            return true;
        }
        String str = this.a;
        if (str != null && str.length() != 0 && this.d < this.a.length()) {
            return true;
        }
        return false;
    }

    public String h() {
        String strSubstring = this.a.substring(this.d);
        if (this.b != null) {
            return this.b + strSubstring;
        }
        return strSubstring;
    }

    public Character d() {
        Character ch = this.b;
        if (ch != null) {
            this.b = null;
            return ch;
        }
        String str = this.a;
        if (str == null || str.length() == 0 || this.d >= this.a.length()) {
            return null;
        }
        String str2 = this.a;
        int i = this.d;
        this.d = i + 1;
        return Character.valueOf(str2.charAt(i));
    }

    public Character g() {
        Character ch = this.b;
        if (ch != null) {
            return ch;
        }
        String str = this.a;
        if (str == null || str.length() == 0 || this.d >= this.a.length()) {
            return null;
        }
        return Character.valueOf(this.a.charAt(this.d));
    }

    public void a(Character ch) {
        this.b = ch;
    }

    public a(String str) {
        this.a = str;
    }

    public static boolean c(Character ch) {
        char cCharValue;
        if (ch == null || (cCharValue = ch.charValue()) < '0' || cCharValue > '7') {
            return false;
        }
        return true;
    }

    public static boolean b(Character ch) {
        char cCharValue;
        if (ch != null && (cCharValue = ch.charValue()) >= '0') {
            if (cCharValue > '9') {
                if (cCharValue >= 'a') {
                    if (cCharValue <= 'f') {
                        return true;
                    }
                } else if (cCharValue >= 'A' && cCharValue <= 'F') {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public boolean a(char c) {
        Character ch = this.b;
        if (ch != null && ch.charValue() == c) {
            return true;
        }
        String str = this.a;
        if (str != null && str.length() != 0 && this.d < this.a.length() && this.a.charAt(this.d) == c) {
            return true;
        }
        return false;
    }
}
