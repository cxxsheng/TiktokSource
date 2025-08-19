package com.bytedance.sdk.openadsdk.api.plugin.yv;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes3.dex */
public final class fo {
    public int b;
    public int dz;
    public final int fo;
    public char[] q;
    public int rh;
    public final String yv;
    public int z;

    private char dz() {
        int i;
        int i2;
        int iYv = yv(this.z);
        this.z++;
        if (iYv < 128) {
            return (char) iYv;
        }
        if (iYv < 192 || iYv > 247) {
            return '?';
        }
        if (iYv <= 223) {
            i = iYv & 31;
            i2 = 1;
        } else if (iYv <= 239) {
            i = iYv & 15;
            i2 = 2;
        } else {
            i = iYv & 7;
            i2 = 3;
        }
        int i3 = 0;
        do {
            int i4 = this.z + 1;
            this.z = i4;
            if (i4 == this.fo || this.q[i4] != '\\') {
                return '?';
            }
            int i5 = i4 + 1;
            this.z = i5;
            int iYv2 = yv(i5);
            this.z++;
            if ((iYv2 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (iYv2 & 63);
            i3++;
        } while (i3 < i2);
        return (char) i;
    }

    private String fo() {
        int i = this.z + 1;
        this.z = i;
        this.b = i;
        this.rh = i;
        while (true) {
            int i2 = this.z;
            if (i2 != this.fo) {
                char[] cArr = this.q;
                char c = cArr[i2];
                if (c == '\"') {
                    this.z = i2 + 1;
                    while (true) {
                        int i3 = this.z;
                        if (i3 >= this.fo || this.q[i3] != ' ') {
                            break;
                        }
                        this.z = i3 + 1;
                    }
                    char[] cArr2 = this.q;
                    int i4 = this.b;
                    return new String(cArr2, i4, this.rh - i4);
                }
                if (c == '\\') {
                    cArr[this.rh] = rh();
                } else {
                    cArr[this.rh] = c;
                }
                this.z++;
                this.rh++;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected end of DN: ");
                sb.append(this.yv);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }

    private char rh() {
        int i = this.z + 1;
        this.z = i;
        if (i != this.fo) {
            char c = this.q[i];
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
                            return dz();
                    }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected end of DN: ");
        sb.append(this.yv);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
    
        r1 = r9.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
    
        return new java.lang.String(r3, r1, r9.rh - r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String b() {
        /*
            r9 = this;
            int r0 = r9.z
            r9.b = r0
            r9.rh = r0
        L6:
            int r8 = r9.z
            int r0 = r9.fo
            if (r8 < r0) goto L19
            java.lang.String r3 = new java.lang.String
            char[] r2 = r9.q
            int r1 = r9.b
            int r0 = r9.rh
            int r0 = r0 - r1
            r3.<init>(r2, r1, r0)
            return r3
        L19:
            char[] r3 = r9.q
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
            int r1 = r9.rh
            int r0 = r1 + 1
            r9.rh = r0
            r3[r1] = r2
            int r0 = r8 + 1
            r9.z = r0
            goto L6
        L3e:
            int r1 = r9.rh
            int r0 = r1 + 1
            r9.rh = r0
            char r0 = r9.rh()
            r3[r1] = r0
            int r0 = r9.z
            int r0 = r0 + 1
            r9.z = r0
            goto L6
        L51:
            int r1 = r9.rh
            r9.dz = r1
            int r0 = r8 + 1
            r9.z = r0
            int r0 = r1 + 1
            r9.rh = r0
            r3[r1] = r7
        L5f:
            int r3 = r9.z
            int r1 = r9.fo
            if (r3 >= r1) goto L78
            char[] r2 = r9.q
            char r0 = r2[r3]
            if (r0 != r7) goto L78
            int r1 = r9.rh
            int r0 = r1 + 1
            r9.rh = r0
            r2[r1] = r7
            int r0 = r3 + 1
            r9.z = r0
            goto L5f
        L78:
            if (r3 == r1) goto L84
            char[] r0 = r9.q
            char r0 = r0[r3]
            if (r0 == r6) goto L84
            if (r0 == r5) goto L84
            if (r0 != r4) goto L6
        L84:
            java.lang.String r3 = new java.lang.String
            char[] r2 = r9.q
            int r1 = r9.b
            int r0 = r9.dz
            int r0 = r0 - r1
            r3.<init>(r2, r1, r0)
            return r3
        L91:
            java.lang.String r2 = new java.lang.String
            int r1 = r9.b
            int r0 = r9.rh
            int r0 = r0 - r1
            r2.<init>(r3, r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.api.plugin.yv.fo.b():java.lang.String");
    }

    private String yv() {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        int i6;
        char c2;
        char c3;
        while (true) {
            i = this.z;
            i2 = this.fo;
            if (i >= i2 || this.q[i] != ' ') {
                break;
            }
            this.z = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.b = i;
        this.z = i + 1;
        while (true) {
            i3 = this.z;
            i4 = this.fo;
            if (i3 >= i4 || (c3 = this.q[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.z = i3 + 1;
        }
        if (i3 < i4) {
            this.rh = i3;
            if (this.q[i3] == ' ') {
                while (true) {
                    i5 = this.z;
                    i6 = this.fo;
                    if (i5 >= i6 || (c2 = this.q[i5]) == '=' || c2 != ' ') {
                        break;
                    }
                    this.z = i5 + 1;
                }
                if (this.q[i5] != '=' || i5 == i6) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected end of DN: ");
                    sb.append(this.yv);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
            this.z++;
            while (true) {
                int i7 = this.z;
                if (i7 >= this.fo || this.q[i7] != ' ') {
                    break;
                }
                this.z = i7 + 1;
            }
            int i8 = this.rh;
            int i9 = this.b;
            if (i8 - i9 > 4) {
                char[] cArr = this.q;
                if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                    this.b = i9 + 4;
                }
            }
            char[] cArr2 = this.q;
            int i10 = this.b;
            return new String(cArr2, i10, i8 - i10);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unexpected end of DN: ");
        sb2.append(this.yv);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        r6.rh = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String z() {
        /*
            r6 = this;
            int r2 = r6.z
            int r1 = r2 + 4
            int r0 = r6.fo
            java.lang.String r3 = "Unexpected end of DN: "
            if (r1 >= r0) goto L90
            r6.b = r2
            int r0 = r2 + 1
            r6.z = r0
        L10:
            int r5 = r6.z
            int r0 = r6.fo
            if (r5 == r0) goto L53
            char[] r4 = r6.q
            char r1 = r4[r5]
            r0 = 43
            if (r1 == r0) goto L53
            r0 = 44
            if (r1 == r0) goto L53
            r0 = 59
            if (r1 == r0) goto L53
            r2 = 32
            if (r1 != r2) goto L41
            r6.rh = r5
            int r0 = r5 + 1
            r6.z = r0
        L30:
            int r1 = r6.z
            int r0 = r6.fo
            if (r1 >= r0) goto L55
            char[] r0 = r6.q
            char r0 = r0[r1]
            if (r0 != r2) goto L55
            int r0 = r1 + 1
            r6.z = r0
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
            r6.z = r0
            goto L10
        L53:
            r6.rh = r5
        L55:
            int r4 = r6.rh
            int r1 = r6.b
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
            r6.yv(r1)
            int r1 = r1 + 2
            int r0 = r0 + 1
            goto L66
        L70:
            java.lang.String r2 = new java.lang.String
            char[] r1 = r6.q
            int r0 = r6.b
            r2.<init>(r1, r0, r4)
            return r2
        L7a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r6.yv
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L90:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r6.yv
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.api.plugin.yv.fo.z():java.lang.String");
    }

    public fo(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.yv = name;
        this.fo = name.length();
    }

    public String yv(String str) {
        String strFo;
        this.z = 0;
        this.b = 0;
        this.rh = 0;
        this.dz = 0;
        this.q = this.yv.toCharArray();
        String strYv = yv();
        if (strYv == null) {
            return null;
        }
        do {
            int i = this.z;
            if (i == this.fo) {
                return null;
            }
            char c = this.q[i];
            if (c != '\"') {
                if (c != '#') {
                    if (c != '+' && c != ',' && c != ';') {
                        strFo = b();
                    } else {
                        strFo = "";
                    }
                } else {
                    strFo = z();
                }
            } else {
                strFo = fo();
            }
            if (str.equalsIgnoreCase(strYv)) {
                return strFo;
            }
            int i2 = this.z;
            if (i2 >= this.fo) {
                return null;
            }
            char c2 = this.q[i2];
            if (c2 != ',' && c2 != ';' && c2 != '+') {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Malformed DN: ");
                sb.append(this.yv);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            this.z = i2 + 1;
            strYv = yv();
        } while (strYv != null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Malformed DN: ");
        sb2.append(this.yv);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    private int yv(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.fo) {
            char[] cArr = this.q;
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
                sb.append(this.yv);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Malformed DN: ");
            sb2.append(this.yv);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Malformed DN: ");
        sb3.append(this.yv);
        throw new IllegalStateException(StringBuilderCache.release(sb3));
    }
}
