package com.ss.android.ugc.aweme.i18n;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* loaded from: classes48.dex */
public class NumberFormatWithSpace {
    public static String getDisplayCount2(long j) {
        if (j < 0) {
            return String.valueOf(0);
        }
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append(" ");
            return StringBuilderCache.release(sb);
        }
        if (j < 100000000) {
            String strLIZ = LIZ(j, ImSdkSlowDbOpCostLimitSettings.DEFAULT, "");
            if (strLIZ.equals("10000.0")) {
                return "1.0 亿";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZ);
            sb2.append(" 万");
            return StringBuilderCache.release(sb2);
        }
        return LIZ(j, 100000000L, " 亿");
    }

    public static String LIZ(long j, long j2, String str) {
        String string = new BigDecimal(j).divide(new BigDecimal(j2), 1, RoundingMode.HALF_UP).toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
