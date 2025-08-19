package com.bytedance.ies.ugc.aweme.commercialize.splash.util;

import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashDisableLogReport;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class SplashAdLogger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SplashAdLogger[] $VALUES;
    public static final SplashAdLogger COMMON;
    public static final SplashAdLogger END;
    public static final SplashAdLogger IDLE;
    public static final SplashAdLogger INSERT;
    public static final SplashAdLogger PICK;
    public static final SplashAdLogger SHOW;
    public static final SplashAdLogger STATE;
    public static final SplashAdLogger TRANSIT;

    public static EnumEntries<SplashAdLogger> getEntries() {
        return $ENTRIES;
    }

    public static SplashAdLogger[] values() {
        return (SplashAdLogger[]) $VALUES.clone();
    }

    static {
        SplashAdLogger splashAdLogger = new SplashAdLogger("COMMON", 0);
        COMMON = splashAdLogger;
        SplashAdLogger splashAdLogger2 = new SplashAdLogger("STATE", 1);
        STATE = splashAdLogger2;
        SplashAdLogger splashAdLogger3 = new SplashAdLogger("IDLE", 2);
        IDLE = splashAdLogger3;
        SplashAdLogger splashAdLogger4 = new SplashAdLogger("PICK", 3);
        PICK = splashAdLogger4;
        SplashAdLogger splashAdLogger5 = new SplashAdLogger("INSERT", 4);
        INSERT = splashAdLogger5;
        SplashAdLogger splashAdLogger6 = new SplashAdLogger("SHOW", 5);
        SHOW = splashAdLogger6;
        SplashAdLogger splashAdLogger7 = new SplashAdLogger("TRANSIT", 6);
        TRANSIT = splashAdLogger7;
        SplashAdLogger splashAdLogger8 = new SplashAdLogger("END", 7);
        END = splashAdLogger8;
        SplashAdLogger[] splashAdLoggerArr = {splashAdLogger, splashAdLogger2, splashAdLogger3, splashAdLogger4, splashAdLogger5, splashAdLogger6, splashAdLogger7, splashAdLogger8};
        $VALUES = splashAdLoggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(splashAdLoggerArr);
    }

    public final void stackTrace(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static SplashAdLogger valueOf(String str) {
        return (SplashAdLogger) Enum.valueOf(SplashAdLogger.class, str);
    }

    public final void d(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        d("", msg);
    }

    public final void e(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        e("", msg);
    }

    public final void i(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        i("", msg);
    }

    public final void w(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        w("", msg);
    }

    public SplashAdLogger(String str, int i) {
    }

    public final String LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(name());
        sb.append("] ");
        sb.append(str);
        sb.append(": ");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final void d(String from, String msg) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((((Number) SplashDisableLogReport.LIZ.getValue()).intValue() & 1) == 0) {
            AdALogHelper.LIZIZ("splash_ad_trace", LIZIZ(from, msg));
        }
    }

    public final void e(String from, String msg) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((((Number) SplashDisableLogReport.LIZ.getValue()).intValue() & 1) == 0) {
            AdALogHelper.LIZJ("splash_ad_trace", LIZIZ(from, msg));
        }
    }

    public final void i(String from, String msg) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((((Number) SplashDisableLogReport.LIZ.getValue()).intValue() & 1) == 0) {
            AdALogHelper.LJIIIIZZ("splash_ad_trace", LIZIZ(from, msg));
        }
    }

    public final void w(String from, String msg) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((((Number) SplashDisableLogReport.LIZ.getValue()).intValue() & 1) == 0) {
            AdALogHelper.LJIIJJI("splash_ad_trace", LIZIZ(from, msg));
        }
    }
}
