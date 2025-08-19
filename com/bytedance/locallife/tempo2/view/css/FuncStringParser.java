package com.bytedance.locallife.tempo2.view.css;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes21.dex */
public final class FuncStringParser {

    public enum State {
        METHOD_NAME,
        PARAMETER
    }

    public static boolean LIZ(char c) {
        return (c == ')' || c == '>' || c == ']' || c == '}') ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070 A[PHI: r1 r2 r3
      0x0070: PHI (r1v5 com.bytedance.locallife.tempo2.view.css.FuncStringParser$State) = 
      (r1v3 com.bytedance.locallife.tempo2.view.css.FuncStringParser$State)
      (r1v1 com.bytedance.locallife.tempo2.view.css.FuncStringParser$State)
      (r1v1 com.bytedance.locallife.tempo2.view.css.FuncStringParser$State)
      (r1v1 com.bytedance.locallife.tempo2.view.css.FuncStringParser$State)
      (r1v1 com.bytedance.locallife.tempo2.view.css.FuncStringParser$State)
      (r1v1 com.bytedance.locallife.tempo2.view.css.FuncStringParser$State)
      (r1v1 com.bytedance.locallife.tempo2.view.css.FuncStringParser$State)
      (r1v1 com.bytedance.locallife.tempo2.view.css.FuncStringParser$State)
     binds: [B:93:0x017f, B:103:0x01a6, B:84:0x0157, B:41:0x00c1, B:42:0x00c3, B:31:0x0077, B:27:0x006b, B:28:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r2v4 java.lang.Integer) = 
      (r2v1 java.lang.Integer)
      (r2v1 java.lang.Integer)
      (r2v5 java.lang.Integer)
      (r2v1 java.lang.Integer)
      (r2v1 java.lang.Integer)
      (r2v7 java.lang.Integer)
      (r2v1 java.lang.Integer)
      (r2v1 java.lang.Integer)
     binds: [B:93:0x017f, B:103:0x01a6, B:84:0x0157, B:41:0x00c1, B:42:0x00c3, B:31:0x0077, B:27:0x006b, B:28:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r3v4 java.lang.String) = 
      (r3v2 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
      (r3v1 java.lang.String)
     binds: [B:93:0x017f, B:103:0x01a6, B:84:0x0157, B:41:0x00c1, B:42:0x00c3, B:31:0x0077, B:27:0x006b, B:28:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1249710iW6 LIZIZ(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.view.css.FuncStringParser.LIZIZ(java.lang.String):X.0iW6");
    }

    public static void LIZJ(Integer num, int i, List list, Integer num2, String str) {
        if (num != null) {
            StringBuilder sb = (StringBuilder) CollectionsKt___CollectionsKt.lastOrNull(list);
            if (num2 != null && str.charAt(num.intValue()) == str.charAt(num2.intValue())) {
                if (sb != null) {
                    sb.delete(sb.length() - (i - num.intValue()), sb.length());
                }
            } else {
                if (sb == null) {
                    return;
                }
                sb.delete(sb.length() - ((i - num.intValue()) - 1), sb.length());
            }
        }
    }
}
