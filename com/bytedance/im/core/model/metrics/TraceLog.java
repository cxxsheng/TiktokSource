package com.bytedance.im.core.model.metrics;

import android.text.TextUtils;
import com.bytedance.im.core.utils.TraceLogParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TraceLog {
    public static boolean LJII;
    public final long LIZ;
    public final StringBuffer LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public final StringBuffer LJFF;
    public static final Companion LJI = new Companion();
    public static final Lazy<List<String>> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(33));

    public TraceLog() {
        this(System.currentTimeMillis());
    }

    public final String LIZ() {
        String string = this.LIZIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public TraceLog(long j) {
        this.LIZ = j;
        TraceLogParams.LIZLLL.getClass();
        TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        if (traceLogParams != null) {
            TraceLogParams.Companion.LIZIZ(traceLogParams.LIZ, j);
        }
        this.LIZIZ = new StringBuffer();
        this.LJ = "";
        this.LJFF = new StringBuffer();
    }

    public static final class Companion {
        public static String LIZ(String msg) {
            String strRelease;
            Intrinsics.checkNotNullParameter(msg, "msg");
            TraceLogParams.LIZLLL.getClass();
            TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
            String str = "";
            if (traceLogParams == null) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[prevOpId:");
                sb.append(traceLogParams.LIZIZ);
                sb.append(",currOpId:");
                sb.append(traceLogParams.LIZJ);
                sb.append(']');
                strRelease = StringBuilderCache.release(sb);
            }
            if (TraceLog.LJII) {
                StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
                int i = 3;
                while (i < stackTrace.length) {
                    String fileName = stackTrace[i].getFileName();
                    if (!TextUtils.isEmpty(fileName) && !TraceLog.LJIIIIZZ.getValue().contains(fileName)) {
                        break;
                    }
                    i++;
                }
                str = String.format(",(%s:%d)", Arrays.copyOf(new Object[]{stackTrace[i].getFileName(), Integer.valueOf(stackTrace[i].getLineNumber())}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(msg);
            sb2.append(strRelease);
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
    }

    public final void LIZIZ(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (z) {
            StringBuffer stringBuffer = this.LIZIZ;
            stringBuffer.append(from);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        }
        if (!LJII) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (this.LIZJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ);
            sb.append('_');
            sb.append(this.LJ);
            sb.append(':');
            sb.append(jNanoTime - this.LIZLLL);
            sb.append(',');
            this.LJFF.append(StringBuilderCache.release(sb));
        }
        this.LIZJ = from;
        this.LIZLLL = jNanoTime;
        String name = ThreadMethodProxy.currentThread().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.LJ = name;
    }
}
