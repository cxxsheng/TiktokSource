package com.example.ug.explore.api.keva;

import X.C537910KwU;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Collections;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class MiniGameWidgetKevaManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(43));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(42));
    public static C537910KwU LIZJ;

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZ(int i) {
        for (String str : LIZIZ().buildNewMap(Collections.emptyMap()).keySet()) {
            C537910KwU c537910KwU = (C537910KwU) GsonUtil.fromJson(LIZIZ().getString(str, ""), C537910KwU.class);
            if (c537910KwU != null && c537910KwU.LJFF() == i) {
                return str;
            }
        }
        return null;
    }

    public static C537910KwU LIZJ(Integer num) {
        C537910KwU c537910KwULIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            C537910KwU c537910KwU = LIZJ;
            if (c537910KwU != null) {
                c537910KwULIZ = C537910KwU.LIZ(c537910KwU, iIntValue);
            } else {
                c537910KwULIZ = null;
            }
            LIZJ = c537910KwULIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set ToInstallWidgetData widgetId: ");
            sb.append(LIZJ);
            ALog.i("MiniGameWidgetKevaManager", StringBuilderCache.release(sb));
        }
        return LIZJ;
    }

    public static boolean LIZLLL(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return ((Keva) LIZIZ.getValue()).getBoolean(StringBuilderCache.release(sb), false);
    }
}
