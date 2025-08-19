package com.ss.android.excitingvideo.utils;

import Y.ARunnableS43S1000000_44;
import Y.ARunnableS54S1100000_44;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.api.IALogDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class RewardLogUtils {
    public static final RewardLogUtils INSTANCE = new RewardLogUtils();

    @JvmStatic
    public static final void debug(String str) {
    }

    @JvmStatic
    public static final void error(String str, Throwable th) {
    }

    /* loaded from: classes37.dex */
    public static final class LogInfo {
        public final String LIZ;
        public final String LIZIZ;
        public final Map<String, String> LIZJ;

        public LogInfo() {
            this(null, null);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.LIZ;
            if (str != null) {
                sb.append(str);
                if (!this.LIZJ.isEmpty()) {
                    sb.append(" :");
                }
            }
            for (Map.Entry entry : ((LinkedHashMap) this.LIZJ).entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(' ');
                sb2.append((String) entry.getKey());
                sb2.append(" = ");
                sb2.append((String) entry.getValue());
                sb2.append(',');
                sb.append(StringBuilderCache.release(sb2));
            }
            String str2 = this.LIZIZ;
            if (str2 != null) {
                sb.append(str2);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "strBuilder.toString()");
            return string;
        }

        public LogInfo(String str, String str2) {
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZJ = new LinkedHashMap();
        }

        public final LogInfo appendParam(String key, Object obj) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (obj != null) {
                this.LIZJ.put(key, String.valueOf(obj));
            }
            return this;
        }
    }

    @JvmStatic
    public static final void error(String str) {
        error(str, null);
    }

    @JvmStatic
    public static final void aLogInfo(String str) {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS43S1000000_44(str, 1));
            return;
        }
        for (String str2 : ExtensionsKt.LJFF(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bdar_reward_log : ");
            sb.append(str2);
            debug(StringBuilderCache.release(sb));
            IALogDepend iALogDepend = (IALogDepend) BDAServiceManager.getService(IALogDepend.class, null);
            if (iALogDepend != null) {
                iALogDepend.i("bdar_reward_log", str2);
            }
        }
    }

    private final String appendLogInfo(String str) {
        boolean z;
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        if (stackTrace.length > 4) {
            StackTraceElement stackTraceElement = stackTrace[4];
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "className");
            int i = 0;
            String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) className, new String[]{"\\."}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (strArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strArr[strArr.length - 1]);
                sb.append(".java");
                className = StringBuilderCache.release(sb);
            }
            Intrinsics.checkNotNullExpressionValue(className, "className");
            if (StringsKt__StringsKt.contains$default((CharSequence) className, (CharSequence) "$", false, 2, (Object) null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(((String[]) StringsKt__StringsKt.split$default((CharSequence) className, new String[]{"\\$"}, false, 0, 6, (Object) null).toArray(new String[0]))[0]);
                sb2.append(".java");
                className = StringBuilderCache.release(sb2);
            }
            String methodName = stackTraceElement.getMethodName();
            int lineNumber = stackTraceElement.getLineNumber();
            if (lineNumber >= 0) {
                i = lineNumber;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[ (");
            sb3.append(className);
            sb3.append(':');
            sb3.append(i);
            sb3.append(")#");
            sb3.append(methodName);
            sb3.append(" ] ");
            sb3.append(str);
            return StringBuilderCache.release(sb3);
        }
        if (str != null) {
            return str;
        }
        return "";
    }

    @JvmStatic
    public static final void aLogError(String str, Throwable th) {
        if (ExtensionsKt.isMainThread()) {
            BDARExecutors.INSTANCE.background().execute(new ARunnableS54S1100000_44(th, str, 6));
            return;
        }
        for (String str2 : ExtensionsKt.LJFF(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bdar_reward_log : ");
            sb.append(str2);
            error(StringBuilderCache.release(sb), th);
            IALogDepend iALogDepend = (IALogDepend) BDAServiceManager.getService(IALogDepend.class, null);
            if (iALogDepend != null) {
                iALogDepend.e("bdar_reward_log", str2, th);
            }
        }
    }

    @JvmStatic
    public static final void recordJSBALog(String bridgeName, String str, String str2) {
        Intrinsics.checkNotNullParameter(bridgeName, "bridgeName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSB name = [ ");
        sb.append(bridgeName);
        sb.append(" ], params = ");
        sb.append(str);
        sb.append(", JSB callback result = ");
        sb.append(str2);
        aLogInfo(StringBuilderCache.release(sb));
    }
}
