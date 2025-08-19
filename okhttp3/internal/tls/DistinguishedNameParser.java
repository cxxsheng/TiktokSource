package okhttp3.internal.tls;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes3.dex */
public final class DistinguishedNameParser {
    public int beg;
    public char[] chars;
    public int cur;
    public final String dn;
    public int end;
    public final int length;
    public int pos;

    private char getEscaped() {
        int i = this.pos + 1;
        this.pos = i;
        if (i != this.length) {
            char c = this.chars[i];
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
                            return getUTF8();
                    }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected end of DN: ");
        sb.append(this.dn);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    private char getUTF8() {
        int i;
        int i2;
        int i3 = getByte(this.pos);
        this.pos++;
        if (i3 < 128) {
            return (char) i3;
        }
        if (i3 < 192 || i3 > 247) {
            return '?';
        }
        if (i3 <= 223) {
            i = i3 & 31;
            i2 = 1;
        } else if (i3 <= 239) {
            i = i3 & 15;
            i2 = 2;
        } else {
            i = i3 & 7;
            i2 = 3;
        }
        int i4 = 0;
        do {
            int i5 = this.pos + 1;
            this.pos = i5;
            if (i5 == this.length || this.chars[i5] != '\\') {
                return '?';
            }
            int i6 = i5 + 1;
            this.pos = i6;
            int i7 = getByte(i6);
            this.pos++;
            if ((i7 & 192) != 128) {
                return '?';
            }
            i = (i << 6) + (i7 & 63);
            i4++;
        } while (i4 < i2);
        return (char) i;
    }

    private String quotedAV() {
        int i = this.pos + 1;
        this.pos = i;
        this.beg = i;
        this.end = i;
        while (true) {
            int i2 = this.pos;
            if (i2 != this.length) {
                char[] cArr = this.chars;
                char c = cArr[i2];
                if (c == '\"') {
                    this.pos = i2 + 1;
                    while (true) {
                        int i3 = this.pos;
                        if (i3 >= this.length || this.chars[i3] != ' ') {
                            break;
                        }
                        this.pos = i3 + 1;
                    }
                    char[] cArr2 = this.chars;
                    int i4 = this.beg;
                    return new String(cArr2, i4, this.end - i4);
                }
                if (c == '\\') {
                    cArr[this.end] = getEscaped();
                } else {
                    cArr[this.end] = c;
                }
                this.pos++;
                this.end++;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unexpected end of DN: ");
                sb.append(this.dn);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0091, code lost:
    
        r1 = r9.beg;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
    
        return new java.lang.String(r3, r1, r9.end - r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String escapedAV() {
        /*
            r9 = this;
            int r0 = r9.pos
            r9.beg = r0
            r9.end = r0
        L6:
            int r8 = r9.pos
            int r0 = r9.length
            if (r8 < r0) goto L19
            java.lang.String r3 = new java.lang.String
            char[] r2 = r9.chars
            int r1 = r9.beg
            int r0 = r9.end
            int r0 = r0 - r1
            r3.<init>(r2, r1, r0)
            return r3
        L19:
            char[] r3 = r9.chars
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
            int r1 = r9.end
            int r0 = r1 + 1
            r9.end = r0
            r3[r1] = r2
            int r0 = r8 + 1
            r9.pos = r0
            goto L6
        L3e:
            int r1 = r9.end
            int r0 = r1 + 1
            r9.end = r0
            char r0 = r9.getEscaped()
            r3[r1] = r0
            int r0 = r9.pos
            int r0 = r0 + 1
            r9.pos = r0
            goto L6
        L51:
            int r1 = r9.end
            r9.cur = r1
            int r0 = r8 + 1
            r9.pos = r0
            int r0 = r1 + 1
            r9.end = r0
            r3[r1] = r7
        L5f:
            int r3 = r9.pos
            int r1 = r9.length
            if (r3 >= r1) goto L78
            char[] r2 = r9.chars
            char r0 = r2[r3]
            if (r0 != r7) goto L78
            int r1 = r9.end
            int r0 = r1 + 1
            r9.end = r0
            r2[r1] = r7
            int r0 = r3 + 1
            r9.pos = r0
            goto L5f
        L78:
            if (r3 == r1) goto L84
            char[] r0 = r9.chars
            char r0 = r0[r3]
            if (r0 == r6) goto L84
            if (r0 == r5) goto L84
            if (r0 != r4) goto L6
        L84:
            java.lang.String r3 = new java.lang.String
            char[] r2 = r9.chars
            int r1 = r9.beg
            int r0 = r9.cur
            int r0 = r0 - r1
            r3.<init>(r2, r1, r0)
            return r3
        L91:
            java.lang.String r2 = new java.lang.String
            int r1 = r9.beg
            int r0 = r9.end
            int r0 = r0 - r1
            r2.<init>(r3, r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.escapedAV():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        r6.end = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String hexAV() {
        /*
            r6 = this;
            int r2 = r6.pos
            int r1 = r2 + 4
            int r0 = r6.length
            java.lang.String r3 = "Unexpected end of DN: "
            if (r1 >= r0) goto L90
            r6.beg = r2
            int r0 = r2 + 1
            r6.pos = r0
        L10:
            int r5 = r6.pos
            int r0 = r6.length
            if (r5 == r0) goto L53
            char[] r4 = r6.chars
            char r1 = r4[r5]
            r0 = 43
            if (r1 == r0) goto L53
            r0 = 44
            if (r1 == r0) goto L53
            r0 = 59
            if (r1 == r0) goto L53
            r2 = 32
            if (r1 != r2) goto L41
            r6.end = r5
            int r0 = r5 + 1
            r6.pos = r0
        L30:
            int r1 = r6.pos
            int r0 = r6.length
            if (r1 >= r0) goto L55
            char[] r0 = r6.chars
            char r0 = r0[r1]
            if (r0 != r2) goto L55
            int r0 = r1 + 1
            r6.pos = r0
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
            r6.pos = r0
            goto L10
        L53:
            r6.end = r5
        L55:
            int r4 = r6.end
            int r1 = r6.beg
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
            r6.getByte(r1)
            int r1 = r1 + 2
            int r0 = r0 + 1
            goto L66
        L70:
            java.lang.String r2 = new java.lang.String
            char[] r1 = r6.chars
            int r0 = r6.beg
            r2.<init>(r1, r0, r4)
            return r2
        L7a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r6.dn
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L90:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r6.dn
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.tls.DistinguishedNameParser.hexAV():java.lang.String");
    }

    private String nextAT() {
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
            i = this.pos;
            i2 = this.length;
            if (i >= i2 || this.chars[i] != ' ') {
                break;
            }
            this.pos = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.beg = i;
        this.pos = i + 1;
        while (true) {
            i3 = this.pos;
            i4 = this.length;
            if (i3 >= i4 || (c3 = this.chars[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.pos = i3 + 1;
        }
        if (i3 < i4) {
            this.end = i3;
            if (this.chars[i3] == ' ') {
                while (true) {
                    i5 = this.pos;
                    i6 = this.length;
                    if (i5 >= i6 || (c2 = this.chars[i5]) == '=' || c2 != ' ') {
                        break;
                    }
                    this.pos = i5 + 1;
                }
                if (this.chars[i5] != '=' || i5 == i6) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected end of DN: ");
                    sb.append(this.dn);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
            this.pos++;
            while (true) {
                int i7 = this.pos;
                if (i7 >= this.length || this.chars[i7] != ' ') {
                    break;
                }
                this.pos = i7 + 1;
            }
            int i8 = this.end;
            int i9 = this.beg;
            if (i8 - i9 > 4) {
                char[] cArr = this.chars;
                if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                    this.beg = i9 + 4;
                }
            }
            char[] cArr2 = this.chars;
            int i10 = this.beg;
            return new String(cArr2, i10, i8 - i10);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unexpected end of DN: ");
        sb2.append(this.dn);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public DistinguishedNameParser(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.dn = name;
        this.length = name.length();
    }

    private int getByte(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.length) {
            char[] cArr = this.chars;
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
                sb.append(this.dn);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Malformed DN: ");
            sb2.append(this.dn);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Malformed DN: ");
        sb3.append(this.dn);
        throw new IllegalStateException(StringBuilderCache.release(sb3));
    }

    public String findMostSpecific(String str) {
        String strQuotedAV;
        this.pos = 0;
        this.beg = 0;
        this.end = 0;
        this.cur = 0;
        this.chars = this.dn.toCharArray();
        String strNextAT = nextAT();
        if (strNextAT == null) {
            return null;
        }
        do {
            int i = this.pos;
            if (i == this.length) {
                return null;
            }
            char c = this.chars[i];
            if (c != '\"') {
                if (c != '#') {
                    if (c != '+' && c != ',' && c != ';') {
                        strQuotedAV = escapedAV();
                    } else {
                        strQuotedAV = "";
                    }
                } else {
                    strQuotedAV = hexAV();
                }
            } else {
                strQuotedAV = quotedAV();
            }
            if (str.equalsIgnoreCase(strNextAT)) {
                return strQuotedAV;
            }
            int i2 = this.pos;
            if (i2 >= this.length) {
                return null;
            }
            char c2 = this.chars[i2];
            if (c2 != ',' && c2 != ';' && c2 != '+') {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Malformed DN: ");
                sb.append(this.dn);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            this.pos = i2 + 1;
            strNextAT = nextAT();
        } while (strNextAT != null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Malformed DN: ");
        sb2.append(this.dn);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }
}
