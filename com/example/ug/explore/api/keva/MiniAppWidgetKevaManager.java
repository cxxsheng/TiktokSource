package com.example.ug.explore.api.keva;

import X.C537940KwX;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Collections;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class MiniAppWidgetKevaManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(41));
    public static C537940KwX LIZIZ;

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZ(int i) {
        for (String str : LIZIZ().buildNewMap(Collections.emptyMap()).keySet()) {
            C537940KwX c537940KwX = (C537940KwX) GsonUtil.fromJson(LIZIZ().getString(str, ""), C537940KwX.class);
            if (c537940KwX != null && c537940KwX.LJFF() == i) {
                return str;
            }
        }
        return null;
    }

    public static C537940KwX LIZJ(Integer num) {
        C537940KwX c537940KwXLIZ;
        if (num != null) {
            int iIntValue = num.intValue();
            C537940KwX c537940KwX = LIZIZ;
            if (c537940KwX != null) {
                c537940KwXLIZ = C537940KwX.LIZ(c537940KwX, iIntValue);
            } else {
                c537940KwXLIZ = null;
            }
            LIZIZ = c537940KwXLIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set ToInstallWidgetData widgetId: ");
            sb.append(LIZIZ);
            ALog.i("MiniAppWidgetKevaManager", StringBuilderCache.release(sb));
        }
        return LIZIZ;
    }
}
