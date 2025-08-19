package com.ss.android.ugc.aweme.goldbooster.taskguidecard;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.Calendar;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class TabBubbleManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(300));

    public static boolean LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZIZ = LIZIZ("tab_bubble_show");
        Lazy lazy = LIZ;
        long j = ((Keva) lazy.getValue()).getLong(strLIZIZ, -1L);
        if (j != -1) {
            long j2 = jCurrentTimeMillis - j;
            if (j2 < 604800000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[enableShowBubbleAndSet] 7 days limit ");
                sb.append(j2);
                ALog.i("TabBubbleManager", StringBuilderCache.release(sb));
                return false;
            }
        }
        long j3 = ((Keva) lazy.getValue()).getLong(LIZIZ("tab_click"), -1L);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long time = calendar.getTime().getTime();
        if (j3 <= time) {
            ((Keva) lazy.getValue()).storeLong(strLIZIZ, jCurrentTimeMillis);
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[enableShowBubbleAndSet] click limit ");
        sb2.append(j3);
        sb2.append(' ');
        sb2.append(time);
        ALog.i("TabBubbleManager", StringBuilderCache.release(sb2));
        return false;
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("homepage_novel_lite");
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
