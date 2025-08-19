package com.ss.android.ugc.aweme.longvideoplus.feed.utils;

import android.text.format.DateUtils;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* loaded from: classes28.dex */
public final class HighlightPopKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(488));

    public static boolean LIZ() {
        if (((Boolean) LongVideoHighlightPopDebug.LIZ.getValue()).booleanValue()) {
            return true;
        }
        Lazy lazy = LIZ;
        long j = ((Keva) lazy.getValue()).getLong("long_video_highlight_pop_last_show_time", 0L);
        if (((Keva) lazy.getValue()).getInt("long_video_highlight_pop_total_show_count", 0) < 7 && !DateUtils.isToday(j)) {
            return true;
        }
        return false;
    }
}
