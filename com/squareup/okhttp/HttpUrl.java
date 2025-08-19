package com.squareup.okhttp;

import com.bytedance.memoryx.StringBuilderCache;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes21.dex */
public final class HttpUrl {
    public static final char[] LJIIIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final List<String> LJFF;
    public final List<String> LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public static int LIZJ(char c) {
        if (c < '0') {
            return -1;
        }
        if (c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                return -1;
            }
        } else if (c > 'f') {
            return -1;
        }
        return (c - c2) + 10;
    }

    public final String toString() {
        return this.LJIIIIZZ;
    }

    public final int hashCode() {
        return this.LJIIIIZZ.hashCode();
    }

    public static final class Builder {
        public String LIZ;
        public String LIZLLL;
        public final List<String> LJFF;
        public List<String> LJI;
        public String LJII;
        public String LIZIZ = "";
        public String LIZJ = "";
        public int LJ = -1;

        public enum ParseResult {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public Builder() {
            ArrayList arrayList = new ArrayList();
            this.LJFF = arrayList;
            arrayList.add("");
        }

        public final HttpUrl LIZ() {
            if (this.LIZ != null) {
                if (this.LIZLLL != null) {
                    return new HttpUrl(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        public final void LIZLLL() {
            int size = ((ArrayList) this.LJFF).size();
            for (int i = 0; i < size; i++) {
                String str = (String) ((ArrayList) this.LJFF).get(i);
                ((ArrayList) this.LJFF).set(i, HttpUrl.LIZ(str, "[]", false, true));
            }
            List<String> list = this.LJI;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str2 = this.LJI.get(i2);
                    if (str2 != null) {
                        this.LJI.set(i2, HttpUrl.LIZ(str2, "\\^`{|}", true, true));
                    }
                }
            }
            String str3 = this.LJII;
            if (str3 != null) {
                this.LJII = HttpUrl.LIZ(str3, " \"#<>\\^`{|}", false, false);
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.LIZ);
            sb.append("://");
            if (!this.LIZIZ.isEmpty() || !this.LIZJ.isEmpty()) {
                sb.append(this.LIZIZ);
                if (!this.LIZJ.isEmpty()) {
                    sb.append(':');
                    sb.append(this.LIZJ);
                }
                sb.append('@');
            }
            if (this.LIZLLL.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.LIZLLL);
                sb.append(']');
            } else {
                sb.append(this.LIZLLL);
            }
            int iLIZLLL = this.LJ;
            if (iLIZLLL == -1) {
                iLIZLLL = HttpUrl.LIZLLL(this.LIZ);
            }
            if (iLIZLLL != HttpUrl.LIZLLL(this.LIZ)) {
                sb.append(':');
                sb.append(iLIZLLL);
            }
            ArrayList arrayList = (ArrayList) this.LJFF;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append((String) arrayList.get(i));
            }
            if (this.LJI != null) {
                sb.append('?');
                HttpUrl.LJIIIZ(sb, this.LJI);
            }
            if (this.LJII != null) {
                sb.append('#');
                sb.append(this.LJII);
            }
            return sb.toString();
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0056 A[EDGE_INSN: B:212:0x0056->B:26:0x0056 BREAK  A[LOOP:2: B:39:0x0077->B:63:0x00b8], EDGE_INSN: B:213:0x0056->B:26:0x0056 BREAK  A[LOOP:2: B:39:0x0077->B:63:0x00b8], EDGE_INSN: B:214:0x0056->B:26:0x0056 BREAK  A[LOOP:2: B:39:0x0077->B:63:0x00b8]] */
        /* JADX WARN: Type inference failed for: r15v14 */
        /* JADX WARN: Type inference failed for: r15v15 */
        /* JADX WARN: Type inference failed for: r15v6, types: [boolean, int] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.squareup.okhttp.HttpUrl.Builder.ParseResult LIZJ(com.squareup.okhttp.HttpUrl r24, java.lang.String r25) throws java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 865
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.HttpUrl.Builder.LIZJ(com.squareup.okhttp.HttpUrl, java.lang.String):com.squareup.okhttp.HttpUrl$Builder$ParseResult");
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
        
            if (r8 == r1) goto L135;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
        
            if (r7 == (-1)) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
        
            r2 = r8 - r7;
            java.lang.System.arraycopy(r9, r7, r9, 16 - r2, r2);
            java.util.Arrays.fill(r9, r7, (16 - r8) + r7, (byte) 0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00e5, code lost:
        
            r1 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00f1, code lost:
        
            r8 = java.net.InetAddress.getByAddress(r9);
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00fb, code lost:
        
            throw new java.lang.AssertionError();
         */
        /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x00ff A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0101  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String LIZIZ(java.lang.String r19, int r20, int r21) {
            /*
                Method dump skipped, instructions count: 518
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.HttpUrl.Builder.LIZIZ(java.lang.String, int, int):java.lang.String");
        }
    }

    public final String LJFF() {
        if (this.LIZJ.isEmpty()) {
            return "";
        }
        return this.LJIIIIZZ.substring(this.LJIIIIZZ.indexOf(58, this.LIZ.length() + 3) + 1, this.LJIIIIZZ.indexOf(64));
    }

    public final List<String> LJI() {
        int iIndexOf = this.LJIIIIZZ.indexOf(47, this.LIZ.length() + 3);
        String str = this.LJIIIIZZ;
        int iLJ = LJ(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iLJ) {
            int i = iIndexOf + 1;
            iIndexOf = LJ(this.LJIIIIZZ, i, iLJ, "/");
            arrayList.add(this.LJIIIIZZ.substring(i, iIndexOf));
        }
        return arrayList;
    }

    public final String LJII() {
        if (this.LJI == null) {
            return null;
        }
        int iIndexOf = this.LJIIIIZZ.indexOf(63) + 1;
        String str = this.LJIIIIZZ;
        return this.LJIIIIZZ.substring(iIndexOf, LJ(str, iIndexOf + 1, str.length(), "#"));
    }

    public final String LJIIIIZZ() {
        if (this.LIZIZ.isEmpty()) {
            return "";
        }
        int length = this.LIZ.length() + 3;
        String str = this.LJIIIIZZ;
        return this.LJIIIIZZ.substring(length, LJ(str, length, str.length(), ":@"));
    }

    public final URI LJIILL() {
        try {
            Builder builderLJIIJ = LJIIJ();
            builderLJIIJ.LIZLLL();
            return new URI(builderLJIIJ.toString());
        } catch (URISyntaxException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not valid as a java.net.URI: ");
            sb.append(this.LJIIIIZZ);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public final Builder LJIIJ() {
        int i;
        List<String> listLJIILIIL;
        Builder builder = new Builder();
        builder.LIZ = this.LIZ;
        builder.LIZIZ = LJIIIIZZ();
        builder.LIZJ = LJFF();
        builder.LIZLLL = this.LIZLLL;
        if (this.LJ != LIZLLL(this.LIZ)) {
            i = this.LJ;
        } else {
            i = -1;
        }
        builder.LJ = i;
        ((ArrayList) builder.LJFF).clear();
        ((ArrayList) builder.LJFF).addAll(LJI());
        String strLJII = LJII();
        String strSubstring = null;
        if (strLJII != null) {
            listLJIILIIL = LJIILIIL(LIZ(strLJII, " \"'<>#", true, true));
        } else {
            listLJIILIIL = null;
        }
        builder.LJI = listLJIILIIL;
        if (this.LJII != null) {
            strSubstring = this.LJIIIIZZ.substring(this.LJIIIIZZ.indexOf(35) + 1);
        }
        builder.LJII = strSubstring;
        return builder;
    }

    public static int LIZLLL(String str) {
        if (str.equals("http")) {
            return 80;
        }
        if (str.equals("https")) {
            return 443;
        }
        return -1;
    }

    public final HttpUrl LJIILJJIL(String str) {
        Builder builder = new Builder();
        if (builder.LIZJ(this, str) == Builder.ParseResult.SUCCESS) {
            return builder.LIZ();
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof HttpUrl) && ((HttpUrl) obj).LJIIIIZZ.equals(this.LJIIIIZZ)) {
            return true;
        }
        return false;
    }

    public HttpUrl(Builder builder) {
        List<String> listLJIIL;
        this.LIZ = builder.LIZ;
        String str = builder.LIZIZ;
        this.LIZIZ = LJIIJJI(str, 0, str.length(), false);
        String str2 = builder.LIZJ;
        this.LIZJ = LJIIJJI(str2, 0, str2.length(), false);
        this.LIZLLL = builder.LIZLLL;
        int i = builder.LJ;
        this.LJ = i == -1 ? LIZLLL(builder.LIZ) : i;
        this.LJFF = LJIIL(builder.LJFF, false);
        List<String> list = builder.LJI;
        if (list != null) {
            listLJIIL = LJIIL(list, true);
        } else {
            listLJIIL = null;
        }
        this.LJI = listLJIIL;
        String str3 = builder.LJII;
        this.LJII = str3 != null ? LJIIJJI(str3, 0, str3.length(), false) : null;
        this.LJIIIIZZ = builder.toString();
    }

    public static List<String> LJIILIIL(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 != -1 && iIndexOf2 <= iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            } else {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static void LJIIIZ(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static List LJIIL(List list, boolean z) {
        String strLJIIJJI;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null) {
                strLJIIJJI = LJIIJJI(str, 0, str.length(), z);
            } else {
                strLJIIJJI = null;
            }
            arrayList.add(strLJIIJJI);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static String LIZ(String str, String str2, boolean z, boolean z2) {
        return LIZIZ(str, true, str2, z, z2, 0, str.length());
    }

    public static int LJ(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIJJI(java.lang.String r9, int r10, int r11, boolean r12) {
        /*
            r6 = r10
        L1:
            if (r6 >= r11) goto L5f
            char r0 = r9.charAt(r6)
            r5 = 43
            r4 = 37
            if (r0 == r4) goto L11
            if (r0 != r5) goto L57
            if (r12 == 0) goto L57
        L11:
            okio.Buffer r3 = new okio.Buffer
            r3.<init>()
            r3.writeUtf8(r9, r10, r6)
        L19:
            if (r6 >= r11) goto L5a
            int r7 = r9.codePointAt(r6)
            if (r7 != r4) goto L49
            int r8 = r6 + 2
            if (r8 >= r11) goto L53
            int r0 = r6 + 1
            char r0 = r9.charAt(r0)
            int r2 = LIZJ(r0)
            char r0 = r9.charAt(r8)
            int r1 = LIZJ(r0)
            r0 = -1
            if (r2 == r0) goto L53
            if (r1 == r0) goto L53
            int r0 = r2 << 4
            int r0 = r0 + r1
            r3.writeByte(r0)
            r6 = r8
        L43:
            int r0 = java.lang.Character.charCount(r7)
            int r6 = r6 + r0
            goto L19
        L49:
            if (r7 != r5) goto L53
            if (r12 == 0) goto L53
            r0 = 32
            r3.writeByte(r0)
            goto L43
        L53:
            r3.writeUtf8CodePoint(r7)
            goto L43
        L57:
            int r6 = r6 + 1
            goto L1
        L5a:
            java.lang.String r0 = r3.readUtf8()
            return r0
        L5f:
            java.lang.String r0 = r9.substring(r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.HttpUrl.LJIIJJI(java.lang.String, int, int, boolean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r15, boolean r16, java.lang.String r17, boolean r18, boolean r19, int r20, int r21) {
        /*
            r1 = r20
            r10 = r1
        L3:
            r11 = r21
            if (r10 >= r11) goto Lb1
            int r2 = r15.codePointAt(r10)
            r9 = -1
            r8 = 128(0x80, float:1.794E-43)
            r7 = 127(0x7f, float:1.78E-43)
            r6 = 37
            r5 = 43
            r4 = 32
            r13 = r17
            if (r2 < r4) goto L34
            if (r2 == r7) goto L34
            if (r2 < r8) goto L20
            if (r19 != 0) goto L34
        L20:
            int r0 = r13.indexOf(r2)
            if (r0 != r9) goto L34
            if (r2 != r6) goto L30
            if (r16 == 0) goto L34
        L2a:
            int r0 = java.lang.Character.charCount(r2)
            int r10 = r10 + r0
            goto L3
        L30:
            if (r2 != r5) goto L2a
            if (r18 == 0) goto L2a
        L34:
            okio.Buffer r3 = new okio.Buffer
            r3.<init>()
            r3.writeUtf8(r15, r1, r10)
            r2 = 0
        L3d:
            if (r10 >= r11) goto Lac
            int r1 = r15.codePointAt(r10)
            if (r16 == 0) goto L5b
            r0 = 9
            if (r1 == r0) goto L55
            r0 = 10
            if (r1 == r0) goto L55
            r0 = 12
            if (r1 == r0) goto L55
            r0 = 13
            if (r1 != r0) goto L5b
        L55:
            int r0 = java.lang.Character.charCount(r1)
            int r10 = r10 + r0
            goto L3d
        L5b:
            if (r1 != r5) goto L6a
            if (r18 == 0) goto L72
            if (r16 == 0) goto L67
            java.lang.String r0 = "+"
        L63:
            r3.writeUtf8(r0)
            goto L55
        L67:
            java.lang.String r0 = "%2B"
            goto L63
        L6a:
            if (r1 < r4) goto L7c
            if (r1 == r7) goto L7c
            if (r1 < r8) goto L72
            if (r19 != 0) goto L7c
        L72:
            int r0 = r13.indexOf(r1)
            if (r0 != r9) goto L7c
            if (r1 != r6) goto La8
            if (r16 != 0) goto La8
        L7c:
            if (r2 != 0) goto L83
            okio.Buffer r2 = new okio.Buffer
            r2.<init>()
        L83:
            r2.writeUtf8CodePoint(r1)
        L86:
            boolean r0 = r2.exhausted()
            if (r0 != 0) goto L55
            byte r0 = r2.readByte()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r3.writeByte(r6)
            char[] r14 = com.squareup.okhttp.HttpUrl.LJIIIZ
            int r12 = r0 >> 4
            r12 = r12 & 15
            char r12 = r14[r12]
            r3.writeByte(r12)
            r0 = r0 & 15
            char r0 = r14[r0]
            r3.writeByte(r0)
            goto L86
        La8:
            r3.writeUtf8CodePoint(r1)
            goto L55
        Lac:
            java.lang.String r0 = r3.readUtf8()
            return r0
        Lb1:
            java.lang.String r0 = r15.substring(r1, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.HttpUrl.LIZIZ(java.lang.String, boolean, java.lang.String, boolean, boolean, int, int):java.lang.String");
    }
}
