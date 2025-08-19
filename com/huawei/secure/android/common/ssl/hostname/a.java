package com.huawei.secure.android.common.ssl.hostname;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes3.dex */
public class a {
    public final String a;
    public final int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public char[] g;

    private char b() {
        int i = this.c + 1;
        this.c = i;
        if (i != this.b) {
            char c = this.g[i];
            if (c == ' ' || c == '%' || c == '\\' || c == '_' || c == '\"' || c == '#') {
                return c;
            }
            switch (c) {
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                    return c;
                default:
                    switch (c) {
                        case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                        case '<':
                        case '=':
                        case BaseNotice.CREATOR /* 62 */:
                            return c;
                        default:
                            return c();
                    }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected end of DN: ");
        sb.append(this.a);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    private char c() {
        int i;
        int i2;
        int iA = a(this.c);
        this.c++;
        if (iA < 128) {
            return (char) iA;
        }
        if (iA < 192 || iA > 247) {
            return '?';
        }
        if (iA <= 223) {
            i = iA & 31;
            i2 = 1;
        } else if (iA <= 239) {
            i = iA & 15;
            i2 = 2;
        } else {
            i = iA & 7;
            i2 = 3;
        }
        int i3 = 0;
        do {
            int i4 = this.c + 1;
            this.c = i4;
            if (i4 == this.b || this.g[i4] != '\\') {
                return '?';
            }
            int i5 = i4 + 1;
            this.c = i5;
            int iA2 = a(i5);
            this.c++;
            if ((iA2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (iA2 & 63);
            i3++;
        } while (i3 < i2);
        return (char) i;
    }

    private String f() {
        int i = this.c + 1;
        this.c = i;
        this.d = i;
        this.e = i;
        while (true) {
            int i2 = this.c;
            if (i2 != this.b) {
                char[] cArr = this.g;
                char c = cArr[i2];
                if (c == '\"') {
                    this.c = i2 + 1;
                    while (true) {
                        int i3 = this.c;
                        if (i3 >= this.b || this.g[i3] != ' ') {
                            break;
                        }
                        this.c = i3 + 1;
                    }
                    char[] cArr2 = this.g;
                    int i4 = this.d;
                    return new String(cArr2, i4, this.e - i4);
                }
                if (c == '\\') {
                    cArr[this.e] = b();
                } else {
                    cArr[this.e] = c;
                }
                this.c++;
                this.e++;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected end of DN: ");
                sb.append(this.a);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
    
        r1 = r9.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
    
        return new java.lang.String(r3, r1, r9.e - r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a() {
        /*
            r9 = this;
            int r0 = r9.c
            r9.d = r0
            r9.e = r0
        L6:
            int r8 = r9.c
            int r0 = r9.b
            if (r8 < r0) goto L19
            java.lang.String r3 = new java.lang.String
            char[] r2 = r9.g
            int r1 = r9.d
            int r0 = r9.e
            int r0 = r0 - r1
            r3.<init>(r2, r1, r0)
            return r3
        L19:
            char[] r3 = r9.g
            char r2 = r3[r8]
            r6 = 44
            r5 = 43
            r4 = 59
            r7 = 32
            if (r2 == r7) goto L51
            if (r2 == r4) goto L91
            r0 = 92
            if (r2 == r0) goto L3e
            if (r2 == r5) goto L91
            if (r2 == r6) goto L91
            int r1 = r9.e
            int r0 = r1 + 1
            r9.e = r0
            r3[r1] = r2
            int r0 = r8 + 1
            r9.c = r0
            goto L6
        L3e:
            int r1 = r9.e
            int r0 = r1 + 1
            r9.e = r0
            char r0 = r9.b()
            r3[r1] = r0
            int r0 = r9.c
            int r0 = r0 + 1
            r9.c = r0
            goto L6
        L51:
            int r1 = r9.e
            r9.f = r1
            int r0 = r8 + 1
            r9.c = r0
            int r0 = r1 + 1
            r9.e = r0
            r3[r1] = r7
        L5f:
            int r3 = r9.c
            int r1 = r9.b
            if (r3 >= r1) goto L78
            char[] r2 = r9.g
            char r0 = r2[r3]
            if (r0 != r7) goto L78
            int r1 = r9.e
            int r0 = r1 + 1
            r9.e = r0
            r2[r1] = r7
            int r0 = r3 + 1
            r9.c = r0
            goto L5f
        L78:
            if (r3 == r1) goto L84
            char[] r0 = r9.g
            char r0 = r0[r3]
            if (r0 == r6) goto L84
            if (r0 == r5) goto L84
            if (r0 != r4) goto L6
        L84:
            java.lang.String r3 = new java.lang.String
            char[] r2 = r9.g
            int r1 = r9.d
            int r0 = r9.f
            int r0 = r0 - r1
            r3.<init>(r2, r1, r0)
            return r3
        L91:
            java.lang.String r2 = new java.lang.String
            int r1 = r9.d
            int r0 = r9.e
            int r0 = r0 - r1
            r2.<init>(r3, r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.ssl.hostname.a.a():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        r6.e = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String d() {
        /*
            r6 = this;
            int r2 = r6.c
            int r1 = r2 + 4
            int r0 = r6.b
            java.lang.String r3 = "Unexpected end of DN: "
            if (r1 >= r0) goto L90
            r6.d = r2
            int r0 = r2 + 1
            r6.c = r0
        L10:
            int r5 = r6.c
            int r0 = r6.b
            if (r5 == r0) goto L53
            char[] r4 = r6.g
            char r1 = r4[r5]
            r0 = 43
            if (r1 == r0) goto L53
            r0 = 44
            if (r1 == r0) goto L53
            r0 = 59
            if (r1 == r0) goto L53
            r2 = 32
            if (r1 != r2) goto L41
            r6.e = r5
            int r0 = r5 + 1
            r6.c = r0
        L30:
            int r1 = r6.c
            int r0 = r6.b
            if (r1 >= r0) goto L55
            char[] r0 = r6.g
            char r0 = r0[r1]
            if (r0 != r2) goto L55
            int r0 = r1 + 1
            r6.c = r0
            goto L30
        L41:
            r0 = 65
            if (r1 < r0) goto L4e
            r0 = 70
            if (r1 > r0) goto L4e
            int r0 = r1 + 32
            char r0 = (char) r0
            r4[r5] = r0
        L4e:
            int r0 = r5 + 1
            r6.c = r0
            goto L10
        L53:
            r6.e = r5
        L55:
            int r4 = r6.e
            int r1 = r6.d
            int r4 = r4 - r1
            r0 = 5
            if (r4 < r0) goto L7a
            r0 = r4 & 1
            if (r0 == 0) goto L7a
            int r2 = r4 / 2
            int r1 = r1 + 1
            r0 = 0
        L66:
            if (r0 >= r2) goto L70
            r6.a(r1)
            int r1 = r1 + 2
            int r0 = r0 + 1
            goto L66
        L70:
            java.lang.String r2 = new java.lang.String
            char[] r1 = r6.g
            int r0 = r6.d
            r2.<init>(r1, r0, r4)
            return r2
        L7a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r6.a
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L90:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r6.a
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.secure.android.common.ssl.hostname.a.d():java.lang.String");
    }

    private String e() {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        char c2;
        char c3;
        int i5;
        int i6;
        char c4;
        char c5;
        while (true) {
            i = this.c;
            i2 = this.b;
            if (i >= i2 || this.g[i] != ' ') {
                break;
            }
            this.c = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.d = i;
        this.c = i + 1;
        while (true) {
            i3 = this.c;
            i4 = this.b;
            if (i3 >= i4 || (c5 = this.g[i3]) == '=' || c5 == ' ') {
                break;
            }
            this.c = i3 + 1;
        }
        if (i3 < i4) {
            this.e = i3;
            if (this.g[i3] == ' ') {
                while (true) {
                    i5 = this.c;
                    i6 = this.b;
                    if (i5 >= i6 || (c4 = this.g[i5]) == '=' || c4 != ' ') {
                        break;
                    }
                    this.c = i5 + 1;
                }
                if (this.g[i5] != '=' || i5 == i6) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected end of DN: ");
                    sb.append(this.a);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
            this.c++;
            while (true) {
                int i7 = this.c;
                if (i7 >= this.b || this.g[i7] != ' ') {
                    break;
                }
                this.c = i7 + 1;
            }
            int i8 = this.e;
            int i9 = this.d;
            if (i8 - i9 > 4) {
                char[] cArr = this.g;
                if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && (((c2 = cArr[i9 + 1]) == 'I' || c2 == 'i') && ((c3 = cArr[i9 + 2]) == 'D' || c3 == 'd')))) {
                    this.d = i9 + 4;
                }
            }
            char[] cArr2 = this.g;
            int i10 = this.d;
            return new String(cArr2, i10, i8 - i10);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unexpected end of DN: ");
        sb2.append(this.a);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public a(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.a = name;
        this.b = name.length();
    }

    public List<String> b(String str) {
        String strF;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = this.a.toCharArray();
        List<String> listEmptyList = Collections.emptyList();
        String strE = e();
        if (strE == null) {
            return listEmptyList;
        }
        do {
            int i = this.c;
            if (i < this.b) {
                char c = this.g[i];
                if (c != '\"') {
                    if (c != '#') {
                        if (c != '+' && c != ',' && c != ';') {
                            strF = a();
                        } else {
                            strF = "";
                        }
                    } else {
                        strF = d();
                    }
                } else {
                    strF = f();
                }
                if (str.equalsIgnoreCase(strE)) {
                    if (listEmptyList.isEmpty()) {
                        listEmptyList = new ArrayList<>();
                    }
                    listEmptyList.add(strF);
                }
                int i2 = this.c;
                if (i2 < this.b) {
                    char c2 = this.g[i2];
                    if (c2 != ',' && c2 != ';' && c2 != '+') {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Malformed DN: ");
                        sb.append(this.a);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                    this.c = i2 + 1;
                    strE = e();
                }
            }
            return listEmptyList;
        } while (strE != null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Malformed DN: ");
        sb2.append(this.a);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public String a(String str) {
        String strF;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = this.a.toCharArray();
        String strE = e();
        if (strE == null) {
            return null;
        }
        do {
            int i = this.c;
            if (i == this.b) {
                return null;
            }
            char c = this.g[i];
            if (c != '\"') {
                if (c != '#') {
                    if (c != '+' && c != ',' && c != ';') {
                        strF = a();
                    } else {
                        strF = "";
                    }
                } else {
                    strF = d();
                }
            } else {
                strF = f();
            }
            if (str.equalsIgnoreCase(strE)) {
                return strF;
            }
            int i2 = this.c;
            if (i2 >= this.b) {
                return null;
            }
            char c2 = this.g[i2];
            if (c2 != ',' && c2 != ';' && c2 != '+') {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Malformed DN: ");
                sb.append(this.a);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            this.c = i2 + 1;
            strE = e();
        } while (strE != null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Malformed DN: ");
        sb2.append(this.a);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    private int a(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.b) {
            char[] cArr = this.g;
            char c = cArr[i];
            if (c >= '0') {
                if (c <= '9') {
                    i2 = c - '0';
                } else if (c >= 'a') {
                    if (c <= 'f') {
                        i2 = c - 'W';
                    }
                } else if (c >= 'A' && c <= 'F') {
                    i2 = c - '7';
                }
                char c2 = cArr[i4];
                if (c2 >= '0') {
                    if (c2 <= '9') {
                        i3 = c2 - '0';
                    } else if (c2 >= 'a') {
                        if (c2 <= 'f') {
                            i3 = c2 - 'W';
                        }
                    } else if (c2 >= 'A' && c2 <= 'F') {
                        i3 = c2 - '7';
                    }
                    return (i2 << 4) + i3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Malformed DN: ");
                sb.append(this.a);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Malformed DN: ");
            sb2.append(this.a);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Malformed DN: ");
        sb3.append(this.a);
        throw new IllegalStateException(StringBuilderCache.release(sb3));
    }
}
