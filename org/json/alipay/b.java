package org.json.alipay;

import O.O;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes49.dex */
public class b {
    public static final Object a = new a(0);
    public Map b;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        public final Object clone() {
            return this;
        }

        public final boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public final String toString() {
            return "null";
        }
    }

    public b() {
        this.b = new HashMap();
    }

    public b(String str) {
        this(new c(str));
    }

    public b(Map map) {
        this.b = map == null ? new HashMap() : map;
    }

    public b(c cVar) throws JSONException {
        this();
        if (cVar.c() != '{') {
            throw cVar.a("A JSONObject text must begin with '{'");
        }
        while (true) {
            char c = cVar.c();
            if (c == 0) {
                throw cVar.a("A JSONObject text must end with '}'");
            }
            if (c == '}') {
                return;
            }
            cVar.a();
            String string = cVar.d().toString();
            char c2 = cVar.c();
            if (c2 == '=') {
                if (cVar.b() != '>') {
                    cVar.a();
                }
            } else if (c2 != ':') {
                throw cVar.a("Expected a ':' after a key");
            }
            Object objD = cVar.d();
            if (string == null) {
                throw new JSONException("Null key.");
            }
            if (objD != null) {
                b(objD);
                this.b.put(string, objD);
            } else {
                this.b.remove(string);
            }
            char c3 = cVar.c();
            if (c3 != ',' && c3 != ';') {
                if (c3 != '}') {
                    throw cVar.a("Expected a ',' or '}'");
                }
                return;
            } else if (cVar.c() == '}') {
                return;
            } else {
                cVar.a();
            }
        }
    }

    public static String a(Object obj) throws JSONException {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (!(obj instanceof Number)) {
            return ((obj instanceof Boolean) || (obj instanceof b) || (obj instanceof org.json.alipay.a)) ? obj.toString() : obj instanceof Map ? new b((Map) obj).toString() : obj instanceof Collection ? new org.json.alipay.a((Collection) obj).toString() : obj.getClass().isArray() ? new org.json.alipay.a(obj).toString() : c(obj.toString());
        }
        b(obj);
        String string = obj.toString();
        if (string.indexOf(46) <= 0 || string.indexOf(101) >= 0 || string.indexOf(69) >= 0) {
            return string;
        }
        while (string.endsWith("0")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.endsWith(".") ? string.substring(0, string.length() - 1) : string;
    }

    public static void b(Object obj) throws JSONException {
        if (obj != null) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                if (d.isInfinite() || d.isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
                return;
            }
            if (obj instanceof Float) {
                Float f = (Float) obj;
                if (f.isInfinite() || f.isNaN()) {
                    throw new JSONException("JSON does not allow non-finite numbers.");
                }
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0032. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String c(java.lang.String r8) {
        /*
            if (r8 == 0) goto L8c
            int r0 = r8.length()
            if (r0 == 0) goto L8c
            int r7 = r8.length()
            java.lang.StringBuffer r6 = new java.lang.StringBuffer
            int r0 = r7 + 4
            r6.<init>(r0)
            r5 = 34
            r6.append(r5)
            r4 = 0
            r2 = 0
        L1a:
            if (r4 >= r7) goto L84
            char r3 = r8.charAt(r4)
            r0 = 12
            if (r3 == r0) goto L81
            r0 = 13
            if (r3 == r0) goto L7e
            r1 = 92
            if (r3 == r5) goto L77
            r0 = 47
            if (r3 == r0) goto L73
            if (r3 == r1) goto L77
            switch(r3) {
                case 8: goto L6a;
                case 9: goto L6d;
                case 10: goto L70;
                default: goto L35;
            }
        L35:
            r0 = 32
            if (r3 < r0) goto L49
            r0 = 128(0x80, float:1.794E-43)
            if (r3 < r0) goto L7a
            r0 = 160(0xa0, float:2.24E-43)
            if (r3 < r0) goto L49
            r0 = 8192(0x2000, float:1.14794E-41)
            if (r3 < r0) goto L7a
            r0 = 8448(0x2100, float:1.1838E-41)
            if (r3 >= r0) goto L7a
        L49:
            java.lang.String r1 = "000"
            java.lang.String r0 = java.lang.Integer.toHexString(r3)
            java.lang.String r2 = O.O.C(r1, r0)
            java.lang.String r1 = "\\u"
            int r0 = r2.length()
            int r0 = r0 + (-4)
            java.lang.String r0 = r2.substring(r0)
            java.lang.String r0 = O.O.C(r1, r0)
        L63:
            r6.append(r0)
        L66:
            int r4 = r4 + 1
            r2 = r3
            goto L1a
        L6a:
            java.lang.String r0 = "\\b"
            goto L63
        L6d:
            java.lang.String r0 = "\\t"
            goto L63
        L70:
            java.lang.String r0 = "\\n"
            goto L63
        L73:
            r0 = 60
            if (r2 != r0) goto L7a
        L77:
            r6.append(r1)
        L7a:
            r6.append(r3)
            goto L66
        L7e:
            java.lang.String r0 = "\\r"
            goto L63
        L81:
            java.lang.String r0 = "\\f"
            goto L63
        L84:
            r6.append(r5)
            java.lang.String r0 = r6.toString()
            return r0
        L8c:
            java.lang.String r0 = "\"\""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.b.c(java.lang.String):java.lang.String");
    }

    public final Object a(String str) throws JSONException {
        Object obj;
        if (str == null || (obj = this.b.get(str)) == null) {
            throw new JSONException(O.C("JSONObject[", c(str), "] not found."));
        }
        return obj;
    }

    public final Iterator a() {
        return this.b.keySet().iterator();
    }

    public final boolean b(String str) {
        return this.b.containsKey(str);
    }

    public String toString() {
        try {
            Iterator itA = a();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (itA.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = itA.next();
                stringBuffer.append(c(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(a(this.b.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
