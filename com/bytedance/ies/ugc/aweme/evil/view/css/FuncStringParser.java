package com.bytedance.ies.ugc.aweme.evil.view.css;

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

    /* JADX WARN: Removed duplicated region for block: B:113:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0074 A[PHI: r7 r14
      0x0074: PHI (r7v3 java.lang.Integer) = 
      (r7v1 java.lang.Integer)
      (r7v1 java.lang.Integer)
      (r7v4 java.lang.Integer)
      (r7v1 java.lang.Integer)
      (r7v1 java.lang.Integer)
      (r7v5 java.lang.Integer)
      (r7v1 java.lang.Integer)
      (r7v1 java.lang.Integer)
     binds: [B:91:0x0181, B:101:0x01aa, B:82:0x0159, B:40:0x00c5, B:41:0x00c7, B:30:0x007b, B:26:0x006f, B:27:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x0074: PHI (r14v4 com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser$State) = 
      (r14v2 com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser$State)
      (r14v1 com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser$State)
      (r14v1 com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser$State)
      (r14v1 com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser$State)
      (r14v1 com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser$State)
      (r14v1 com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser$State)
      (r14v1 com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser$State)
      (r14v1 com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser$State)
     binds: [B:91:0x0181, B:101:0x01aa, B:82:0x0159, B:40:0x00c5, B:41:0x00c7, B:30:0x007b, B:26:0x006f, B:27:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1250330iX6 LIZIZ(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser.LIZIZ(java.lang.String):X.0iX6");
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
