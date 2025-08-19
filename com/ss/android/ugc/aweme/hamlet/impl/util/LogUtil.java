package com.ss.android.ugc.aweme.hamlet.impl.util;

import X.C19797412Rd;
import X.InterfaceC19803512Tm;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LogUtil {
    public static boolean LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(572));
    public static final C19797412Rd LIZJ = new InterfaceC19803512Tm() { // from class: X.12Rd
        public static String LIZ(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[scx]");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }

        @Override // X.InterfaceC19803512Tm
        public final void d(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtil.LJ(3, LIZ(tag), msg);
        }

        @Override // X.InterfaceC19803512Tm
        public final void e(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtil.LJ(6, LIZ(tag), msg);
        }

        @Override // X.InterfaceC19803512Tm
        public final void i(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtil.LJ(4, LIZ(tag), msg);
        }

        @Override // X.InterfaceC19803512Tm
        public final void w(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            LogUtil.LJ(5, LIZ(tag), msg);
        }

        @Override // X.InterfaceC19803512Tm
        public final void e(String tag, String msg, Throwable th) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg);
            sb.append(", ");
            sb.append(Log.getStackTraceString(th));
            e(tag, StringBuilderCache.release(sb));
        }
    };

    public static String LJFF(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[hamlet]");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJ(3, LJFF(str), msg);
    }

    public static void LIZIZ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJ(6, LJFF(str), msg);
    }

    public static void LIZLLL(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJ(4, LJFF(str), msg);
    }

    public static void LJI(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJ(5, LJFF(str), msg);
    }

    public static void LIZJ(String str, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(", ");
        sb.append(Log.getStackTraceString(th));
        LIZIZ(str, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJ(int i, String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hamlet_dev_log", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("level", String.valueOf(i)), TuplesKt.to("tag", str), TuplesKt.to("msg", msg)), "com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil", "com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil", "reportAppLog", "(ILjava/lang/String;Ljava/lang/String;)V", "0");
            if (!LIZIZ) {
                CrashlyticsWrapper.log(i, str, msg);
                return;
            }
            return;
        }
        if (i < 4) {
            i = 4;
        }
        CrashlyticsWrapper.log(i, str, msg);
    }
}
