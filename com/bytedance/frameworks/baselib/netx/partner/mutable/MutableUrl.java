package com.bytedance.frameworks.baselib.netx.partner.mutable;

import X.C03UC;
import X.C1289040jXX;
import X.C1292000jcJ;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* loaded from: classes21.dex */
public final class MutableUrl {
    public String LIZ;
    public String LIZLLL;
    public String LJII;
    public String LJIIIIZZ;
    public String LIZIZ = "";
    public String LIZJ = "";
    public int LJ = -1;
    public final C03UC LJFF = new C03UC();
    public final C1289040jXX LJI = new C1289040jXX();

    public enum ParseResult {
        SUCCESS,
        MISSING_SCHEME,
        UNSUPPORTED_SCHEME,
        INVALID_PORT,
        INVALID_HOST
    }

    public final String toString() {
        return LIZIZ();
    }

    public final String LIZ() {
        if ("http".equals(this.LIZ)) {
            return "http";
        }
        return "https";
    }

    public final String LIZIZ() {
        String strLIZIZ;
        String strLIZIZ2;
        StringBuilder sb = new StringBuilder();
        sb.append(LIZ());
        sb.append("://");
        if (!this.LIZIZ.isEmpty() || !this.LIZJ.isEmpty()) {
            if (this.LIZIZ.isEmpty()) {
                strLIZIZ = "";
            } else {
                strLIZIZ = C1292000jcJ.LIZIZ(this.LIZIZ, " \"':;<=>@[]^`{}|/\\?#", false, true);
            }
            sb.append(strLIZIZ);
            if (this.LIZJ.isEmpty()) {
                strLIZIZ2 = "";
            } else {
                strLIZIZ2 = C1292000jcJ.LIZIZ(this.LIZJ, " \"':;<=>@[]^`{}|/\\?#", false, true);
            }
            if (!strLIZIZ2.isEmpty()) {
                sb.append(':');
                sb.append(strLIZIZ2);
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
        int iDefaultPort = this.LJ;
        if (iDefaultPort == -1) {
            iDefaultPort = HttpUrl.defaultPort(LIZ());
        }
        if (iDefaultPort != HttpUrl.defaultPort(LIZ())) {
            sb.append(':');
            sb.append(iDefaultPort);
        }
        C03UC c03uc = this.LJFF;
        c03uc.getClass();
        int size = ((ArrayList) c03uc.LIZ).size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            String str = (String) ((ArrayList) c03uc.LIZ).get(i);
            sb.append(C1292000jcJ.LIZ(str, 0, str.length(), " \"<>^`{}|/\\?#", false, false, true));
        }
        C1289040jXX c1289040jXX = this.LJI;
        c1289040jXX.getClass();
        sb.append('?');
        for (Map.Entry entry : ((LinkedHashMap) c1289040jXX.LIZ).entrySet()) {
            String str2 = (String) entry.getKey();
            List<String> list = (List) entry.getValue();
            String encodeName = C1292000jcJ.LIZIZ(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", true, true);
            for (String str3 : list) {
                Intrinsics.checkNotNullExpressionValue(encodeName, "encodeName");
                sb.append(encodeName);
                if (str3 != null) {
                    sb.append('=');
                    sb.append(C1292000jcJ.LIZIZ(str3, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", true, true));
                }
                sb.append('&');
            }
        }
        sb.setLength(sb.length() - 1);
        if (this.LJII != null) {
            sb.append('#');
            sb.append(C1292000jcJ.LIZIZ(this.LJII, "", false, false));
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0340 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021c  */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean, int] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.frameworks.baselib.netx.partner.mutable.MutableUrl LIZJ(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.netx.partner.mutable.MutableUrl.LIZJ(java.lang.String):com.bytedance.frameworks.baselib.netx.partner.mutable.MutableUrl");
    }
}
